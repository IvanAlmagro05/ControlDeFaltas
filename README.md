# Control de Faltas

**Control de Faltas** es una aplicación de Android sencilla y eficiente diseñada para que los docentes puedan llevar un registro rápido de las ausencias de sus alumnos en clase.

## 🚀 Características

*   **Registro de Alumnos:** Permite añadir nombres de alumnos de forma dinámica.
*   **Contador de Faltas:** Al pulsar sobre el nombre de un alumno en la lista, se incrementa automáticamente su número de faltas.
*   **Interfaz Intuitiva:** Diseño limpio con una lista clara que muestra el nombre y el total de faltas acumuladas.
*   **Limpieza de Datos:** Opción para vaciar la lista por completo y reiniciar el control.

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** [Kotlin](https://kotlinlang.org/)
*   **Entorno de Desarrollo:** Android Studio
*   **UI:** XML Layouts con `ListView` y `ArrayAdapter` personalizado.
*   **Arquitectura:** Basada en actividades (MainActivity) con un modelo de datos simple (`Alumno`).

## 📱 Cómo funciona

1.  **Agregar:** Escribe el nombre del alumno en el campo de texto y pulsa el botón **"AGREGAR ALUMNO"**.
2.  **Marcar Falta:** Simplemente toca el nombre del alumno en la lista cada vez que falte a clase. Verás cómo el contador de faltas aumenta instantáneamente.
3.  **Reiniciar:** Si deseas borrar todos los alumnos y empezar de cero, utiliza el botón **"Limpiar TODO"**.

## 📂 Estructura del Proyecto

*   `MainActivity.kt`: Lógica principal de la aplicación, manejo de eventos y lista de alumnos.
*   `Alumno.kt`: Clase de datos que representa a un estudiante.
*   `AlumnoAdapter.kt`: Adaptador personalizado para mostrar la información en el `ListView`.
*   `activity_main.xml`: Diseño de la interfaz de usuario.

---
Desarrollado como una herramienta práctica para la gestión educativa.