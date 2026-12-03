//==========================================================
// pos.js -> Registrar venta (sección Ventas)
// 1. Busca productos           -> GET  /api/producto (lista ya cargada en productos.js)
// 2. Arma el listado           -> serán los detalles de la venta
// 3. Realizar Venta:
//      POST /api/venta                    (cliente, total, vueltos)
//      POST /api/detalle por cada producto (cantidad, subtotal, productoId, ventaId)
//      PUT  /api/producto/{id}            (descuenta el stock vendido)
// 4. Muestra el comprobante con los vueltos
//==========================================================

let carrito = [];          //[{ id, nombre, marca, precio, cantidad, stock }]

//---------- CÁLCULOS ----------
const totalCarrito = () => carrito.reduce((acc, item) => acc + item.precio * item.cantidad, 0);
const unidadesCarrito = () => carrito.reduce((acc, item) => acc + item.cantidad, 0);
const pagoCliente = () => Number(document.getElementById("posEfectivo").value || 0);
const vueltos = () => Math.max(pagoCliente() - totalCarrito(), 0);

//---------- CATÁLOGO DE PRODUCTOS ----------
//Filtra por ID, nombre o marca; sin texto muestra todos
function buscarEnProductos(texto) {
    const t = texto.trim().toLowerCase();
    if (!t) return productos;
    return productos.filter(p =>
        String(p.id) === t ||
        p.nombre.toLowerCase().includes(t) ||
        p.marca.toLowerCase().includes(t)
    );
}

//Cuántas unidades de un producto ya están en el listado
const enCarrito = id => carrito.find(i => i.id === id)?.cantidad || 0;

function pintarCatalogo() {
    const lista = buscarEnProductos(document.getElementById("posBuscar").value);
    const caja = document.getElementById("posCatalogo");

    if (!lista.length) {
        caja.innerHTML = `<p class="muted vacio">No hay productos que coincidan</p>`;
        return;
    }

    caja.innerHTML = lista.map(p => {
        const disponible = p.stock - enCarrito(p.id);
        return `
        <div class="producto-card ${disponible <= 0 ? "agotado" : ""}">
            <div>
                <span class="muted small">#${p.id} · ${escapar(p.marca)}</span>
                <strong>${escapar(p.nombre)}</strong>
                <span class="precio">${formatoPesos(p.precioVenta)}</span>
                <span class="small ${disponible <= 5 ? "rojo" : "muted"}">Disponibles: ${disponible}</span>
            </div>
            <button class="btn btn-primary btn-mini" onclick="agregarAlCarrito(${p.id})" ${disponible <= 0 ? "disabled" : ""}>
                ${disponible <= 0 ? "Agotado" : "+ Agregar"}
            </button>
        </div>`;
    }).join("");
}

//---------- LISTADO DE PRODUCTOS DE LA VENTA ----------
function agregarAlCarrito(idProducto) {
    const p = productos.find(x => x.id === idProducto);
    if (!p) return;

    const item = carrito.find(x => x.id === p.id);
    const cantidadActual = item ? item.cantidad : 0;

    if (cantidadActual + 1 > p.stock) {
        mostrarToast(`No hay más stock de ${p.nombre} (disponible: ${p.stock})`, "error");
        return;
    }

    if (item) {
        item.cantidad++;
    } else {
        carrito.push({ id: p.id, nombre: p.nombre, marca: p.marca, precio: Number(p.precioVenta), cantidad: 1, stock: p.stock });
    }

    pintarCarrito();
    mostrarToast(`${p.nombre} agregado`);
}

function cambiarCantidad(idProducto, valor) {
    const item = carrito.find(x => x.id === idProducto);
    let cantidad = Math.floor(Number(valor));

    if (!cantidad || cantidad < 1) cantidad = 1;
    if (cantidad > item.stock) {
        mostrarToast(`Solo hay ${item.stock} unidades de ${item.nombre}`, "error");
        cantidad = item.stock;
    }
    item.cantidad = cantidad;
    pintarCarrito();
}

function quitarDelCarrito(idProducto) {
    carrito = carrito.filter(x => x.id !== idProducto);
    pintarCarrito();
}

async function vaciarCarrito(preguntar = true) {
    if (preguntar && carrito.length && !await confirmar("¿Vaciar el listado de productos?")) return;
    carrito = [];
    pintarCarrito();
}

function pintarCarrito() {
    const tbody = document.getElementById("tablaCarrito");

    tbody.innerHTML = carrito.length ? carrito.map(i => `
        <tr>
            <td>${i.id}</td>
            <td><strong>${escapar(i.nombre)}</strong> <span class="muted small">${escapar(i.marca)}</span></td>
            <td><input type="number" class="cantidad" min="1" max="${i.stock}" value="${i.cantidad}"
                       onchange="cambiarCantidad(${i.id}, this.value)"></td>
            <td>${formatoPesos(i.precio)}</td>
            <td><strong>${formatoPesos(i.precio * i.cantidad)}</strong></td>
            <td><button class="btn-icono" title="Quitar" onclick="quitarDelCarrito(${i.id})">🗑️</button></td>
        </tr>`).join("")
        : filaVacia(6, "Ningún producto en el listado. Búscalo arriba para agregarlo.");

    document.getElementById("posConteo").textContent =
        `${carrito.length} producto(s) · ${unidadesCarrito()} unidad(es)`;

    pintarCatalogo();
    pintarResumen();
}

//---------- PANEL DERECHO: total y vueltos ----------
function pintarResumen() {
    const total = totalCarrito();

    //Si está marcado "Pagó exacto", el pago sigue al total
    if (document.getElementById("posExacto").checked) {
        document.getElementById("posEfectivo").value = total;
    }

    const pago = pagoCliente();
    document.getElementById("posTotalGrande").textContent = formatoPesos(total);
    document.getElementById("posItems").textContent = unidadesCarrito();
    document.getElementById("posTotal").textContent = formatoPesos(total);
    document.getElementById("posMonto").textContent = formatoPesos(pago);
    document.getElementById("posVuelto").textContent =
        pago > 0 && pago < total ? `Faltan ${formatoPesos(total - pago)}` : formatoPesos(vueltos());
}

//---------- REALIZAR VENTA ----------
async function realizarVenta() {
    const errorTexto = document.querySelector("#formPos .form-error");
    errorTexto.textContent = "";

    const total = totalCarrito();
    const cliente = Number(document.getElementById("posCliente").value);

    //Validaciones antes de llamar a la API
    if (!carrito.length) return mostrarToast("Agrega al menos un producto al listado", "error");
    if (!cliente || cliente < 1) {
        errorTexto.textContent = "Escribe el ID del cliente";
        return mostrarToast("Falta el cliente", "error");
    }
    if (pagoCliente() < total) {
        errorTexto.textContent = "El pago del cliente no alcanza para el total";
        return mostrarToast("Pago insuficiente", "error");
    }

    const boton = document.getElementById("btnRealizarVenta");
    boton.disabled = true;
    boton.textContent = "Guardando...";

    const comprobante = {
        cliente, total,
        pago: pagoCliente(),
        vueltos: vueltos(),
        items: carrito.map(i => ({ ...i }))
    };

    try {
        //1. Venta
        const venta = await crearVenta({ cliente, total, vueltos: comprobante.vueltos });

        //2. Un detalle por producto
        for (const item of carrito) {
            await crearDetalle({
                cantidad: item.cantidad,
                subtotal: item.precio * item.cantidad,
                productoId: item.id,
                ventaId: venta.id
            });
        }

        //3. Consumo: se descuenta el stock de cada producto vendido
        for (const item of carrito) {
            const p = productos.find(x => x.id === item.id);
            await actualizarProducto(p.id, {
                nombre: p.nombre, marca: p.marca,
                precioCompra: p.precioCompra, precioVenta: p.precioVenta,
                stock: p.stock - item.cantidad
            });
        }

        comprobante.ventaId = venta.id;
        mostrarComprobante(comprobante);

        //Limpia el formulario y recarga las tablas
        await vaciarCarrito(false);
        document.getElementById("posCliente").value = "";
        document.getElementById("posEfectivo").value = "";
        document.getElementById("posExacto").checked = false;
        await Promise.all([cargarProductos(), cargarVentas(), cargarDetalles()]);
        llenarSelects();
        pintarResumen();
    } catch (error) {
        errorTexto.textContent = error.message;
        mostrarToast(error.message, "error");
    } finally {
        boton.disabled = false;
        boton.textContent = "🛒 Realizar Venta";
    }
}

//---------- COMPROBANTE (ventana) ----------
function mostrarComprobante(c) {
    document.getElementById("contenidoFactura").innerHTML = `
        <div class="factura-encabezado">
            <div>
                <h2>Tienda K4</h2>
                <p class="muted small">${new Date().toLocaleString("es-CO")}</p>
            </div>
            <div class="factura-numero">
                <strong>VENTA</strong>
                <span>#${c.ventaId}</span>
            </div>
        </div>
        <p><strong>Cliente:</strong> #${c.cliente}</p>
        <table>
            <thead><tr><th>Producto</th><th>Cant.</th><th>Precio</th><th>Total</th></tr></thead>
            <tbody>${c.items.map(i => `
                <tr>
                    <td>${escapar(i.nombre)} <span class="muted small">${escapar(i.marca)}</span></td>
                    <td>${i.cantidad}</td>
                    <td>${formatoPesos(i.precio)}</td>
                    <td>${formatoPesos(i.precio * i.cantidad)}</td>
                </tr>`).join("")}
            </tbody>
        </table>
        <div class="factura-totales">
            <div class="fila"><span>Cantidad de productos</span><span>${c.items.reduce((a, i) => a + i.cantidad, 0)}</span></div>
            <div class="fila total"><span>TOTAL</span><span>${formatoPesos(c.total)}</span></div>
            <div class="fila"><span>Pagó con</span><span>${formatoPesos(c.pago)}</span></div>
            <div class="fila vueltos"><span>VUELTOS</span><span>${formatoPesos(c.vueltos)}</span></div>
        </div>`;
    abrirModal("modalFactura");
}

//---------- EVENTOS ----------
function iniciarPos() {
    const buscar = document.getElementById("posBuscar");
    const limpiarMensaje = () => document.querySelector("#formPos .form-error").textContent = "";

    buscar.addEventListener("input", pintarCatalogo);

    //Enter agrega el primer resultado (útil escribiendo el ID)
    buscar.addEventListener("keydown", event => {
        if (event.key === "Enter") {
            event.preventDefault();
            const primero = buscarEnProductos(buscar.value).find(p => p.stock - enCarrito(p.id) > 0);
            if (primero) {
                agregarAlCarrito(primero.id);
                buscar.value = "";
                pintarCatalogo();
            }
            else mostrarToast("Producto no encontrado o sin stock", "error");
        }
    });

    document.getElementById("btnVaciarListado").onclick = () => vaciarCarrito();
    document.getElementById("btnRealizarVenta").onclick = realizarVenta;
    document.getElementById("posCliente").addEventListener("input", limpiarMensaje);

    document.getElementById("posEfectivo").addEventListener("input", () => {
        limpiarMensaje();
        document.getElementById("posExacto").checked = false;
        pintarResumen();
    });

    //Pagó exacto = el total
    document.getElementById("posExacto").addEventListener("change", () => {
        limpiarMensaje();
        pintarResumen();
    });

    pintarCarrito();
}
