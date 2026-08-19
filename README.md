# Climalert 🌡️
 
Servicio autónomo de monitoreo climático y envío automático de alertas, desarrollado con **Spring Boot** como práctica de clase de la cátedra **Diseño de Sistemas de Información** (UTN FRBA).
 
## Qué hace
 
Climalert no tiene interfaz gráfica: corre como un servicio en background que se conecta periódicamente a un proveedor meteorológico externo, guarda el histórico de datos climáticos y dispara alertas por correo cuando detecta condiciones peligrosas.
 
### 1. Integración con proveedor externo de clima
- Se integra vía REST con **WeatherAPI**, consumiendo el endpoint `/current.json`.
- Consulta una ubicación fija (por ejemplo, CABA).
- Cada **5 minutos** obtiene los datos climáticos actuales y los almacena localmente para registro histórico.
### 2. Procesamiento de alertas meteorológicas
- Cada **1 minuto** analiza la última información disponible del clima.
- Se considera **alerta** cuando la temperatura supera los 35° y la humedad supera el 60%.
### 3. Notificación por correo electrónico
- Al generarse una alerta, envía un correo con el detalle completo del clima a:
  - `admin@clima.com`
  - `emergencias@clima.com`
  - `meteorologia@clima.com`
## Diseño
 
Dos tareas programadas (`@Scheduled`) independientes y desacopladas entre sí: una de **ingesta** (fetch + persistencia cada 5 min) y otra de **evaluación de alertas** (análisis + notificación cada 1 min), separando la frecuencia de obtención de datos de la frecuencia de análisis.
 
## Stack
 
Java, Spring Boot, integración REST con WeatherAPI, tareas programadas (`@Scheduled`), envío de correo (Spring Mail).
