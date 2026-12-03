Feature: Consulta de usuarios en API pública

Scenario: Obtener lista de usuarios con GET
Given que consumo el servicio de usuarios
When realizo una petición GET
Then el código de respuesta debe ser 200
And la lista de usuarios no debe estar vacía