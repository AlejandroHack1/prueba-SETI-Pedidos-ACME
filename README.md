# 📦 Pedidos API - Spring Boot (ACME)

API REST desarrollada en Spring Boot para el proceso de abastecimiento de pedidos.  
Convierte solicitudes JSON a XML (SOAP simulado) y transforma la respuesta XML a JSON.

---

## 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Maven
- Docker
- REST + XML (SOAP simulado)

---
POST /api/pedidos

## 📤 Request (JSON)
```json
{
  "numPedido": "75630275",
  "cantidadPedido": 1,
  "codigoEAN": "00110000765191002104587",
  "nombreProducto": "Armario INVAL",
  "numDocumento": "1113987400",
  "direccion": "CR 72B 45 12 APT 301"
}
```
---

## 🔄 Transformación interna (XML SOAP)
```json
<EnvioPedidoRequest>
   <pedido>75630275</pedido>
   <Cantidad>1</Cantidad>
   <EAN>00110000765191002104587</EAN>
   <Producto>Armario INVAL</Producto>
   <Cedula>1113987400</Cedula>
   <Direccion>CR 72B 45 12 APT 301</Direccion>
</EnvioPedidoRequest>
```
---

## 📥 Response (JSON)
```json
{
  "codigoEnvio": "80375472",
  "estado": "Entregado exitosamente al cliente"
}
```
---

## ⚙️ Ejecución del proyecto

### 1️⃣ Compilar el proyecto
```json
mvn clean package
```
### 2️⃣ Ejecutar con Maven
```json
mvn spring-boot:run
```
### 3️⃣ Ejecutar con Docker

🔹 Construir imagen
```json
docker build -t pedidos-api .
```
🔹 Ejecutar contenedor
```json
docker run -p 8080:8080 pedidos-api
```
