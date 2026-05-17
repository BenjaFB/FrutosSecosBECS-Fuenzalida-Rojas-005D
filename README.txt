Sistema de Gestión de Sucursal BECS 🌰

Sistema desarrollado para la gestión integral de la sucursal de venta de frutos secos BECS, ubicada en Maipú.
El objetivo principal del proyecto es modernizar los procesos internos del negocio, reemplazando registros manuales en cuadernos y archivos Excel por una arquitectura basada en microservicios.

📌 Descripción del Proyecto

El sistema permite administrar de manera centralizada:

Clientes
Catálogo de productos
Inventario
Proveedores
Pedidos

La solución fue diseñada utilizando una arquitectura de microservicios con Spring Boot y un API Gateway como punto de entrada principal.

🏗️ Arquitectura de Microservicios
Microservicio	Puerto	Descripción
api-gateway	9090	Punto de acceso principal del sistema
service-clientes	8081	Gestión de clientes
service-catalogo	8082	Administración del catálogo de productos
service-inventario	8083	Control de stock e inventario
service-proveedores	8084	Gestión de proveedores
service-pedidos	8085	Administración de pedidos


🛠️ Tecnologías Utilizadas
💻 Entorno de Desarrollo
IDE: Visual Studio Code
Lenguaje: Java 21
Framework: Spring Boot
Base de Datos: MySQL (XAMPP)
Pruebas API: Postman
Control de versiones: GitHub
📦 Dependencias Utilizadas

El proyecto utiliza las siguientes dependencias de Spring Boot:

Spring Data JPA
MySQL Driver
Lombok
Spring Web
Validation
Spring Reactive Web
Spring Cloud Gateway (con modificaciones en el pom.xml)


🗄️ Bases de Datos
Cada microservicio posee su propia base de datos independiente.

Base de Datos	Microservicio
db_clientes	service-clientes
db_catalogo	service-catalogo
db_inventario	service-inventario
db_pedidos	service-pedidos
db_proveedores	service-proveedores

🌐 Endpoints por Microservicio

📌 API Gateway
URL: http://localhost:9090
Endpoints:
http://localhost:9090/productos/categorias
http://localhost:9090/productos/medidas
http://localhost:9090/productos
http://localhost:9090/clientes
http://localhost:9090/clientes/direcciones
http://localhost:9090/stock
http://localhost:9090/pedidos
http://localhost:9090/pedidos/detalles
http://localhost:9090/proveedores

✅ Orden recomendado para probar
Para evitar errores por IDs inexistentes, se recomienda probar en este orden:
1. GET /productos
2. GET /clientes
3. POST /clientes
4. POST /productos/categorias
5. POST /productos/medidas
6. POST /productos
7. POST /inventario
8. POST /proveedores
9. POST /pedidos


🧪 Datos de prueba para CRUD en Postman

Los siguientes datos fueron preparados para evitar conflictos con los registros ya existentes en las bases de datos del proyecto.

🌐 1. Service Clientes
URL: http://localhost:8081/clientes
GATEWAY: http://localhost:9090/clientes

🧪 Crear cliente
POST /clientes
{
  "nombre": "Matias",
  "apellido": "Fuentes",
  "telefono": "+56940123698",
  "mail": "matias.fuentes.test01@email.com",
  "fechaRegistro": "2026-05-16",
  "direccion": {
    "direccion": "Pasaje Los Cerezos 815",
    "comuna": "Maipú",
    "region": "Metropolitana",
    "referencia": "Casa de esquina con reja verde"
  }
}

🧪 Listar clientes
GET /clientes

🧪 Buscar cliente por ID
GET /clientes/{id}


🧪 Actualizar cliente
PUT /clientes/{id}
JSON:
{
  "nombre": "Matias",
  "apellido": "Fuentes",
  "telefono": "+56940123698",
  "mail": "matias.fuentes.actualizado01@email.com",
  "fechaRegistro": "2026-05-16",
  "direccion": {
    "direccion": "Av. Segunda Transversal 2045",
    "comuna": "Maipú",
    "region": "Metropolitana",
    "referencia": "Departamento 305"
  }
}

🧪 Eliminar cliente
DELETE /clientes/{id}

---

🌐 2. Service Catálogo
URL:http://localhost:8082/productos
Gateway:http://localhost:9090/productos


🧪 Crear categoría
POST /productos/categorias
{
  "nombre": "Productos Naturales Test 01",
  "descripcion": "Categoría de prueba para productos naturales y saludables"
}

🧪 Crear unidad de medida
POST /productos/medidas
JSON:
{
  "nombre": "Bolsa 500 gramos Test 01",
  "abreviatura": "500g-T01"
}


🧪 Crear producto
> Para este ejemplo se usan `categoria.id = 1` y `unidadMedida.id = 2`, que ya existen en la base de datos. También se pueden reemplazar por los ID creados en los pasos anteriores.
POST /productos
JSON:
{
  "nombre": "Mix Tropical Test 01",
  "descripcion": "Mezcla de frutos secos, pasas rubias y coco laminado",
  "precio": 6790,
  "categoria": {
    "id": 1
  },
  "unidadMedida": {
    "id": 2
  }
}

🧪 Listar productos
GET /productos

GET /productos/{id}

🧪 Actualizar producto
PUT /productos/{id}
JSON:
{
  "nombre": "Mix Tropical Premium Test 01",
  "descripcion": "Mezcla premium de frutos secos, pasas rubias y coco laminado",
  "precio": 7490,
  "categoria": {
    "id": 1
  },
  "unidadMedida": {
    "id": 2
  }
}

🧪 Eliminar producto
DELETE /productos/{id}

---

🌐 3. Service Inventario

URL:http://localhost:8083
http://localhost:9090/stock

Para crear stock, debe existir previamente el producto indicado en `productoId`.
Se puede usar un producto ya existente, por ejemplo `productoId = 3`, o el ID del producto creado en Service Catálogo.

🧪 Crear stock de producto

POST /stock
JSON
{
  "productoId": 3,
  "cantidad": 18000,
  "stockMinimo": 2000,
  "stockMaximo": 30000
}

🧪 Listar stock
GET /stock

🧪 Buscar stock por ID
GET /stock/{id}

🧪 Actualizar stock
PUT /stock/{id}
JSON
{
  "productoId": 3,
  "cantidad": 22000,
  "stockMinimo": 2500,
  "stockMaximo": 35000
}

🧪 Eliminar stock
DELETE /stock/{id}

---

🌐 4. Service Proveedores

URL:http://localhost:8084
GATEWAY: http://localhost:9090/proveedores

🧪 Crear proveedor

POST /proveedores
JSON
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

🧪 Listar proveedores

GET /proveedores

🧪 Buscar proveedor por ID
GET /proveedores/{id}


🧪 Actualizar proveedor

PUT /proveedores/{id}
JSON
{
  "rut": "79.456.123-8",
  "nombreEmpresa": "Comercial Semillas del Norte Actualizada",
  "razonSocial": "Comercial Semillas del Norte SpA",
  "direccion": "Av. El Rosal 742, Huechuraba",
  "contacto": {
    "telefono": "+56224569874",
    "mail": "contacto.semillasnorte.actualizado01@email.com"
  }
}

🧪 Eliminar proveedor

DELETE /proveedores/{id}

---

🌐 5. Service Pedidos

URL:http://localhost:8085/pedidos
GATEWAY: http://localhost:9090/pedidos

> Para crear un pedido, debe existir previamente:
> * Un cliente en Service Clientes.
> * Un producto en Service Catálogo.
> En este ejemplo se usan datos ya existentes:
> * `clienteId = 3`
> * `productoId = 2`

🧪 Crear pedido con detalle

POST /pedidos
JSON
{
  "clienteId": 3,
  "fechaPedido": "2026-05-16",
  "fechaRetiro": "2026-05-18",
  "estado": false,
  "canalPedido": "WhatsApp",
  "observacion": "Pedido de prueba para defensa técnica",
  "detallePedido": {
    "productoId": 2,
    "cantidad": 3,
    "precioUnitario": 5000,
    "subtotal": 15000
  }
}

🧪 Listar pedidos

GET /pedidos

🧪 Buscar pedido por ID

GET /pedidos/{id}

🧪 Actualizar pedido

PUT /pedidos/{id}
JSON
{
  "clienteId": 3,
  "fechaPedido": "2026-05-16",
  "fechaRetiro": "2026-05-19",
  "estado": true,
  "canalPedido": "WhatsApp",
  "observacion": "Pedido actualizado y entregado correctamente",
  "detallePedido": {
    "productoId": 2,
    "cantidad": 4,
    "precioUnitario": 5000,
    "subtotal": 20000
  }
}

🧪 Eliminar pedido

DELETE /pedidos/{id}
