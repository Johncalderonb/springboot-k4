# Actividad – API REST Tienda K4 + Frontend

Autor: John Faver Calderón Barragán · Campuslands K4

```
actividad/
├── backend/    → Proyecto Spring Boot (proyecto-k4)
└── frontend/   → HTML + CSS + JavaScript que consume la API
```

## 1. Ejecutar el backend

Requisitos: Java 21, MySQL y la base de datos `springboot_k4`.

1. Abrir `backend/` en IntelliJ.
2. En `src/main/resources/application.properties` cambiar `TU_PASSWORD` por la contraseña de MySQL.
3. Ejecutar `ProyectoK4Application` → API en `http://localhost:8080`.
4. Swagger: `http://localhost:8080/swagger-ui/index.html` (botón **Authorize** para pegar el token).

## 2. Ejecutar el frontend

1. Abrir la carpeta `frontend/` en VS Code.
2. Clic en **Go Live** (extensión Live Server) → `http://127.0.0.1:5500/index.html`.
   Debe ser el puerto **5500**, que es el permitido en el CORS de `SecurityConfig`.
3. Iniciar sesión con **John / 0722*** (definidos en `AuthController`).

## 3. Endpoints consumidos desde el frontend

| Método | Endpoint | Dónde se usa en el frontend |
|---|---|---|
| POST | `/auth/login` | Pantalla de login (`js/api.js`) |
| GET | `/api/producto` | Tabla de productos y tarjeta "Productos" |
| GET | `/api/producto/{id}` | Botón **Buscar ID** en Productos |
| POST | `/api/producto` | Ventana **+ Nuevo producto** |
| PUT | `/api/producto/{id}` | Botón ✏️ (editar) |
| PATCH | `/api/producto/{id}/nombre` | Botón 🏷️ (cambiar nombre) |
| DELETE | `/api/producto/{id}` | Botón 🗑️ con confirmación |
| GET | `/api/producto/precio-compra-mayor?precio=` | Botón **Filtrar precio** |
| GET | `/api/producto/filtrar?nombre=&precio=&marca=` | Ventana **Filtro avanzado** |
| GET | `/api/venta` | Tabla de ventas y tarjetas "Ventas" / "Total vendido" |
| GET | `/api/venta/{id}` | Botón **Buscar ID** en Ventas |
| POST | `/api/venta` | Ventana **+ Nueva venta** |
| PUT | `/api/venta/{id}` | Botón ✏️ |
| DELETE | `/api/venta/{id}` | Botón 🗑️ |
| GET | `/api/detalle` | Tabla de detalles, ventana 👁️ de cada venta |
| GET | `/api/detalle/{id}` | Botón **Buscar ID** en Detalles |
| POST | `/api/detalle` | Ventana **+ Nuevo detalle** (subtotal automático) |
| PUT | `/api/detalle/{id}` | Botón ✏️ |
| DELETE | `/api/detalle/{id}` | Botón 🗑️ |

Todas las peticiones (menos el login) envían `Authorization: Bearer <token>`.
Los errores del `GlobalExceptionHandler` se muestran en pantalla: los de `@Valid` debajo de cada campo y los demás como aviso.

## 4. Estructura del frontend

```
frontend/
├── index.html          Login
├── view/panel.html     Panel: tarjetas, tablas y ventanas (modales)
├── css/styles.css
└── js/
    ├── api.js          URL base, token, login y apiFetch()
    ├── ui.js           Ventanas, avisos, confirmación y errores de formulario
    ├── productos.js    CRUD + filtros de productos
    ├── ventas.js       CRUD de ventas
    ├── detalles.js     CRUD de detalles de venta
    └── main.js         Menú lateral y carga inicial
```
