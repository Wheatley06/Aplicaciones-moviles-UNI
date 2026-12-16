# CrudCursos

Aplicación móvil Android desarrollada con **Kotlin** y **Jetpack Compose** que permite administrar cursos mediante operaciones CRUD (listar, registrar, actualizar y eliminar). Se conecta a un servicio REST API desarrollado con **Spring Boot**, que almacena los datos en una base de datos **MySQL**.

## Tecnologías

| Componente | Tecnologías |
|---|---|
| App móvil | Kotlin, Jetpack Compose, Retrofit, Gson Converter, Navigation Compose, Lifecycle ViewModel Compose, StateFlow, corrutinas |
| Servicio REST | Spring Boot 4.2.0, Spring Web, Spring Data JPA, Java 17 |
| Base de datos | MySQL (`cursos_db`, tabla `curso`) |

## Arquitectura del proyecto

La aplicación está organizada en los siguientes paquetes:

| Paquete | Contenido |
|---|---|
| `data/model` | Clase `Curso` |
| `data/remote` | `CursoApi` y `RetrofitClient` |
| `data/repository` | `CursoRepository` |
| `viewmodel` | `CursoViewModel` |
| `ui/screens` | `ListaCursosScreen` y `FormularioCursoScreen` |

## Endpoints del servicio

| Método | Ruta | Función |
|---|---|---|
| GET | `/api/cursos` | Listar cursos |
| GET | `/api/cursos/{id}` | Obtener un curso |
| POST | `/api/cursos` | Registrar |
| PUT | `/api/cursos/{id}` | Actualizar |
| DELETE | `/api/cursos/{id}` | Eliminar |

## Configuración

- **Dependencias** en `build.gradle.kts`: Retrofit, Gson Converter, Navigation Compose y Lifecycle ViewModel Compose.
- **AndroidManifest.xml**: permiso `INTERNET` y `usesCleartextTraffic="true"` para permitir HTTP durante las pruebas.
- **URL base** (`RetrofitClient.kt`):
  - Emulador: `http://10.0.2.2:8080/api/`
  - Celular físico: `http://<IP_LOCAL_DE_LA_PC>:9090/api/`

## Ejecución

1. Iniciar **MySQL** y verificar que exista la base `cursos_db`.
2. Ejecutar la API Spring Boot (puerto **8080**). La tabla `curso` se crea automáticamente.
3. Comprobar en el navegador: `http://localhost:8080/api/cursos`.
4. Abrir el proyecto `CrudCursos` en Android Studio y ejecutarlo en el emulador o en un celular.

## Funcionalidades

| Funcionalidad | Descripción |
|---|---|
| Listar | Muestra los cursos en una `LazyColumn` con nombre, docente, costo y vacantes |
| Agregar | Formulario de registro mediante HTTP POST |
| Actualizar | Carga los datos del curso seleccionado y los guarda mediante HTTP PUT |
| Eliminar | Elimina el curso mediante HTTP DELETE, previa confirmación |

Tras registrar, actualizar o eliminar, la lista se vuelve a consultar a la API y se muestra un mensaje (Snackbar) de éxito o error.
