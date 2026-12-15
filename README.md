FixITQ
Sistema de Reporte de Incidencias en Campus

Aplicacion movil nativa para Android disenada para registrar y consultar incidencias dentro de los planteles del Instituto Tecnologico de Queretaro

Informacion del Proyecto

Nombre FixITQ
Institucion Instituto Tecnologico de Queretaro TecNM
Estudiante Esparza Flores Carolina
Carrera Ingenieria en Sistemas Computacionales
Periodo escolar to semestre
Lenguaje Java

Descripcion General

FixITQ permite a los usuarios registrar incidencias dentro del campus especificando detalles sobre el problema edificio plantel y ubicacion geografica Asimismo ofrece la posibilidad de consultar los reportes generados revisar sus detalles e inspeccionar las coordenadas mediante aplicaciones de mapas instaladas en el dispositivo

Funcionalidades

Autenticacion Registro inicio y cierre de sesion con validacion de dominio institucional queretarotecnmmx y verificacion por correo electronico
Registro de incidencias Captura de datos del problema seleccion de fotografias desde el almacenamiento del dispositivo y obtencion de coordenadas GPS con validacion aproximada dentro del radio del plantel
Consulta y seguimiento Listado personal de incidencias registradas vista detallada de cada reporte y apertura de ubicaciones en aplicaciones de mapas externas

Roles de Usuario

La aplicacion restringe el acceso mediante cuentas institucionales verificadas
Usuario Registra nuevas incidencias y consulta el historial y estado de sus propios reportes

Tecnologias Utilizadas

Tecnologia Uso
Java Lenguaje principal de desarrollo
Android Studio Entorno de desarrollo integrado IDE
XML Diseno de interfaces de usuario UI
Firebase Authentication Gestion de sesiones y verificacion de correos
Cloud Firestore Base de datos en la nube para almacenamiento de reportes
Google Play Services Location Obtencion de coordenadas GPS
RecyclerView Renderizado eficiente del listado de incidencias
AndroidX ViewModel y LiveData Gestion del ciclo de vida y reactividad en MVVM
JUnit Ejecucion de pruebas unitarias
Espresso Ejecucion de pruebas instrumentadas de interfaz

Arquitectura

El proyecto implementa el patron de diseno MVVM ModelViewViewModel

Model Define las entidades y estructuras de datos para usuarios e incidencias
Repository Centraliza las operaciones de red autenticacion y consultas a Cloud Firestore
ViewModel Actua como intermediario entre los repositorios y la interfaz exponiendo datos observables mediante LiveData
View Contiene las Activities Fragments y vistas XML encargadas de la interaccion con el usuario

Estructura del Proyecto

FixITQ
app
src
main
javacomfixitqapp
model
repository
view
viewmodel
res
AndroidManifestxml
test Pruebas unitarias JUnit
androidTest Pruebas instrumentadas Espresso
apk
appdebugapk
gradle
buildgradlekts
settingsgradlekts
READMEmd

Requisitos e Instalacion

Prerrequisitos
Android Studio instalado
JDK
Dispositivo fisico o emulador con Android API o superior
Conexion activa a Internet
Archivo de configuracion de Firebase googleservicesjson

Compilacion y Ejecucion
Clonar o descargar este repositorio
Abrir el proyecto en Android Studio
Colocar el archivo googleservicesjson dentro del directorio app
Sincronizar los archivos de Gradle
Ejecutar la aplicacion en un dispositivo o emulador

Ejecucion de Pruebas

Desde la terminal en la raiz del proyecto ejecuta los siguientes comandos

Pruebas unitarias
gradlew test
Pruebas instrumentadas
gradlew connectedDebugAndroidTest

Consideraciones Tecnicas

Almacenamiento de imagenes Las fotografias adjuntas se referencian mediante su URI local en el dispositivo donde se creo el reporte no se suben a Firebase Storage
Mapas La visualizacion geografica delega la navegacion a aplicaciones de mapas externas instaladas en el telefono
Geocerca La validacion de ubicacion dentro del plantel opera mediante un calculo de radio aproximado
Gestion de estados Los reportes muestran su estado actual pero el modulo administrativo para modificar dichos estados no forma parte del alcance de esta version

Distribucion y Estado

Instalador El archivo compilado se encuentra disponible en apkappdebugapk
Estado Proyecto desarrollado con fines academicos para el Instituto Tecnologico de Queretaro