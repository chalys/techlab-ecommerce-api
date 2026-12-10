# TechLab E-commerce — API REST

Backend del proyecto final del curso **Back-End en Java**. API RESTful para gestionar productos, categorías y pedidos de un e-commerce, construida con **Spring Boot 4**, **Maven**, **MySQL** y **JPA/Hibernate**.

---

## 🧱 Stack

| Capa | Tecnología |
|------|-----------|
| Lenguaje | Java 25 |
| Framework | Spring Boot 4.2.0 |
| Build | Maven (wrapper incluido) |
| Persistencia | Spring Data JPA + Hibernate 7 |
| Base de datos | MySQL 8.4 |
| Validación | Jakarta Bean Validation |
| Servidor | Tomcat embebido (puerto 8080) |

---

## 📁 Estructura
```
src/main/java/com/techlab/ecommerce/
├── EcommerceApplication.java
├── config/ # CORS
├── controller/ # Endpoints REST
├── dto/ # Request/Response (records)
├── entity/ # Entidades JPA
├── exception/ # Excepciones de dominio + handler global
├── repository/ # Spring Data repositories
└── service/ # Lógica de negocio
```
```
database/
└── schema.sql # Script de creación de BD y tablas
```
---
## 🌐 CORS

Configurado en application.properties:

```properties
app.cors.allowed-origins=http://localhost:5500,http://127.0.0.1:5500,https://chalys.github.io
```
---

## 🚀 Puesta en marcha

1. **Crear la base de datos** (MySQL en `localhost:3306`):
```bash
    mysql -u root -p < database/schema.sql
```

2. **Configurar credenciales** en src/main/resources/application.properties:
```
    spring.datasource.username=root
    spring.datasource.password=TU_PASSWORD
    spring.jpa.hibernate.ddl-auto=update
```

3. **Ejecutar**:
```bash
    ./mvnw spring-boot:run
```
API en http://localhost:8080.

### 🔌 Endpoints

| Método |  Ruta | Descripción |
|---|---|---|
| GET | /api/categorias |	Lista categorías |
| POST | /api/categorias |	Crea categoría |
| GET | /api/productos |	Lista productos |
| GET |	/api/productos/{id} |	Detalle de producto |
| POST |	/api/productos |	Crea producto |
| DELETE |	/api/productos/{id} |	Elimina producto |
| GET |	/api/pedidos |	Lista pedidos |
| GET |	/api/pedidos/{id} |	Detalle con líneas |
| POST |	/api/pedidos |	Crea pedido (valida y descuenta stock) |

**Ejemplo** — crear producto:
```json
{ "nombre": "Mouse", "precio": 25.50, "stock": 50, "categoriaId": 1 }
```
**Ejemplo** — crear pedido:
```json
{ "items": [ { "productoId": 1, "cantidad": 2 } ] }
```

### ⚠️ Errores

Formato uniforme:
```json
{ "codigo": "STOCK_INSUFICIENTE", "mensaje": "...", "timestamp": "..." }
```
```
Código	HTTP
PRODUCTO_NO_ENCONTRADO / PEDIDO_NO_ENCONTRADO	404
PRODUCTO_DUPLICADO	409
STOCK_INSUFICIENTE / VALIDACION	400
```
La creación de pedidos valida stock de todos los ítems antes de descontar; si algo falla, no se modifica nada (transacción con rollback).
