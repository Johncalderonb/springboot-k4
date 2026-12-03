//==========================================================
// ventas.js -> CRUD de /api/venta
//==========================================================

let ventas = [];

//---------- PETICIONES A LA API ----------
//@GetMapping("/api/venta")
const listarVentas = () => apiFetch("/api/venta");

//@GetMapping("/api/venta/{id}")
const buscarVentaId = id => apiFetch(`/api/venta/${id}`);

//@PostMapping("/api/venta")
const crearVenta = venta =>
    apiFetch("/api/venta", { method: "POST", body: JSON.stringify(venta) });

//@PutMapping("/api/venta/{id}")
const actualizarVenta = (id, venta) =>
    apiFetch(`/api/venta/${id}`, { method: "PUT", body: JSON.stringify(venta) });

//@DeleteMapping("/api/venta/{id}")
const eliminarVenta = id => apiFetch(`/api/venta/${id}`, { method: "DELETE" });

//---------- TABLA ----------
function pintarVentas(lista) {
    const tbody = document.getElementById("tablaVentas");

    if (!lista.length) {
        tbody.innerHTML = filaVacia(5);
        return;
    }

    tbody.innerHTML = lista.map(v => `
        <tr>
            <td>${v.id}</td>
            <td>Cliente #${v.cliente}</td>
            <td><strong>${formatoPesos(v.total)}</strong></td>
            <td>${formatoPesos(v.vueltos)}</td>
            <td class="acciones">
                <button class="btn-icono" title="Ver detalles" onclick="verVenta(${v.id})">👁️</button>
                <button class="btn-icono" title="Editar" onclick="editarVenta(${v.id})">✏️</button>
                <button class="btn-icono" title="Eliminar" onclick="borrarVenta(${v.id})">🗑️</button>
            </td>
        </tr>`).join("");
}

function cargarVentas() {
    return listarVentas()
        .then(data => {
            ventas = data;
            pintarVentas(ventas);
            document.getElementById("totalVentas").textContent = ventas.length;
            const suma = ventas.reduce((acc, v) => acc + Number(v.total), 0);
            document.getElementById("totalVendido").textContent = formatoPesos(suma);
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- VENTANAS ----------
function editarVenta(id) {
    const v = ventas.find(x => x.id === id);
    const form = document.getElementById("formVenta");
    form.registroId.value = v.id;
    form.cliente.value = v.cliente;
    form.total.value = v.total;
    form.vueltos.value = v.vueltos;
    document.getElementById("tituloVenta").textContent = `Editar venta #${v.id}`;
    abrirModal("modalVenta");
}

//Muestra en una ventana los productos que tiene la venta
function verVenta(id) {
    const v = ventas.find(x => x.id === id);
    const items = detalles.filter(d => d.venta?.id === id);

    document.getElementById("tituloVerVenta").textContent = `Venta #${v.id} · Cliente #${v.cliente}`;
    document.getElementById("contenidoVerVenta").innerHTML = `
        <div class="resumen mini">
            <div class="tarjeta"><span>Total</span><strong>${formatoPesos(v.total)}</strong></div>
            <div class="tarjeta"><span>Vueltos</span><strong>${formatoPesos(v.vueltos)}</strong></div>
            <div class="tarjeta"><span>Productos</span><strong>${items.length}</strong></div>
        </div>
        <div class="tabla-contenedor">
            <table>
                <thead><tr><th>Producto</th><th>Marca</th><th>Cantidad</th><th>Subtotal</th></tr></thead>
                <tbody>${items.length ? items.map(d => `
                    <tr>
                        <td>${escapar(d.producto?.nombre)}</td>
                        <td>${escapar(d.producto?.marca)}</td>
                        <td>${d.cantidad}</td>
                        <td>${formatoPesos(d.subtotal)}</td>
                    </tr>`).join("") : filaVacia(4, "Esta venta aún no tiene detalles")}
                </tbody>
            </table>
        </div>`;
    abrirModal("modalVerVenta");
}

async function borrarVenta(id) {
    if (!await confirmar(`¿Eliminar la venta #${id}?`)) return;

    eliminarVenta(id)
        .then(() => {
            mostrarToast("Venta eliminada");
            cargarVentas();
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- EVENTOS ----------
function iniciarVentas() {


    //Buscar por ID (GET /api/venta/{id})
    document.getElementById("btnBuscarVentaId").onclick = () => {
        const id = document.getElementById("idVenta").value;
        if (!id) return mostrarToast("Escribe un ID", "error");

        buscarVentaId(id)
            .then(v => pintarVentas([v]))
            .catch(error => mostrarToast(error.message, "error"));
    };

    document.getElementById("btnLimpiarVentas").onclick = () => {
        document.getElementById("idVenta").value = "";
        pintarVentas(ventas);
    };

    document.getElementById("formVenta").addEventListener("submit", event => {
        event.preventDefault();
        const form = event.target;
        const datos = leerFormulario(form);

        const venta = {
            cliente: datos.cliente === "" ? null : Number(datos.cliente),
            total: datos.total === "" ? null : Number(datos.total),
            vueltos: datos.vueltos === "" ? null : Number(datos.vueltos)
        };

        //Esta ventana solo edita; las ventas nuevas se registran en "Registrar venta"
        const peticion = actualizarVenta(datos.registroId, venta);

        peticion
            .then(() => {
                cerrarModal("modalVenta");
                mostrarToast("Venta actualizada");
                cargarVentas();
            })
            .catch(error => mostrarErrores(form, error));
    });
}
