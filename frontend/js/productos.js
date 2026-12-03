//==========================================================
// productos.js -> CRUD de /api/producto
//==========================================================

let productos = [];   //lista en memoria para buscar y llenar selects

//---------- PETICIONES A LA API ----------
//@GetMapping("/api/producto")
const listarProductos = () => apiFetch("/api/producto");

//@GetMapping("/api/producto/{id}")
const buscarProductoId = id => apiFetch(`/api/producto/${id}`);

//@PostMapping("/api/producto")
const crearProducto = producto =>
    apiFetch("/api/producto", { method: "POST", body: JSON.stringify(producto) });

//@PutMapping("/api/producto/{id}")
const actualizarProducto = (id, producto) =>
    apiFetch(`/api/producto/${id}`, { method: "PUT", body: JSON.stringify(producto) });

//@PatchMapping("/api/producto/{id}/nombre")
const actualizarNombreProducto = (id, nombre) =>
    apiFetch(`/api/producto/${id}/nombre`, { method: "PATCH", body: JSON.stringify({ nombre }) });

//@DeleteMapping("/api/producto/{id}")
const eliminarProducto = id => apiFetch(`/api/producto/${id}`, { method: "DELETE" });

//@GetMapping("/api/producto/precio-compra-mayor?precio=")
const filtrarPrecioCompra = precio =>
    apiFetch(`/api/producto/precio-compra-mayor?precio=${encodeURIComponent(precio)}`);

//@GetMapping("/api/producto/filtrar?nombre=&precio=&marca=")
const filtrarAvanzado = ({ nombre, precio, marca }) =>
    apiFetch(`/api/producto/filtrar?nombre=${encodeURIComponent(nombre)}`
        + `&precio=${encodeURIComponent(precio)}&marca=${encodeURIComponent(marca)}`);

//---------- TABLA ----------
function pintarProductos(lista) {
    const tbody = document.getElementById("tablaProductos");

    if (!lista.length) {
        tbody.innerHTML = filaVacia(7);
        return;
    }

    tbody.innerHTML = lista.map(p => `
        <tr>
            <td>${p.id}</td>
            <td><strong>${escapar(p.nombre)}</strong></td>
            <td>${escapar(p.marca)}</td>
            <td>${formatoPesos(p.precioCompra)}</td>
            <td>${formatoPesos(p.precioVenta)}</td>
            <td><span class="badge ${p.stock <= 5 ? "bajo" : ""}">${p.stock}</span></td>
            <td class="acciones">
                <button class="btn-icono" title="Editar" onclick="editarProducto(${p.id})">✏️</button>
                <button class="btn-icono" title="Cambiar nombre" onclick="abrirCambiarNombre(${p.id})">🏷️</button>
                <button class="btn-icono" title="Eliminar" onclick="borrarProducto(${p.id})">🗑️</button>
            </td>
        </tr>`).join("");
}

function cargarProductos() {
    return listarProductos()
        .then(data => {
            productos = data;
            pintarProductos(productos);
            document.getElementById("totalProductos").textContent = productos.length;
            if (typeof pintarCatalogo === "function") pintarCatalogo();
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- VENTANAS ----------
function nuevoProducto() {
    const form = document.getElementById("formProducto");
    form.reset();
    form.registroId.value = "";
    document.getElementById("tituloProducto").textContent = "Nuevo producto";
    abrirModal("modalProducto");
}

function editarProducto(id) {
    const p = productos.find(x => x.id === id);
    const form = document.getElementById("formProducto");
    form.registroId.value = p.id;
    form.nombre.value = p.nombre;
    form.marca.value = p.marca;
    form.precioCompra.value = p.precioCompra;
    form.precioVenta.value = p.precioVenta;
    form.stock.value = p.stock;
    document.getElementById("tituloProducto").textContent = `Editar producto #${p.id}`;
    abrirModal("modalProducto");
}

function abrirCambiarNombre(id) {
    const p = productos.find(x => x.id === id);
    const form = document.getElementById("formNombre");
    form.registroId.value = p.id;
    form.nombre.value = p.nombre;
    abrirModal("modalNombre");
}

async function borrarProducto(id) {
    const p = productos.find(x => x.id === id);
    if (!await confirmar(`¿Eliminar el producto "${p.nombre}"?`)) return;

    eliminarProducto(id)
        .then(() => {
            mostrarToast("Producto eliminado");
            cargarProductos();
        })
        .catch(error => mostrarToast(error.message, "error"));
}

//---------- EVENTOS DE FORMULARIOS ----------
function iniciarProductos() {

    document.getElementById("btnNuevoProducto").onclick = nuevoProducto;

    //Guardar (crear o actualizar)
    document.getElementById("formProducto").addEventListener("submit", event => {
        event.preventDefault();
        const form = event.target;
        const datos = leerFormulario(form);

        const producto = {
            nombre: datos.nombre,
            marca: datos.marca,
            precioCompra: datos.precioCompra === "" ? null : Number(datos.precioCompra),
            precioVenta: datos.precioVenta === "" ? null : Number(datos.precioVenta),
            stock: datos.stock === "" ? null : Number(datos.stock)
        };

        const peticion = datos.registroId
            ? actualizarProducto(datos.registroId, producto)
            : crearProducto(producto);

        peticion
            .then(() => {
                cerrarModal("modalProducto");
                mostrarToast(datos.registroId ? "Producto actualizado" : "Producto creado");
                cargarProductos();
            })
            .catch(error => mostrarErrores(form, error));
    });

    //Cambiar solo el nombre (PATCH)
    document.getElementById("formNombre").addEventListener("submit", event => {
        event.preventDefault();
        const form = event.target;
        const { registroId: id, nombre } = leerFormulario(form);

        actualizarNombreProducto(id, nombre)
            .then(() => {
                cerrarModal("modalNombre");
                mostrarToast("Nombre actualizado");
                cargarProductos();
            })
            .catch(error => mostrarErrores(form, error));
    });

    //Buscar en la tabla (sin ir a la API)
    document.getElementById("buscarProducto").addEventListener("input", event => {
        const texto = event.target.value.toLowerCase();
        pintarProductos(productos.filter(p =>
            p.nombre.toLowerCase().includes(texto) || p.marca.toLowerCase().includes(texto)));
    });

    //Filtro: precio de compra mayor a
    document.getElementById("btnFiltroPrecio").onclick = () => {
        const precio = document.getElementById("filtroPrecioCompra").value;
        if (precio === "") return mostrarToast("Escribe un precio", "error");

        filtrarPrecioCompra(precio)
            .then(lista => {
                pintarProductos(lista);
                mostrarToast(`${lista.length} producto(s) encontrados`);
            })
            .catch(error => mostrarToast(error.message, "error"));
    };

    //Filtro avanzado: nombre + precio venta + marca
    document.getElementById("btnFiltroAvanzado").onclick = () => abrirModal("modalFiltro");

    document.getElementById("formFiltro").addEventListener("submit", event => {
        event.preventDefault();
        const form = event.target;
        const datos = leerFormulario(form);
        if (!datos.nombre || datos.precio === "" || !datos.marca) {
            form.querySelector(".form-error").textContent = "Completa los tres campos";
            return;
        }

        filtrarAvanzado(datos)
            .then(lista => {
                cerrarModal("modalFiltro");
                pintarProductos(lista);
                mostrarToast(`${lista.length} producto(s) encontrados`);
            })
            .catch(error => mostrarErrores(form, error));
    });

    //Buscar por ID (GET /api/producto/{id})
    document.getElementById("btnBuscarProductoId").onclick = () => {
        const id = document.getElementById("idProducto").value;
        if (!id) return mostrarToast("Escribe un ID", "error");

        buscarProductoId(id)
            .then(p => pintarProductos([p]))
            .catch(error => mostrarToast(error.message, "error"));
    };

    document.getElementById("btnLimpiarFiltros").onclick = () => {
        document.getElementById("idProducto").value = "";
        document.getElementById("buscarProducto").value = "";
        document.getElementById("filtroPrecioCompra").value = "";
        pintarProductos(productos);
    };
}
