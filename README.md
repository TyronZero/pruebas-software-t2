# Pruebas de Software — T2

Proyecto del curso **Pruebas de Software (DCGS12424)** de Cibertec. Aquí reuniremos una prueba de una página web y otra de una API, según el enunciado de la segunda evaluación.

## Qué hará cada integrante

| Punto | Responsable | Trabajo |
| --- | --- | --- |
| 1 | [Jhaser](https://github.com/TyronZero) | Preparar el proyecto Maven, agregar las herramientas necesarias y mantener este repositorio público. |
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

## Orden de trabajo y ramas

1. **Sunming y Jonathan empiezan ahora, en paralelo.** Cada uno trabaja desde la versión actual de `main`, sin esperar al otro. Sunming usa la rama `sunming-web` y Jonathan usa `jonathan-api`.
2. Cada uno sube sus cambios a su rama y abre una **solicitud de incorporación (pull request)** hacia `main`. Jhaser revisa el trabajo y lo incorpora. No se suben cambios directamente a `main`.
3. Si una de las dos partes ya entró a `main`, quien siga trabajando actualiza su rama con `main` y vuelve a ejecutar las pruebas antes de incorporarla. Así se detectan posibles conflictos a tiempo.
4. **Américo espera a que las pruebas web y API estén en `main`.** Entonces crea su trabajo en la rama `americo-evidencias`, ejecuta el proyecto completo, prepara capturas y video, y abre su propia solicitud de incorporación.

Para subir cambios a las ramas de este repositorio, Jhaser debe agregar a los compañeros como colaboradores en GitHub con permiso de escritura. Si aún no tienen ese permiso, pueden hacer una copia del repositorio en su cuenta (fork) y enviar desde allí su pull request.

Para empezar, clonar el repositorio y entrar a la rama asignada:

```bash
git clone https://github.com/TyronZero/pruebas-software-t2.git
cd pruebas-software-t2
git switch --track origin/sunming-web    # Sunming
# git switch --track origin/jonathan-api  # Jonathan, en lugar de la línea anterior
```

Después de guardar sus cambios, cada uno hace un commit y sube su rama con `git push origin HEAD`. Américo crea su rama **después** de que Jhaser haya incorporado las dos pruebas:

```bash
git switch main
git pull origin main
git switch -c americo-evidencias
git push -u origin HEAD
```

Antes de pedir que se incorpore una rama, ejecutar `./mvnw clean verify`. Si `main` cambió mientras se trabajaba:

```bash
git fetch origin
git merge origin/main
./mvnw clean verify
git push origin HEAD
```

Si Git muestra un conflicto, hay que resolverlo en los archivos señalados y volver a ejecutar las pruebas. Trabajar en ramas distintas reduce los conflictos, pero no los elimina por completo.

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
