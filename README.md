# 📝 Pendientes API (SOAP Service)

Sistema de gestión de pendientes (CRUD) desarrollado con **Spring Boot** utilizando el protocolo **SOAP**, persistencia en **MySQL** 
---

## 🚀 Características

* **CRUD Completo:** Crear, Leer, Actualizar y Eliminar pendientes.
* **Contrato Primero (WSDL):** Generación automática de clases Java mediante esquemas XSD.
* **Seguridad:** Autenticación compatible con SOAP (vía Headers HTTP).
* **Persistencia:** Integración robusta con Spring Data JPA.

---

## 🛠️ Tecnologías Utilizadas

* **Backend:** Java 21, Spring Boot 3.x
* **Web Services:** Spring Web Services, WSDL4J
* **Base de Datos:** MySQL
* **Herramientas de Testing:** SoapUI / Postman

---

## 📋 Requisitos Previos

* **JDK 21** o superior.
* **Maven 3.9+**.
* **MySQL Server** configurado y corriendo localmente.

---

## ⚙️ Configuración e Instalación

### 1. Clonar el repositorio
```bash
git clone https://github.com/Santiago-dev12/Pendientes-API.git
```
### 2. Configurar la Base de Datos
Edita el archivo `src/main/resources/application.properties` con tus credenciales de MySQL:

```properties
server.port=8084
spring.jpa.hibernate.ddl-auto=update
db.host =localhost
db.port =3306
db.name=tu_base_de_datos
db.pass=tu_contraseña
db.user=tu_usuario
```
### 3. Generar Clases y Compilar
```bash
mvn clean compile
```
### 4. Ejecutar la aplicación
```bash
mvn spring-boot:run
```
## 🔍 Uso del Servicio (SOAP)

Una vez iniciada la aplicación, el contrato del servicio (**WSDL**) estará disponible en la siguiente URL:

👉 `http://localhost:8084/ws/pendientes.wsdl`

### Operaciones Disponibles:

| Operación | Descripción |
| :--- | :--- |
| `savePendienteRequest` | Crea un nuevo registro o actualiza uno existente (si se provee ID). |
| `getPendienteRequest` | Obtiene los detalles de un pendiente mediante su ID. |
| `getTodosLosPendientesRequest` | Recupera la lista completa de pendientes almacenados. |
| `deletePendienteRequest` | Elimina un pendiente de la base de datos por ID. |
