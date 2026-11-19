# Ejercicio 4.1.1 - Notificador de Cambio de Temperatura
## Contexto del Problema
- Una estación meteorológica digital necesita actualizar simultáneamente múltiples pantallas informativas distribuidas en el edificio cada vez que la temperatura ambiente experimenta una variación significativa.
## Objetivo
- Comprender la estructura básica y el propósito fundamental del patrón Observer mediante la relación de uno a muchos entre un sujeto observable y sus observadores dependientes.
### Requisitos funcionales:
* Permitir registrar y desvincular pantallas u otros dispositivos interesados en recibir los cambios meteorológicos.
* Notificar automáticamente a todos los dispositivos suscritos cada vez que se actualice el valor de la temperatura en el sensor principal.
### Restricciones técnicas:
* El sujeto observable debe mantener una colección interna genérica de observadores sin conocer los detalles de implementación de cada dispositivo visual.
* Los observadores deben implementar una interfaz común que declare el método de recepción de la actualización.
# Salida por Consola
<img width="743" height="508" alt="image" src="https://github.com/user-attachments/assets/0e0ec5a7-ed5e-4042-b117-f65d47cf3ad6" />
