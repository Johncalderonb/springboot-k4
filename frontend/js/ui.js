//==========================================================
// ui.js -> Funciones visuales reutilizables
// Ventanas (modales), avisos (toast), confirmación y formatos.
//==========================================================

//---------- FORMATOS ----------
function formatoPesos(valor) {
    return Number(valor ?? 0).toLocaleString("es-CO", {
        style: "currency", currency: "COP", maximumFractionDigits: 2
    });
}

//Evita que un texto se interprete como HTML dentro de las tablas
function escapar(texto) {
    return String(texto ?? "")
        .replaceAll("&", "&amp;").replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;").replaceAll('"', "&quot;");
}

//---------- TOAST (aviso pequeño) ----------
function mostrarToast(mensaje, tipo = "ok") {
    const toast = document.getElementById("toast");
    if (!toast) return;
    toast.textContent = mensaje;
    toast.className = `toast visible ${tipo}`;
    clearTimeout(toast._timer);
    toast._timer = setTimeout(() => toast.className = "toast", 3000);
}

//---------- VENTANAS MODALES ----------
function abrirModal(id) {
    document.getElementById(id).classList.add("abierto");
}

function cerrarModal(id) {
    const modal = document.getElementById(id);
    modal.classList.remove("abierto");
    const form = modal.querySelector("form");
    if (form) limpiarErrores(form);
}

//Cerrar con la X, con el botón Cancelar o haciendo clic fuera
document.addEventListener("click", event => {
    if (event.target.matches("[data-cerrar]")) {
        cerrarModal(event.target.closest(".modal").id);
    }
    if (event.target.classList.contains("modal")) {
        cerrarModal(event.target.id);
    }
});

//Cerrar con la tecla Escape
document.addEventListener("keydown", event => {
    if (event.key === "Escape") {
        document.querySelectorAll(".modal.abierto").forEach(m => cerrarModal(m.id));
    }
});

//---------- CONFIRMAR (reemplaza confirm()) ----------
function confirmar(mensaje) {
    return new Promise(resolve => {
        document.getElementById("confirmarTexto").textContent = mensaje;
        abrirModal("modalConfirmar");

        const si = document.getElementById("btnConfirmarSi");
        const no = document.getElementById("btnConfirmarNo");

        const terminar = respuesta => {
            si.onclick = null;
            no.onclick = null;
            cerrarModal("modalConfirmar");
            resolve(respuesta);
        };
        si.onclick = () => terminar(true);
        no.onclick = () => terminar(false);
    });
}

//---------- ERRORES DE FORMULARIO ----------
//Pinta debajo de cada input el mensaje que manda @Valid (VALIDATION_FAILED)
function mostrarErrores(form, error) {
    limpiarErrores(form);

    if (error.campos) {
        Object.entries(error.campos).forEach(([campo, mensaje]) => {
            const input = form.querySelector(`[name="${campo}"]`);
            if (input) {
                input.classList.add("invalido");
                const p = document.createElement("p");
                p.className = "campo-error";
                p.textContent = mensaje;
                input.insertAdjacentElement("afterend", p);
            }
        });
        mostrarToast("Revisa los campos marcados", "error");
    } else {
        form.querySelector(".form-error").textContent = error.message;
        mostrarToast(error.message, "error");
    }
}

function limpiarErrores(form) {
    form.querySelectorAll(".campo-error").forEach(p => p.remove());
    form.querySelectorAll(".invalido").forEach(i => i.classList.remove("invalido"));
    const general = form.querySelector(".form-error");
    if (general) general.textContent = "";
}

//Convierte un formulario en objeto { nombre: valor }
function leerFormulario(form) {
    return Object.fromEntries(new FormData(form).entries());
}

//Fila de "sin datos" para cualquier tabla
function filaVacia(columnas, texto = "No hay registros") {
    return `<tr><td colspan="${columnas}" class="vacio">${texto}</td></tr>`;
}

