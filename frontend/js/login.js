//==========================================================
// login.js -> Lógica de la pantalla de inicio de sesión
//==========================================================

//Si ya hay token, entra directo al panel
if (obtenerToken()) {
    window.location.href = "view/panel.html";
}

document.getElementById("formLogin").addEventListener("submit", event => {
    event.preventDefault();

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value;
    const errorTexto = document.getElementById("loginError");
    const boton = document.getElementById("btnLogin");

    errorTexto.textContent = "";

    if (!username || !password) {
        errorTexto.textContent = "Escribe usuario y contraseña";
        return;
    }

    boton.disabled = true;
    boton.textContent = "Ingresando...";

    login(username, password)
        .then(() => {
            window.location.href = "view/panel.html";
        })
        .catch(error => {
            localStorage.removeItem("token");
            errorTexto.textContent = error.message === "Failed to fetch"
                ? "No hay conexión con la API. ¿Está corriendo Spring Boot?"
                : error.message;
        })
        .finally(() => {
            boton.disabled = false;
            boton.textContent = "Ingresar";
        });
});
