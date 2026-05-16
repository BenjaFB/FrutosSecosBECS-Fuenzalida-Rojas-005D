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


📌 Service Clientes
URL: http://localhost:8081

Endpoints:
- GET /clientes
- GET /clientes/{id}
- POST /clientes
- PUT /clientes/{id}
- DELETE /clientes/{id}

- GET /direcciones
- GET /direcciones/{id}
- POST /direcciones
- PUT /direcciones/{id}
- DELETE /direcciones/{id}

---

📌 Service Catálogo
URL: http://localhost:8082

Endpoints:
- GET /productos
- GET /productos/{id}
- POST /productos
- PUT /productos/{id}
- DELETE /productos/{id}

- GET /productos/categorias
- GET /productos/categorias/{id}
- POST /productos/categorias
- PUT /productos/categorias/{id}
- DELETE /productos/categorias/{id}

- GET /productos/medidas
- GET /productos/medidas/{id}
- POST /productos/medidas
- PUT /productos/medidas/{id}
- DELETE /productos/medidas/{id}

---

📌  Service Inventario
URL: http://localhost:8083

Endpoints:
- GET /inventario
- GET /inventario/{id}
- POST /inventario
- PUT /inventario/{id}
- DELETE /inventario/{id}

---

📌 Service Proveedores
URL: http://localhost:8084

Endpoints:
- GET /proveedores
- GET /proveedores/{id}
- POST /proveedores
- PUT /proveedores/{id}
- DELETE /proveedores/{id}

---

📌 Service Pedidos
URL: http://localhost:8085

Endpoints:
- GET /pedidos
- GET /pedidos/{id}
- POST /pedidos
- PUT /pedidos/{id}
- DELETE /pedidos/{id}

- GET /pedidos/detalles
- GET /pedidos/detalles/{id}
- POST /pedidos/detalles
- PUT /pedidos/detalles/{id}
- DELETE /pedidos/detalles/{id}


