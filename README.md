# 🌰 Sistema de Gestión de Sucursal BECS

Sistema desarrollado para la gestión integral de la sucursal de venta de frutos secos **BECS**, ubicada en Maipú.
El objetivo principal del proyecto es modernizar los procesos internos del negocio, reemplazando registros manuales en cuadernos y archivos Excel por una arquitectura basada en **microservicios** con autenticación centralizada y control de acceso por roles.

---

## 📌 Descripción del proyecto

El sistema permite administrar de manera centralizada:

- Clientes y direcciones
- Catálogo de productos (categorías y unidades de medida)
- Inventario / stock
- Proveedores y contactos
- Staff (empleados y cargos)
- Pedidos de clientes
- Órdenes de compra a proveedores
- Pagos y métodos de pago
- Promociones y descuentos por producto
- Usuarios, autenticación y roles

La solución se diseñó con una arquitectura de **microservicios Spring Boot**, un **API Gateway** como punto de entrada único, y un servicio de autenticación que emite tokens **JWT** validados en dos capas (Gateway + cada microservicio).

---

## 🏗️ Arquitectura de microservicios

| Microservicio | Puerto | Base de datos | Descripción |
|---|---|---|---|
| `api-gateway` | 9090 | — | Punto de acceso único, enrutamiento y validación de token JWT |
| `service-usuarios-auth` | 8090 | `db_seguridad` | Registro, login, emisión de JWT y administración de usuarios |
| `service-clientes` | 8081 | `db_clientes` | Gestión de clientes y direcciones |
| `service-catalogo` | 8082 | `db_catalogo` | Productos, categorías y unidades de medida |
| `service-inventario` | 8083 | `db_inventario` | Control de stock por producto |
| `service-proveedores` | 8084 | `db_proveedores` | Proveedores y contactos |
| `service-pedidos` | 8085 | `db_pedidos` | Pedidos de clientes y su detalle |
| `service-compras` | 8086 | `db_compras` | Órdenes de compra a proveedores y su detalle |
| `service-staff` | 8087 | `db_staff` | Empleados y cargos |
| `service-pagos` | 8088 | `db_pagos` | Pagos asociados a pedidos y métodos de pago |
| `service-promociones` | 8089 | `db_promociones` | Promociones y productos en promoción |

> El Gateway usa enrutamiento **estático** (`uri: http://localhost:PUERTO`) hacia cada microservicio. La dependencia `spring-cloud-starter-netflix-eureka-client` está incluida pero deshabilitada (`register-with-eureka: false`, `fetch-registry: false`), es decir, **no hay Service Discovery activo**: todos los servicios deben correr en `localhost` con los puertos fijos de la tabla.

### Comunicación entre microservicios

Varios servicios enriquecen su respuesta consultando a otro microservicio vía **WebClient** (campos `datosProducto`, `datosCliente`, `datosProveedor`, `datosStaff`, `datosPedido` de tipo `Object` en los modelos):

- `service-inventario` → consulta `service-catalogo` (datos del producto)
- `service-pedidos` → consulta `service-clientes` y `service-catalogo`
- `service-compras` → consulta `service-proveedores`, `service-staff` y `service-catalogo`
- `service-pagos` → consulta `service-pedidos`
- `service-promociones` → consulta `service-catalogo`

---

## 🛠️ Tecnologías utilizadas

**Entorno de desarrollo**
- IDE: Visual Studio Code
- Lenguaje: Java 21
- Framework: Spring Boot 3.5.14
- Base de datos: MySQL (XAMPP)
- Pruebas de API: Postman
- Control de versiones: GitHub

**Dependencias principales (microservicios de dominio)**
- Spring Web / Spring Data JPA
- MySQL Connector/J
- Lombok
- Validation (Jakarta Bean Validation)
- Spring Boot Starter OAuth2 Resource Server (validación de JWT)
- JJWT (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`)
- springdoc-openapi-starter-webmvc-ui (Swagger/OpenAPI)
- Spring Boot Starter Test (JUnit 5 + Mockito)

**Dependencias del API Gateway**
- Spring Cloud Starter Gateway (WebFlux reactivo)
- Spring Cloud Starter Netflix Eureka Client (incluida, no activa)
- springdoc-openapi-starter-webflux-ui
- JJWT (validación del token en el filtro propio)

**Dependencias de `service-usuarios-auth`**
- Spring Boot Starter Security
- Spring Boot Starter OAuth2 Resource Server
- BCryptPasswordEncoder para hash de contraseñas

---

## 🗄️ Bases de datos

Cada microservicio tiene su propia base de datos independiente (un dump `.sql` por servicio en la raíz del proyecto):

| Archivo SQL | Base de datos | Microservicio |
|---|---|---|
| `db_clientes.sql` | `db_clientes` | service-clientes |
| `db_catalogo.sql` | `db_catalogo` | service-catalogo |
| `db_inventario.sql` | `db_inventario` | service-inventario |
| `db_proveedores.sql` | `db_proveedores` | service-proveedores |
| `db_pedidos.sql` | `db_pedidos` | service-pedidos |
| `db_compras.sql` | `db_compras` | service-compras |
| `db_staff.sql` | `db_staff` | service-staff |
| `db_pagos.sql` | `db_pagos` | service-pagos |
| `db_promociones.sql` | `db_promociones` | service-promociones |
| `db_seguridad.sql` | `db_seguridad` | service-usuarios-auth |

> Todas las bases (salvo `db_seguridad`) se crean automáticamente al levantar el servicio gracias a `createDatabaseIfNotExist=true` en la URL de conexión. `db_seguridad` debe crearse/importarse manualmente antes de levantar `service-usuarios-auth`, ya que ese flag no está presente en su `application.properties`.

`db_seguridad.sql` ya trae precargados:
- 4 roles: `STAFF`, `CLIENTE`, `ADMIN`, `OWNER`
- 5 usuarios demo (uno por rol) con contraseña ya encriptada en BCrypt

---

## 🔐 Seguridad y autenticación

El login se hace contra `service-usuarios-auth`, que devuelve un **JWT firmado con HS256** (expira en 2 horas) con el `username` como subject y un claim `roles` con la lista de roles del usuario.

La validación ocurre en **dos capas**:

1. **API Gateway** (`AuthenticationFilter`): filtro propio de Spring Cloud Gateway que revisa que exista el header `Authorization: Bearer <token>` y valida la firma/expiración del JWT antes de enrutar la petición. Si falta o es inválido, responde `401` sin llegar al microservicio.
2. **Cada microservicio de dominio**: actúa como **OAuth2 Resource Server** (`NimbusJwtDecoder` + `JwtAuthenticationConverter`) y aplica sus propias reglas de autorización por método HTTP y rol, usando el claim `roles` del token.

Las rutas de Swagger/OpenAPI (`/swagger-ui/**`, `/v3/api-docs/**`) y las rutas `/api/v1/auth/**` están siempre con `permitAll()`.

### Matriz de permisos por rol y método HTTP

Roles del sistema según la pauta: **Administrador** = `ADMIN` / `OWNER` (acceso total), **Vendedor** = `STAFF` (solo ve productos y pedidos), **Cliente** = `CLIENTE` (solo la tienda).

| Recurso | GET | POST | PUT/PATCH | DELETE |
|---|---|---|---|---|
| `/api/v1/productos/**` (catálogo) | Público | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/clientes` (listado) y `/api/v1/clientes/direcciones/**` | ADMIN, OWNER | CLIENTE, ADMIN, OWNER | CLIENTE, ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/clientes/{id}` y `/api/v1/clientes/buscar?mail=` | CLIENTE *(solo el suyo)*, STAFF, ADMIN, OWNER | — | CLIENTE *(solo el suyo)*, ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/pedidos/**` | STAFF, ADMIN, OWNER | CLIENTE, ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/stock/**` (inventario) | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/proveedores/**` | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/compras/**` | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/empleados/**` (staff) | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/pagos/**` | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/promociones/**` | CLIENTE, ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER | ADMIN, OWNER |
| `/api/v1/admin/usuarios` | ADMIN, OWNER | — | — | — |

> `STAFF` conserva `GET` sobre un cliente individual porque, al ver un pedido, `service-pedidos` consulta los datos del cliente reenviando el token del vendedor. No puede listar todos los clientes.
>
> Un `CLIENTE` solo accede a su propia ficha: `service-clientes` compara el claim `correo` del token con el correo del cliente y responde `403` si no coinciden.

### Registro de usuarios

`POST /api/v1/auth/registrar` crea siempre usuarios con rol `CLIENTE`: los roles enviados en la petición se ignoran, para que nadie pueda registrarse como administrador. Valida usuario y correo únicos (`409`) y contraseña de al menos 6 caracteres (`400`). Los roles `STAFF`, `ADMIN` y `OWNER` se asignan directamente en `db_seguridad`.

El JWT incluye los claims `sub` (usuario), `roles` y `correo`. Las respuestas de usuarios nunca incluyen la contraseña.

### Token entre microservicios

Cuando un servicio llama a otro con WebClient (por ejemplo, `pedidos` → `clientes`), reenvía automáticamente el header `Authorization` de la petición original (`config/TokenRelayConfig` en inventario, pedidos, pagos, compras y promociones). Así el servicio consultado aplica sus reglas con el rol de quien hizo la petición.

## 🌐 Endpoints por microservicio

Todas las rutas se consumen a través del Gateway: `http://localhost:9090/...`

### 🔑 Autenticación — `service-usuarios-auth` (8090)
| Método | Ruta | Rol requerido |
|---|---|---|
| POST | `/api/v1/auth/registrar` | Público |
| POST | `/api/v1/auth/login` | Público |
| GET | `/api/v1/admin/usuarios` | ADMIN, OWNER |

### 👤 Clientes — `service-clientes` (8081)
Entidades: `Cliente` (nombre, apellido, telefono, mail, fechaRegistro, direccion), `Direccion` (direccion, comuna, region, referencia)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/clientes` |
| GET / GET {id} / POST / PUT {id} | `/api/v1/clientes/direcciones` |

### 📦 Catálogo — `service-catalogo` (8082)
Entidades: `Producto` (nombre, descripcion, precio, categoria, unidadMedida), `Categoria` (nombre, descripcion), `UnidadMedida` (nombre, abreviatura)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/productos` |
| GET / POST / PUT {id} | `/api/v1/productos/categorias` |
| GET / POST / PUT {id} | `/api/v1/productos/medidas` |

### 📊 Inventario — `service-inventario` (8083)
Entidad: `StockProducto` (productoId, cantidad, stockMinimo, stockMaximo)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} | `/api/v1/stock` |

### 🚚 Proveedores — `service-proveedores` (8084)
Entidades: `Proveedor` (rut, nombreEmpresa, razonSocial, direccion, contacto), `Contacto` (telefono, mail)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/proveedores` |
| GET | `/api/v1/proveedores/contactos` |

### 🧾 Pedidos — `service-pedidos` (8085)
Entidades: `Pedido` (clienteId, fechaPedido, fechaRetiro, estado, canalPedido, observacion, detallePedido), `DetallePedido` (productoId, cantidad, precioUnitario, subtotal)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/pedidos` |
| GET / GET {id} / POST / DELETE {id} | `/api/v1/pedidos/detalles` |

### 🛒 Compras — `service-compras` (8086)
Entidades: `OrdenDeCompra` (proveedorId, staffId, fecha, estado), `DetalleCompra` (productoId, cantidad, precioUnitario, subtotal)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/compras` |
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/compras/detalles` |

### 👔 Staff — `service-staff` (8087)
Entidades: `Empleado` (rut, nombre, apellido, telefono, mail, fechaIngreso, fechaTermino, activo, usuarioId, cargo), `Cargo` (nombre, descripcion, activo)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/empleados` |
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/empleados/cargos` |

### 💳 Pagos — `service-pagos` (8088)
Entidades: `Pagos` (monto, idPedido, metodo), `MetodoPago` (nombre, descripcion)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/pagos` |
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/pagos/metodos` |

### 🏷️ Promociones — `service-promociones` (8089)
Entidades: `Promocion` (nombre, descripcion, tipoDescuento, valorDescuento, fechaInicio, fechaTermino, activo), `ProductoPromocion` (productoId, cantidadMinima, promocion)

| Método | Ruta |
|---|---|
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/promociones` |
| GET / GET {id} / POST / PUT {id} / DELETE {id} | `/api/v1/promociones/productos` |

---

## 📑 Documentación Swagger centralizada

El Gateway agrega el Swagger UI de los 9 microservicios de dominio (no incluye `service-usuarios-auth`) en una sola interfaz:

```
http://localhost:9090/swagger-ui.html
```

Desde el selector superior se puede cambiar entre: Servicio Clientes, Servicio Catálogo, Servicio Inventario, Servicio Proveedores, Servicio Pedidos, Servicio Staff, Servicio Pagos, Servicio Promociones y Servicio Compras.

Cada microservicio también expone su propio Swagger individual en `http://localhost:{puerto}/swagger-ui.html`.

---

## 🌐 Integración con la página web

El frontend (proyecto **Fullstack-II-Front-End**) consume esta API con `fetch`, siempre a través del Gateway:

```
http://localhost:9090/api/v1/...
```

- **CORS:** el Gateway permite los orígenes `http://localhost:9090` (Swagger), `http://127.0.0.1:5500` y `http://localhost:5500` (Live Server de VS Code) y `http://localhost:3000` / `http://127.0.0.1:3000` (frontend Next.js con `npm run dev`). Para otro puerto, agregarlo en `globalcors` de `api-gateway/src/main/resources/application.yml`.
- El Gateway elimina el header `Origin` antes de reenviar la petición (`RemoveRequestHeader=Origin`), porque el `CorsConfig` de cada microservicio solo acepta `http://localhost:9090` y rechazaría la llamada.
- **Flujo:** la web hace login en `/api/v1/auth/login`, guarda el JWT y lo envía en el header `Authorization: Bearer <token>` de cada petición. Según el rol del token muestra la tienda (cliente), el panel de ventas (vendedor) o el panel de administración.

| Pantalla web | Endpoints que usa |
|---|---|
| Tienda (`productos.html`) | `GET /productos`, `GET /clientes/buscar`, `POST /clientes`, `POST /pedidos` |
| Registro (`registro.html`) | `POST /auth/registrar`, `POST /auth/login`, `POST /clientes` |
| Login (`login.html`) | `POST /auth/login` |
| Panel vendedor (`vendedor.html`) | `GET /productos`, `GET /pedidos` |
| Panel administrador (`admin.html`) | CRUD `/productos`, `GET /productos/categorias`, `GET /productos/medidas`, `GET/PUT/DELETE /pedidos`, `GET /admin/usuarios` |

---

## ▶️ Cómo levantar el proyecto

1. Iniciar **MySQL** (XAMPP) en el puerto 3306.
2. Importar `db_seguridad.sql` manualmente (las demás bases se autocrean al iniciar cada servicio).
3. Levantar `service-usuarios-auth` (8090) — emite los tokens que usarán los demás servicios.
4. Levantar el resto de microservicios de dominio en cualquier orden: `service-clientes`, `service-catalogo`, `service-inventario`, `service-proveedores`, `service-pedidos`, `service-compras`, `service-staff`, `service-pagos`, `service-promociones`.
5. Levantar `api-gateway` (9090) al final.
6. Probar todo a través de `http://localhost:9090`.

---

## 🧪 Flujo de prueba recomendado (Postman)

### 0. Obtener token JWT

**Registrar usuario**
```
POST http://localhost:9090/api/v1/auth/registrar
{
  "username": "cliente.prueba",
  "password": "Clave123",
  "correo": "cliente.prueba@correo.cl"
}
```
El usuario queda con rol `CLIENTE`. Para probar como vendedor o administrador, usar los usuarios de `db_seguridad.sql` (por ejemplo `staff.becs` o `admin.becs`).

**Login**
```
POST http://localhost:9090/api/v1/auth/login
{
  "username": "cliente.prueba",
  "password": "Clave123"
}
```
La respuesta es el JWT en texto plano. Se debe enviar en cada request posterior como header:
```
Authorization: Bearer <token>
```

### Orden recomendado para evitar errores por IDs inexistentes

1. Login → obtener token
2. `POST /api/v1/productos/categorias` y `POST /api/v1/productos/medidas`
3. `POST /api/v1/productos`
4. `POST /api/v1/clientes`
5. `POST /api/v1/stock` (requiere un `productoId` existente)
6. `POST /api/v1/proveedores`
7. `POST /api/v1/empleados/cargos` y `POST /api/v1/empleados`
8. `POST /api/v1/compras` (requiere `proveedorId` y `staffId` existentes)
9. `POST /api/v1/pedidos` (requiere `clienteId` y `productoId` existentes)
10. `POST /api/v1/pagos` (requiere `idPedido` existente)
11. `POST /api/v1/promociones` y `POST /api/v1/promociones/productos`

### Datos de prueba por servicio

**1. Clientes** — `POST /api/v1/clientes`
```json
{
  "nombre": "Matias",
  "apellido": "Fuentes",
  "telefono": "+56940123698",
  "mail": "matias.fuentes.test01@email.com",
  "fechaRegistro": "2026-06-21",
  "direccion": {
    "direccion": "Pasaje Los Cerezos 815",
    "comuna": "Maipú",
    "region": "Metropolitana",
    "referencia": "Casa de esquina con reja verde"
  }
}
```

**2. Catálogo** — `POST /api/v1/productos/categorias`
```json
{ "nombre": "Productos Naturales Test 01", "descripcion": "Categoría de prueba" }
```
`POST /api/v1/productos/medidas`
```json
{ "nombre": "Bolsa 500 gramos Test 01", "abreviatura": "500g-T01" }
```
`POST /api/v1/productos`
```json
{
  "nombre": "Mix Tropical Test 01",
  "descripcion": "Mezcla de frutos secos, pasas rubias y coco laminado",
  "precio": 6790,
  "categoria": { "id": 1 },
  "unidadMedida": { "id": 2 }
}
```

**3. Inventario** — `POST /api/v1/stock` (requiere `productoId` existente)
```json
{ "productoId": 3, "cantidad": 18000, "stockMinimo": 2000, "stockMaximo": 30000 }
```

**4. Proveedores** — `POST /api/v1/proveedores`
```json
{
  "rut": "79.456.123-8",
  "nombreEmpresa": "Comercial Semillas del Norte Test",
  "razonSocial": "Comercial Semillas del Norte SpA",
  "direccion": "Av. El Rosal 742, Huechuraba",
  "contacto": {
    "telefono": "+56224569874",
    "mail": "ventas.semillasnorte.test01@email.com"
  }
}
```

**5. Staff** — `POST /api/v1/empleados/cargos`
```json
{ "nombre": "Vendedor", "descripcion": "Atención de público y ventas en sucursal" }
```
`POST /api/v1/empleados`
```json
{
  "rut": "18.765.432-1",
  "nombre": "Camila",
  "apellido": "Soto",
  "telefono": "+56956781234",
  "mail": "camila.soto.test01@email.com",
  "fechaIngreso": "2026-06-21",
  "cargo": { "id": 1 }
}
```

**6. Compras** — `POST /api/v1/compras` (requiere `proveedorId` y `staffId` existentes)
```json
{
  "proveedorId": 1,
  "staffId": 1,
  "fecha": "2026-06-21",
  "estado": false
}
```
`POST /api/v1/compras/detalles`
```json
{
  "productoId": 3,
  "cantidad": 500,
  "precioUnitario": 3200,
  "subtotal": 1600000,
  "ordenDeCompra": { "id": 1 }
}
```

**7. Pedidos** — `POST /api/v1/pedidos` (requiere `clienteId` y `productoId` existentes)
```json
{
  "clienteId": 1,
  "fechaPedido": "2026-06-21",
  "fechaRetiro": "2026-06-23",
  "estado": false,
  "canalPedido": "WhatsApp",
  "observacion": "Pedido de prueba para defensa técnica",
  "detallePedido": {
    "productoId": 3,
    "cantidad": 3,
    "precioUnitario": 6790,
    "subtotal": 20370
  }
}
```

**8. Pagos** — `POST /api/v1/pagos/metodos`
```json
{ "nombre": "Transferencia", "descripcion": "Transferencia electrónica" }
```
`POST /api/v1/pagos` (requiere `idPedido` existente)
```json
{ "monto": 20370, "idPedido": 1, "metodo": { "id": 1 } }
```

**9. Promociones** — `POST /api/v1/promociones`
```json
{
  "nombre": "Descuento Fiestas Patrias",
  "descripcion": "20% de descuento en mix de frutos secos",
  "tipoDescuento": "PORCENTAJE",
  "valorDescuento": 20,
  "fechaInicio": "2026-09-01",
  "fechaTermino": "2026-09-20",
  "activo": true
}
```
`POST /api/v1/promociones/productos`
```json
{ "productoId": 3, "cantidadMinima": 2, "promocion": { "id": 1 } }
```

> Para `PUT` se usa el mismo cuerpo con los valores actualizados sobre la ruta `/{recurso}/{id}`, y para `DELETE` basta con `/{recurso}/{id}` sin cuerpo.

---

## ✅ Pruebas unitarias

Implementadas con **JUnit 5 + Mockito** (patrón AAA) en la capa de servicio de:

- `service-catalogo` → `ProductoServiceTest`
- `service-clientes` → `ClienteServiceTest`
- `service-inventario` → `StockProductoServiceTest`
- `service-proveedores` → `ProveedorServiceTest`
- `service-compras` → `OrdenDeCompraServiceTest`
- `service-pagos` → `PagosServiceTest`

El resto de los servicios (`service-pedidos`, `service-promociones`, `service-staff`, `service-usuarios-auth`, `api-gateway`) solo cuentan con el test de carga de contexto (`*ApplicationTests`) generado por Spring Initializr.

---

## 📁 Estructura del repositorio

```
├── api-gateway/                 # Punto de entrada (9090) + filtro JWT propio
├── service-usuarios-auth/       # Login, registro y emisión de JWT (8090)
├── service-clientes/            # (8081)
├── service-catalogo/            # (8082)
├── service-inventario/          # (8083)
├── service-proveedores/         # (8084)
├── service-pedidos/             # (8085)
├── service-compras/             # (8086)
├── service-staff/               # (8087)
├── service-pagos/               # (8088)
├── service-promociones/         # (8089)
├── db_clientes.sql
├── db_catalogo.sql
├── db_inventario.sql
├── db_proveedores.sql
├── db_pedidos.sql
├── db_compras.sql
├── db_staff.sql
├── db_pagos.sql
├── db_promociones.sql
└── db_seguridad.sql
```

Cada microservicio sigue la misma estructura interna: `model/` (entidades JPA), `repository/`, `service/`, `controller/`, `config/` (`SecurityConfig`, `CorsConfig`, `OpenApiConfig`).
