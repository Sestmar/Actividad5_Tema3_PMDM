# Actividad 5 - Tema 3 - PMDM

Aplicación Android nativa desarrollada en Kotlin que cumple con los requisitos de la Actividad 5 de la asignatura Programación Multimedia y de Dispositivos Móviles.

## Funcionalidades Implementadas

*   **Autenticación de Usuarios:** Integración completa con **Firebase Authentication** para el registro y login de usuarios.
*   **Navegación Segura:** El acceso a las funcionalidades principales de la aplicación requiere que el usuario haya iniciado sesión correctamente.
*   **CRUD Completo contra API REST:** La aplicación consume una API REST desplegada en Render para realizar operaciones CRUD (Crear, Leer, Actualizar y Borrar) sobre una entidad de "Cursos".
*   **Interfaz de Usuario Moderna:** La interfaz está construida 100% con **Jetpack Compose**, siguiendo patrones de diseño MVVM.
*   **Gestión de Estados:** Se utiliza `StateFlow` en los `ViewModels` para comunicar los diferentes estados de la UI (Cargando, Éxito, Error) a los Composables.
*   **Inyección de Dependencias:** El proyecto está estructurado con **Hilt** para gestionar la inyección de dependencias de forma limpia y escalable.
*   **Comunicación de Red:** Se utiliza **Retrofit** para gestionar las llamadas a la API REST de forma eficiente.

## Flujo de la Aplicación

1.  El usuario es recibido por una pantalla de **Login**.
2.  Si las credenciales (email/contraseña) son correctas, se valida contra Firebase y se le da acceso.
3.  El usuario navega a la pantalla principal, donde se muestra un **listado de cursos** obtenidos de la API REST.
4.  Desde esta pantalla, el usuario puede:
    *   **Crear** un nuevo curso a través de un diálogo.
    *   **Editar** un curso existente.
    *   **Eliminar** un curso de la lista.
5.  Se incluye un botón para **Cerrar Sesión**, que devuelve al usuario a la pantalla de Login.

*(Aquí puedes añadir las capturas o el vídeo que te pide el enunciado)*
