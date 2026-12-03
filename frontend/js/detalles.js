//==========================================================
// detalles.js -> CRUD de /api/detalle
//==========================================================

let detalles = [];

//---------- PETICIONES A LA API ----------
//@GetMapping("/api/detalle")
const listarDetalles = () => apiFetch("/api/detalle");

//@GetMapping("/api/detalle/{id}")
const buscarDetalleId = id => apiFetch(`/api/detalle/${id}`);

//@PostMapping("/api/detalle")
const crearDetalle = detalle =>
    apiFetch("/api/detalle", { method: "POST", body: JSON.stringify(detalle) });

//@PutMapping("/api/detalle/{id}")
const actualizarDetalle = (id, detalle) =>
    apiFetch(`/api/detalle/${id}`, { method: "PUT", body: JSON.stringify(detalle) });

//@DeleteMapping("/api/detalle/{id}")
const eliminarDetalle = id => apiFetch(`/api/detalle/${id}`, { method: "DELETE" });

//---------- TABLA ----------
function pintarDetalles(lista) {
    const tbody = document.getElementById("tablaDetalles");

    if (!lista.length) {
        tbody.innerHTML = filaVacia(7);
        return;
    }

    tbody.innerHTML = lista.map(d => `
        <tr>
            <td>${d.id}</td>
            <td>#${d.venta?.id} · Cliente ${d.venta?.cliente}</td>
            <td><strong>${escapar(d.producto?.nombre)}</strong></td>
            <td>${escapar(d.producto?.marca)}</td>
            <td>${d.cantidad}</td>
            <td>${formatoPesos(d.subtotal)}</td>
            <td class="acciones">
                <button class="btn-icono" title="Editar" onclick="editarDetalle(${d.id})">✏️</button>
                <button class="btn-icono" title="Eliminar" onclick="borrarDetalle(${d.id})">🗑️</button>
            </td>
        </tr>`).join("");
}

//Aplica el filtro por venta que está seleccionado
function pintarDetallesFiltrados() {
    const ventaId = document.getElementById("filtroDetalleVenta").value;
    pintarDetalles(ventaId ? detalles.filter(d => String(d.venta?.id) === ventaId) : detalles);
}

function cargarDetalles() {
    return listarDetalles()
        .then(data => {
            detalles = data;
            pintarDetallesFiltrados();
            document.getElementById("totalDetalles").textContent = detalles.length;
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- SELECTS (ventas y productos) ----------
function llenarSelects() {
    const opcionesVenta = ventas.map(v =>
        `<option value="${v.id}">#${v.id} · Cliente ${v.cliente} · ${formatoPesos(v.total)}</option>`).join("");

    const opcionesProducto = productos.map(p =>
        `<option value="${p.id}" data-precio="${p.precioVenta}">
            ${escapar(p.nombre)} · ${escapar(p.marca)} (${formatoPesos(p.precioVenta)})
        </option>`).join("");

    const form = document.getElementById("formDetalle");
    form.ventaId.innerHTML = `<option value="">Selecciona...</option>${opcionesVenta}`;
    form.productoId.innerHTML = `<option value="">Selecciona...</option>${opcionesProducto}`;

    //Filtro de la tabla
    const filtro = document.getElementById("filtroDetalleVenta");
    const actual = filtro.value;
    filtro.innerHTML = `<option value="">Todas las ventas</option>${opcionesVenta}`;
    filtro.value = actual;
}

//Subtotal = cantidad x precio de venta del producto elegido
function calcularSubtotal() {
    const form = document.getElementById("formDetalle");
    const opcion = form.productoId.selectedOptions[0];
    const precio = Number(opcion?.dataset.precio || 0);
    const cantidad = Number(form.cantidad.value || 0);
    if (precio && cantidad) {
        form.subtotal.value = (precio * cantidad).toFixed(2);
    }
}

//---------- VENTANAS ----------
function nuevoDetalle() {
    if (!ventas.length || !productos.length) {
        mostrarToast("Primero crea al menos una venta y un producto", "error");
        return;
    }
    const form = document.getElementById("formDetalle");
    llenarSelects();
    form.reset();
    form.registroId.value = "";
    form.cantidad.value = 1;
    document.getElementById("tituloDetalle").textContent = "Nuevo detalle";
    abrirModal("modalDetalle");
}

function editarDetalle(id) {
    const d = detalles.find(x => x.id === id);
    const form = document.getElementById("formDetalle");
    llenarSelects();
    form.registroId.value = d.id;
    form.ventaId.value = d.venta?.id;
    form.productoId.value = d.producto?.id;
    form.cantidad.value = d.cantidad;
    form.subtotal.value = d.subtotal;
    document.getElementById("tituloDetalle").textContent = `Editar detalle #${d.id}`;
    abrirModal("modalDetalle");
}

async function borrarDetalle(id) {
    if (!await confirmar(`¿Eliminar el detalle #${id}?`)) return;

    eliminarDetalle(id)
        .then(() => {
            mostrarToast("Detalle eliminado");
            cargarDetalles();
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- EVENTOS ----------
function iniciarDetalles() {

    document.getElementById("btnNuevoDetalle").onclick = nuevoDetalle;

    //Buscar por ID (GET /api/detalle/{id})
    document.getElementById("btnBuscarDetalleId").onclick = () => {
        const id = document.getElementById("idDetalle").value;
        if (!id) return mostrarToast("Escribe un ID", "error");

        buscarDetalleId(id)
            .then(d => pintarDetalles([d]))
            .catch(error => mostrarToast(error.message, "error"));
    };

    document.getElementById("btnLimpiarDetalles").onclick = () => {
        document.getElementById("idDetalle").value = "";
        document.getElementById("filtroDetalleVenta").value = "";
        pintarDetalles(detalles);
    };

    const form = document.getElementById("formDetalle");
    form.productoId.addEventListener("change", calcularSubtotal);
    form.cantidad.addEventListener("input", calcularSubtotal);

    document.getElementById("filtroDetalleVenta").addEventListener("change", pintarDetallesFiltrados);

    form.addEventListener("submit", event => {
        event.preventDefault();
        const datos = leerFormulario(form);

        const detalle = {
            cantidad: datos.cantidad === "" ? null : Number(datos.cantidad),
            subtotal: datos.subtotal === "" ? null : Number(datos.subtotal),
            productoId: datos.productoId === "" ? null : Number(datos.productoId),
            ventaId: datos.ventaId === "" ? null : Number(datos.ventaId)
        };

        const peticion = datos.registroId ? actualizarDetalle(datos.registroId, detalle) : crearDetalle(detalle);

        peticion
            .then(() => {
                cerrarModal("modalDetalle");
                mostrarToast(datos.registroId ? "Detalle actualizado" : "Detalle creado");
                cargarDetalles();
            })
            .catch(error => mostrarErrores(form, error));
    });
}
