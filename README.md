# MyFirstApp

Este proyecto es una aplicación Android moderna que utiliza las últimas bibliotecas y prácticas recomendadas de desarrollo.

## Características y Tecnologías Utilizadas

*   **Jetpack Compose:** Interfaz de usuario declarativa.
*   **Room Database:** Persistencia de datos local para gestionar juegos y categorías.
*   **Kotlin Symbol Processing (KSP):** Procesamiento de anotaciones optimizado para Kotlin.
*   **Jetpack Navigation:** Gestión de la navegación entre pantallas en una sola actividad.
*   **Kotlin 2.0:** Uso de la última versión del compilador de Kotlin.

## Pasos Realizados en la Creación

1.  **Configuración Inicial:** Se creó el proyecto base utilizando la plantilla de Empty Compose Activity.
2.  **Configuración de Dependencias:**
    *   Se configuró el archivo `libs.versions.toml` para gestionar las versiones de forma centralizada.
    *   Se añadieron las dependencias de **Room** (runtime, ktx y compiler).
    *   Se configuró el plugin de **KSP** para el procesamiento de las anotaciones de Room.
    *   Se añadió **Navigation Compose** para la navegación.
3.  **Capa de Datos:**
    *   Definición de entidades: `Game` y `Category`.
    *   Creación de DAOs (Data Access Objects): `GameDao` y `CategoryDao` para interactuar con la base de datos de forma reactiva usando `Flow`.
    *   Configuración de la base de datos `GameDatabase`.
4.  **Arquitectura y UI:**
    *   Implementación de `MainActivity` como punto de entrada único.
    *   Configuración de un contenedor de navegación (`AppNavigation`).
    *   Integración de ViewModels para gestionar el estado de la UI (MVVM).
5.  **Resolución de Errores Críticos:**
    *   Se solucionó un error de compilación de KSP (`java.lang.IllegalStateException: unexpected jvm signature V`) actualizando Room a la versión **2.8.4**. Este error era causado por una incompatibilidad entre versiones antiguas de Room y el compilador de Kotlin 2.0.

## Cómo Ejecutar el Proyecto

1.  Asegúrate de tener instalado Android Studio (Ladybug o superior recomendado).
2.  Clona o abre el proyecto.
3.  Realiza un **Gradle Sync**.
4.  Ejecuta la aplicación en un emulador o dispositivo físico con API 26 o superior.
