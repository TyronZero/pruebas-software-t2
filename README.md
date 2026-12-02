# Pruebas de Software — T2

Proyecto del curso **Pruebas de Software (DCGS12424)** de Cibertec. Aquí reuniremos una prueba de una página web y otra de una API, según el enunciado de la segunda evaluación.

## Qué hará cada integrante

| Punto | Responsable | Trabajo |
| --- | --- | --- |
| 1 | [tyronzero](https://github.com/tyronzero) | Preparar el proyecto Maven, agregar las herramientas necesarias y mantener este repositorio público. |
| 2 | Sunming | Crear la prueba web: abrir una página pública, leer su título, comprobar que contiene el texto esperado, mostrar el resultado en consola y cerrar el navegador. |
| 3 | Jonathan | Crear la prueba de API: hacer una petición GET, comprobar que responde con código 200 y que no llega vacía. Incluir el archivo `.feature`, los pasos de Cucumber y el TestRunner de Serenity. |
| 4 y video | Américo | Ejecutar las pruebas, comprobar el reporte de Serenity, tomar las capturas y grabar el video de demostración. |

## Cómo está organizado

```text
src/test/java/io/github/tyronzero/web/   Prueba web de Sunming
src/test/java/io/github/tyronzero/api/   Prueba de API de Jonathan
src/test/resources/features/             Archivo .feature de Jonathan
evidencias/                              Capturas para la entrega
```

Los archivos `.gitkeep` solo mantienen visibles las carpetas vacías. Se pueden borrar cuando ya haya archivos de pruebas en ellas.

## Cómo ejecutar el proyecto

Se necesita **Java 17 o superior**, un navegador Chrome o Firefox y conexión a internet. Desde la carpeta del proyecto, ejecutar:

```bash
./mvnw clean verify
```

En Windows, usar `mvnw.cmd clean verify`. La primera ejecución descarga Maven y las dependencias, por lo que puede tardar más.

Cuando estén listas las pruebas, la consola mostrará su resultado. Para ver el reporte de Serenity, abrir `target/site/serenity/index.html` en el navegador. Ahora mismo el proyecto compila y genera el reporte, pero marca **0 pruebas**: Sunming y Jonathan aún deben añadir las suyas.

## Qué entregar

El profesor pide subir a **Blackboard** el mismo documento de Word del examen con las respuestas y capturas, junto con un **ZIP del proyecto**. Las capturas deben mostrar las pruebas aprobadas en la consola y el reporte de Serenity abierto en el navegador. Américo agregará el enlace del video cuando esté listo.

Antes de entregar, comprobar que estén la prueba web, la prueba de API, el archivo `.feature`, los pasos de Cucumber, el TestRunner, las capturas y el video. El repositorio público ayuda al equipo a trabajar junto, pero la entrega oficial se hace en Blackboard.
