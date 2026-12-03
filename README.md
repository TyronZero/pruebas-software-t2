# Pruebas de Software T2

Este es el repositorio del trabajo de la segunda evaluación de Pruebas de Software (DCGS12424), de Cibertec. Vamos a incluir una prueba web y una prueba de API.

## Quién hace cada parte

- **Jhaser (punto 1):** preparo el proyecto Maven, agrego las dependencias y mantengo público el repositorio.
- **Sunming (punto 2):** prepara una prueba web que abra una página pública, revise el título y el texto esperado, muestre el resultado en consola y cierre el navegador.
- **Jonathan (punto 3):** hace una petición GET a una API y comprueba que responda con código 200 y que el cuerpo no esté vacío. También agrega el `.feature`, los pasos de Cucumber y el TestRunner de Serenity.
- **Américo (punto 4 y video):** ejecuta las pruebas, revisa el reporte de Serenity, prepara las capturas y graba el video.

## Carpetas del proyecto

```text
src/test/java/io/github/tyronzero/web/   Prueba web
src/test/java/io/github/tyronzero/api/   Prueba de API
src/test/resources/features/             Archivo .feature
evidencias/                              Capturas
```

Los archivos `.gitkeep` están para que Git mantenga las carpetas vacías. Cuando agreguemos archivos, ya se pueden borrar.

## Cómo vamos a trabajar

Sunming y Jonathan pueden avanzar en paralelo desde `main`. Sunming trabaja en `sunming-web` y Jonathan en `jonathan-api`. Cuando terminen, suban sus cambios y abran un pull request hacia `main`. Yo (Jhaser) los voy a revisar y fusionar; no hagan cambios directamente en `main`.

Primero clonen el repositorio y entren a su rama:

```bash
git clone https://github.com/TyronZero/pruebas-software-t2.git
cd pruebas-software-t2

# Sunming
git switch --track origin/sunming-web

# Jonathan, en lugar del comando de Sunming
# git switch --track origin/jonathan-api
```

Después de guardar y hacer commit de sus cambios, súbanlos con:

```bash
git push origin HEAD
```

Antes de abrir el pull request, ejecuten las pruebas:

```bash
./mvnw clean verify
```

Si `main` cambió mientras trabajaban, actualicen su rama y vuelvan a probar:

```bash
git fetch origin
git merge origin/main
./mvnw clean verify
git push origin HEAD
```

Si Git muestra un conflicto, resuélvanlo y ejecuten `./mvnw clean verify` otra vez. Para subir cambios a este repositorio, tengo que agregarlos como colaboradores con permiso de escritura. Si no tienen acceso, hagan un fork y abran el pull request desde ahí.

Américo empieza cuando las dos pruebas ya estén en `main`. Para crear su rama:

```bash
git switch main
git pull origin main
git switch -c americo-evidencias
git push -u origin HEAD
```

## Ejecutar las pruebas

Se necesita Java 17 o superior, Chrome y conexión a internet. Desde la carpeta del proyecto, ejecuten:

```bash
./mvnw clean verify
```

En Windows, usen `mvnw.cmd clean verify`. La primera ejecución puede tardar porque Maven descarga las dependencias. El reporte de Serenity queda en `target/site/serenity/index.html`.

Desde PowerShell:

```powershell
.\mvnw.cmd clean verify
Invoke-Item .\target\site\serenity\index.html
```

La ejecución incluye dos escenarios de Cucumber: la consulta GET de usuarios y la validación del título de Google. `TestRunner` utiliza JUnit Platform y registra ambos escenarios en Serenity. La petición y respuesta de la API quedan registradas mediante Serenity Rest; la prueba web utiliza Chrome y genera capturas en el reporte.

Para ejecutar sin abrir una ventana de Chrome:

```powershell
.\mvnw.cmd clean verify '-Dheadless.mode=true'
```

Chrome debe estar instalado también en este modo. Selenium administra su controlador automáticamente. Antes de preparar las evidencias, comprueben que ambos escenarios se ejecutaron y aprobaron; no basta con que Maven termine sin errores.

## Entrega

En Blackboard hay que subir el documento de Word del examen con las respuestas y capturas, además de un ZIP del proyecto. Las capturas deben mostrar las pruebas aprobadas en la consola y el reporte de Serenity abierto. El [video de ejecución (MP4)](evidencias/09-video-evidencias.mp4) está disponible en la carpeta `evidencias/`.

El video se almacena mediante Git LFS. Para descargarlo después de clonar el repositorio, instalen Git LFS y ejecuten:

```bash
git lfs install
git lfs pull
```

Antes de entregar, revisen que estén la prueba web, la prueba de API, el `.feature`, los pasos de Cucumber, el TestRunner, las capturas y el video. La entrega oficial es en Blackboard; este repositorio lo usamos para trabajar en equipo.
