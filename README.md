# Spring Boot Supermarket API

Proyecto de ejemplo desarrollado con **Spring Boot**, **JPA**, **Spring Data**, y **Spring Security**.  
Incluye funcionalidades de gestión de datos de un supermercado, consultas avanzadas, paginación, ordenación, seguridad con JWT y auditoría de entidades.

---

## 📌 Características principales

- ✅ CRUD completo de entidades (Productos, Categorías, Clientes, Compras).  
- ✅ Consultas avanzadas con **Spring Data JPA** y **Query Methods**.  
- ✅ Filtrado y ordenación dinámica de datos con **Paging and Sorting Repository**.  
- ✅ Uso de **JPQL** y consultas **SQL nativas**.  
- ✅ Auditoría de entidades con Spring Data JPA y listeners personalizados.  
- ✅ Gestión de usuarios, roles y permisos con **Spring Security**.  
- ✅ Autenticación y autorización con **JSON Web Tokens (JWT)**.  
- ✅ Configuración de CORS, CSRF y reglas de acceso para APIs REST.  
- ✅ Ejecución de **stored procedures** y transacciones ACID con `@Transactional`.  

---

## 🗂️ Estructura del proyecto

- `model/` → Clases de entidades JPA.  
- `repository/` → Repositorios de Spring Data.  
- `service/` → Lógica de negocio y servicios de dominio.  
- `controller/` → Controladores REST para exponer APIs.  
- `security/` → Configuración de Spring Security y JWT.  
- `config/` → Configuración general del proyecto (application.properties, perfiles, etc.).  

---

## ⚙️ Requisitos

- [Java 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)  
- [Spring Boot 3+](https://spring.io/projects/spring-boot)  
- Base de datos MySQL  

---

## 🚀 Ejecución del proyecto

1. Clonar el repositorio:
   git clone https://github.com/SiliusJM/springboot-jpa-security-demo.git
