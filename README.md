FixITQ
Sistema de Reporte de Incidencias en Campus
1. Información del proyecto
* Nombre: FixITQ
* Descripción: Aplicación móvil para registrar y consultar incidencias dentro de los planteles.
* Institución: Instituto Tecnológico de Querétaro.
* Estudiante: Esparza Flores Carolina
* Carrera: Ingeniería en Sistemas Computacionales
* Periodo escolar: 4to semestre
* Lenguaje de programación: Java.
2. Descripción general
   FixITQ permite a los usuarios registrar incidencias dentro del campus, proporcionando información sobre el problema, edificio, plantel y ubicación geográfica.
   Asimismo, permite consultar los reportes registrados, revisar sus detalles y abrir sus ubicaciones mediante una aplicación de mapas instalada en el dispositivo.
3. Funcionalidades
* Registro e inicio de sesión.
* Validación de correo institucional (@queretaro.tecnm.mx).
* Verificación de correo electrónico.
* Registro de incidencias.
* Selección de fotografías desde el dispositivo.
* Obtención de ubicación GPS.
* Validación aproximada de ubicación dentro del plantel.
* Consulta de mis incidencias.
* Visualización de detalles de cada reporte.
* Consulta de ubicaciones mediante aplicaciones de mapas.
* Cierre de sesión.
4. Roles de usuario
   La aplicación utiliza cuentas institucionales para acceder a sus funcionalidades.
* Usuario: Registra incidencias y consulta sus propios reportes.
5. Tecnologías utilizadas
   | Tecnología | Uso |
   |---|---|
   | Java | Desarrollo de la aplicación |
   | Android Studio | Entorno de desarrollo |
   | XML | Diseño de interfaces |
   | Firebase Authentication | Autenticación |
   | Cloud Firestore | Almacenamiento de información |
   | Google Play Services Location | Ubicación GPS |
   | RecyclerView | Listado de incidencias |
   | AndroidX ViewModel y LiveData | Arquitectura MVVM |
   | JUnit 4 | Pruebas unitarias |
   | Espresso | Pruebas instrumentadas |
6. Arquitectura
   El proyecto utiliza el patrón de diseño MVVM:
* Model: Representa los datos de usuarios e incidencias.
* Repository: Gestiona las operaciones de autenticación y Firestore.
* ViewModel: Comunica los repositorios con las interfaces.
* View: Contiene las actividades y los diseños XML.
7. Estructura del proyecto
   FixITQ/
   ├── app/
   │   └── src/
   │       ├── main/
   │       │   ├── java/com/fixitq/app/
   │       │   │   ├── model/
   │       │   │   ├── repository/
   │       │   │   ├── view/
   │       │   │   └── viewmodel/
   │       │   ├── res/
   │       │   └── AndroidManifest.xml
   │       ├── test/
   │       └── androidTest/
   ├── apk/
   │   └── app-debug.apk
   ├── gradle/
   ├── build.gradle.kts
   ├── settings.gradle.kts
   └── README.md
8. Requisitos de instalación
* Android Studio.
* JDK 17.
* Dispositivo o emulador con Android 8.0 o superior.
* Conexión a Internet.
* Configuración de Firebase del proyecto.
9. Compilación y ejecución
* Clonar o descargar el repositorio.
* Abrir el proyecto en Android Studio.
* Configurar el archivo google-services.json dentro de la carpeta app/.
* Sincronizar Gradle.
* Ejecutar la aplicación en un dispositivo o emulador.
10. Ejecución de pruebas
* Pruebas unitarias: ./gradlew test
* Pruebas instrumentadas: ./gradlew connectedDebugAndroidTest
11. Consideraciones
* Las fotografías seleccionadas se conservan mediante URI en el dispositivo donde se registró la incidencia; no se cargan a Firebase Storage.
* Las ubicaciones se abren mediante aplicaciones de mapas externas.
* La validación geográfica utiliza un radio aproximado.
* Los reportes muestran su estado actual, pero la gestión administrativa de cambios de estado no está implementada en esta versión.
12. Distribución
    El archivo APK de instalación se encuentra ubicado en la ruta: apk/app-debug.apk
13. Estado del proyecto
    Proyecto desarrollado como parte de una actividad académica del Instituto Tecnológico de Querétaro.