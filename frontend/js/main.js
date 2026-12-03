//==========================================================
// main.js -> Punto de entrada del panel
// Revisa la sesión, arma el menú y carga los datos.
//==========================================================

//Sin token no se puede entrar al panel
if (!obtenerToken()) {
    window.location.href = "../index.html";
}

//---------- MENÚ LATERAL ----------
function mostrarSeccion(nombre) {
    document.querySelectorAll(".seccion").forEach(s => s.classList.remove("activa"));
    document.querySelectorAll(".nav-item").forEach(b => b.classList.remove("activo"));

    document.getElementById(`seccion-${nombre}`).classList.add("activa");
    document.querySelector(`[data-seccion="${nombre}"]`).classList.add("activo");
}

document.querySelectorAll(".nav-item").forEach(boton => {
    boton.addEventListener("click", () => mostrarSeccion(boton.dataset.seccion));
});

document.getElementById("btnSalir").onclick = cerrarSesion;

//---------- INICIO ----------
iniciarProductos();
iniciarVentas();
iniciarDetalles();
iniciarPos();

//Se cargan las tres tablas al mismo tiempo
Promise.all([cargarProductos(), cargarVentas(), cargarDetalles()])
    .then(() => {
        llenarSelects();
        pintarCatalogo();
    });
