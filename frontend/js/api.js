//==========================================================
// api.js -> Conexión con la API de Spring Boot
// Aquí está todo lo que habla con el backend: login,
// token y la función base apiFetch (igual que la del profe).
//==========================================================

const API_URL = "http://localhost:8080";

//---------- TOKEN ----------
function guardarToken(token) {
    localStorage.setItem("token", token);
}

function obtenerToken() {
    return localStorage.getItem("token");
}

function cerrarSesion() {
    localStorage.removeItem("token");
    window.location.href = "../index.html";
}

//---------- LOGIN ----------
//POST /auth/login  Body: { "username": "...", "password": "..." }
function login(username, password) {
    return fetch(`${API_URL}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password })
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Credenciales no válidas");
        }
        return response.json();
    })
    .then(data => {
        guardarToken(data.token);
        return data.token;
    });
}

//---------- FUNCIÓN BASE ----------
//Evita repetir: URL base, cabeceras, token y manejo de errores.
function apiFetch(endpoint, options = {}) {
    const token = obtenerToken();

    if (!token) {
        cerrarSesion();
        return Promise.reject(new Error("Debes iniciar sesión"));
    }

    return fetch(`${API_URL}${endpoint}`, {
        ...options,
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token,
            ...options.headers
        }
    })
    .then(async response => {

        //Token vencido o inválido: Spring Security responde 401/403
        if (response.status === 401 || response.status === 403) {
            alert("Tu sesión expiró. Vuelve a iniciar sesión.");
            cerrarSesion();
            throw new Error("Sesión expirada");
        }

        //DELETE devuelve 204 sin cuerpo
        if (response.status === 204) {
            return null;
        }

        const data = await response.json().catch(() => null);

        if (!response.ok) {
            //Mensaje del GlobalExceptionHandler
            const error = new Error(data?.message || "Error en la petición");
            error.campos = data?.errors || null;   //VALIDATION_FAILED trae errors por campo
            throw error;
        }

        return data;
    });
}
