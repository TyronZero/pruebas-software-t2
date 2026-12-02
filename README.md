# Pruebas de Software T2

Proyecto para la segunda evaluación del curso Pruebas de Software (DCGS12424) de Cibertec. El trabajo incluye una prueba web y otra de API.

## Reparto del trabajo

- **Jhaser (punto 1):** preparar el proyecto Maven, agregar las herramientas necesarias y mantener el repositorio público.
- **Sunming (punto 2):** probar una página pública, revisar su título y un texto esperado, mostrar el resultado en consola y cerrar el navegador.
- **Jonathan (punto 3):** hacer una petición GET a una API y comprobar que responda con código 200 y que el cuerpo no esté vacío. También crear el `.feature`, los pasos de Cucumber y el TestRunner de Serenity.
- **Américo (punto 4 y video):** ejecutar las pruebas, revisar el reporte de Serenity, preparar las capturas y grabar el video.

## Estructura

```text
src/test/java/io/github/tyronzero/web/   Prueba web
src/test/java/io/github/tyronzero/api/   Prueba de API
src/test/resources/features/             Archivo .feature
evidencias/                              Capturas para la entrega
```

Los `.gitkeep` están ahí para que Git conserve las carpetas vacías. Se pueden quitar cuando haya archivos en ellas.

## Ramas y pull requests

Sunming y Jonathan pueden trabajar al mismo tiempo, cada uno desde la versión actual de `main`. Sunming trabaja en `sunming-web` y Jonathan en `jonathan-api`. No hagan cambios directamente en `main`: suban su rama y abran un pull request para que Jhaser lo revise.

Clonen el repositorio y cambien a la rama que les corresponde:

```bash
git clone https://github.com/TyronZero/pruebas-software-t2.git
cd pruebas-software-t2

# Sunming
git switch --track origin/sunming-web

# Jonathan (usar en lugar del comando de Sunming)
# git switch --track origin/jonathan-api
```

Después de hacer un commit, suban los cambios con:

```bash
git push origin HEAD
```

Antes de abrir el pull request, ejecuten las pruebas:

```bash
./mvnw clean verify
```

Si `main` cambió mientras trabajaban, actualicen su rama y vuelvan a ejecutar las pruebas:

```bash
git fetch origin
git merge origin/main
./mvnw clean verify
git push origin HEAD
```

Si aparece un conflicto, resuélvanlo y ejecuten `./mvnw clean verify` otra vez. Para subir ramas a este repositorio, Jhaser debe agregarlos como colaboradores con permiso de escritura. Si no tienen acceso, pueden hacer un fork y abrir el pull request desde allí.

Américo empieza cuando las pruebas web y de API ya estén en `main`. En ese momento, crea y publica su rama:

```bash
git switch main
git pull origin main
git switch -c americo-evidencias
git push -u origin HEAD
```

## Ejecutar el proyecto

Se necesita Java 17 o superior, Chrome o Firefox y conexión a internet. Desde la carpeta del proyecto, ejecuten:

```bash
./mvnw clean verify
```

En Windows:

```bat
mvnw.cmd clean verify
```

La primera ejecución puede tardar porque Maven descarga las dependencias. El reporte de Serenity queda en `target/site/serenity/index.html`.

## Entrega

En Blackboard se entrega el documento de Word del examen con las respuestas y capturas, además de un ZIP del proyecto. Las capturas deben mostrar las pruebas aprobadas en la consola y el reporte de Serenity abierto. Américo agregará el enlace al video cuando esté listo.

Antes de entregar, revisen que el proyecto incluya las pruebas web y de API, el `.feature`, los pasos de Cucumber, el TestRunner, las capturas y el video. El repositorio sirve para coordinar el trabajo; la entrega oficial es en Blackboard.
