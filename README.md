# Insurance Validation Mock Service

Microservicio mock que simula un servicio externo de validación de cobertura de seguros médicos.

## 📋 Descripción

Este servicio simula el comportamiento de una aseguradora real, validando la cobertura de servicios médicos según el tipo de afiliación del paciente y calculando los montos de copago y cobertura.

## 🚀 Tecnologías

- Java 17
- Spring Boot 3.5.10
- Spring Web
- Swagger/OpenAPI
- Maven

## 📦 Características

- ✅ Validación de cobertura por tipo de afiliación
- ✅ Cálculo automático de copagos
- ✅ Generación de códigos de autorización
- ✅ API REST documentada con Swagger
- ✅ Sin autenticación (servicio interno)

## 🏃 Ejecutar
```bash
mvn clean install
mvn spring-boot:run
```

El servicio arranca en: `http://localhost:8081`

## 📚 Documentación API

Swagger UI: `http://localhost:8081/swagger-ui.html`

## 🔗 Endpoints

### Validar Cobertura
```
POST /api/insurance/validate
```

**Request:**
```json
{
  "patientDocumentNumber": "1234567890",
  "affiliationType": "CONTRIBUTIVO",
  "serviceType": "CONSULTA",
  "estimatedCost": 150000
}
```

**Response:**
```json
{
  "approved": true,
  "coveragePercentage": 80,
  "copayAmount": 30000,
  "coveredAmount": 120000,
  "totalCost": 150000,
  "message": "Cobertura aprobada según plan CONTRIBUTIVO para servicio CONSULTA",
  "authorizationCode": "AUTH-A1B2C3D4",
  "validationDate": "2024-01-28T15:30:00"
}
```

### Health Check
```
GET /api/insurance/health
```

## 📊 Lógica de Cobertura

### CONTRIBUTIVO
- Consulta: 80%
- Procedimiento: 85%
- Cirugía: 90%

### SUBSIDIADO
- Consulta: 95%
- Procedimiento: 95%
- Cirugía: 95%

### ESPECIAL
- Consulta: 90%
- Procedimiento: 90%
- Cirugía: 92%

## 🔧 Configuración

Puerto: `8081` (configurable en `application.properties`)

## 📝 Notas

- Este es un servicio mock para desarrollo y testing
- No requiere base de datos
- Las validaciones se calculan en memoria
- Los códigos de autorización son generados aleatoriamente

## 👨‍💻 Autor

Desarrollado como parte del sistema MediTrack - RIWI 2026