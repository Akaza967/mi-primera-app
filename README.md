# MyFirstApp - Gestor de Juegos y Categorías

Una aplicación Android moderna construida con **Jetpack Compose** y **Room**, diseñada para gestionar una biblioteca personal de juegos organizada por categorías.

---

## 🛠 Requisitos Previos

*   **Android Studio:** Jellyfish o superior (recomendado Ladybug).
*   **JDK:** Versión 17 o superior.
*   **Android SDK:** API Level 26 (Android 8.0 Oreo) como mínimo.
*   **Kotlin:** Versión 2.0.21.

---

## 🚀 Cómo Ejecutar el Proyecto

1.  **Clonar el repositorio:** (Si aplica) o descargar el código fuente.
2.  **Importar en Android Studio:** Selecciona la carpeta raíz del proyecto.
3.  **Sincronizar Gradle:** Haz clic en "Sync Project with Gradle Files" para descargar todas las dependencias.
4.  **Compilar y Ejecutar:**
    *   Presiona `Shift + F10` o el icono de **Run** en Android Studio.
    *   Selecciona un emulador o dispositivo físico (API 26+).
5.  **Comandos de terminal:**
    *   Compilar: `./gradlew assembleDebug`
    *   Instalar: `./gradlew installDebug`

---

## 📂 Estructura del Proyecto

```text
app/src/main/java/com/example/myfirstapp/
├── data/               # Capa de persistencia
│   ├── dao/            # Interfaces de acceso a datos (Room)
│   ├── database/       # Configuración de la base de datos SQLite
│   └── model/          # Entidades (Tablas de la DB)
├── ui/                 # Capa de presentación (Compose)
│   ├── navigation/     # Configuración de rutas y NavHost
│   ├── screens/        # Pantallas de la UI
│   ├── theme/          # Estilos, colores y tipografía
│   └── viewmodel/      # Lógica de negocio y gestión de estado
└── MainActivity.kt      # Actividad principal única
```

---

## 🏛 Arquitectura MVVM

El proyecto sigue el patrón **Model-View-ViewModel (MVVM)** para asegurar una separación de responsabilidades clara y facilitar las pruebas:

1.  **Model (Capa de Datos):** Gestionada por Room. Contiene las entidades y DAOs.
2.  **View (UI):** Funciones Composables que observan el estado del ViewModel y reaccionan a los cambios.
3.  **ViewModel:** Actúa como puente. Solicita datos a la base de datos y expone un `State` que la UI consume.

---

## 💡 Conceptos Clave

*   **Jetpack Compose:** Framework moderno para crear interfaces de usuario de forma declarativa directamente en Kotlin.
*   **Room Database:** Abstracción sobre SQLite que permite manejar datos locales de forma segura y eficiente.
*   **KSP (Kotlin Symbol Processing):** Procesador de símbolos que optimiza la generación de código para bibliotecas como Room, mejorando los tiempos de compilación.
*   **Flow (Coroutines):** Flujo de datos asíncrono que permite actualizaciones en tiempo real de la UI cuando la base de datos cambia.

---

## ✨ Funcionalidades de la App

*   **Gestión de Juegos:** Añadir, editar, eliminar y listar videojuegos.
*   **Categorización:** Crear y asignar categorías personalizadas a cada juego.
*   **Navegación Fluida:** Transiciones entre pantallas utilizando Jetpack Navigation.
*   **Persistencia Local:** Los datos se guardan en el dispositivo y persisten entre sesiones.

---

## 📦 Dependencias Principales

*   **UI:** `androidx.compose.ui`, `androidx.compose.material3`
*   **Base de Datos:** `androidx.room:room-runtime`, `androidx.room:room-ktx`
*   **Procesador:** `com.google.devtools.ksp`
*   **Ciclo de Vida:** `androidx.lifecycle:lifecycle-viewmodel-compose`
*   **Navegación:** `androidx.navigation:navigation-compose`

---

## 🔄 Flujo de Datos

1.  La **UI** detecta una interacción del usuario (ej. clic en "Guardar").
2.  El **ViewModel** recibe el evento y llama a la función correspondiente del DAO mediante una Corrutina.
3.  **Room** inserta o actualiza el dato en la base de datos SQLite.
4.  El **DAO** emite un nuevo valor a través de un `Flow<List<T>>`.
5.  El **ViewModel** convierte ese `Flow` en un `State` observable.
6.  La **UI** se recompone automáticamente mostrando los datos actualizados.
