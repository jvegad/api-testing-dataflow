# Reporte de Pruebas Automatizadas - API DataFlow Corp
_Alumna: Josselyn Vega Devia_

## Situación inicial
Una empresa de tecnología llamada DataFlow Corp ha desarrollado una nueva API REST pública para la gestión de usuarios de su sistema interno. La API permite registrar usuarios, obtener información de ellos, actualizar datos y eliminarlos. Esta API será consumida por aplicaciones móviles y sistemas internos, por lo que es fundamental garantizar su correcto funcionamiento antes del despliegue.
El equipo de QA ha decidido implementar pruebas automatizadas usando REST Assured con Java para validar los endpoints principales. Tu rol será diseñar y ejecutar las pruebas que aseguren que el comportamiento de la API es consistente, confi able y que responde adecuadamente ante errores comunes.

## 1. Resumen del Proyecto

Este proyecto contiene una suite de pruebas automatizadas para la API REST de gestión de usuarios de DataFlow Corp. El objetivo es validar el comportamiento de los endpoints principales (GET, POST, PUT, DELETE) para asegurar su consistencia, fiabilidad y correcta gestión de errores.

La suite fue desarrollada en **Java** utilizando **Rest-Assured** para las interacciones con la API y **JUnit 5** como framework de ejecución de pruebas.

## 2. Estructura del Proyecto

El código está organizado siguiendo las mejores prácticas, separando las pruebas por funcionalidad en distintas clases:

*   `BaseTest.java`: Contiene la configuración común para todas las pruebas, como la URL base de la API, para evitar la duplicación de código.
*   `GetUserTests.java`: Valida los escenarios para la obtención de usuarios (un usuario existente y uno inexistente).
*   `CreateUserTests.java`: Valida los escenarios para la creación de usuarios (un registro exitoso y un intento de registro con datos incompletos).
*   `UpdateUserTests.java`: Valida la modificación de un usuario existente.
*   `DeleteUserTests.java`: Valida la eliminación de un usuario.

## 3. Pruebas Implementadas

Se implementaron un total de **6 casos de prueba automatizados** que cubren los siguientes escenarios:

1.  **Verificación de usuario existente (GET):** Se comprueba que al consultar un usuario válido, la API devuelve un código `200 OK` y los datos correctos del usuario.
2.  **Verificación de usuario inexistente (GET):** Se comprueba que al consultar un usuario con un ID que no existe, la API devuelve un código `404 Not Found`.
3.  **Registro exitoso de usuario (POST):** Se valida que al enviar los datos de un nuevo usuario, la API responde con `201 Created` y devuelve los datos del usuario recién creado, incluyendo un `id` generado por el servidor.
4.  **Simulación de caso negativo (POST sin body):** Se prueba el comportamiento de la API al intentar crear un usuario sin enviar un cuerpo en la petición.
5.  **Modificación de usuario (PUT):** Se valida que al actualizar los datos de un usuario existente, la API responde con `200 OK` y devuelve el objeto del usuario con la información actualizada.
6.  **Eliminación de usuario (DELETE):** Se comprueba que la petición para eliminar un usuario devuelve un código `200 OK` y un cuerpo de respuesta vacío.

### Validaciones Clave

En todas las pruebas relevantes, se incluyeron las siguientes aserciones:

*   **Código de Estado HTTP:** Verificación del código de respuesta esperado (`200`, `201`, `404`).
*   **Contenido del Cuerpo (JSON):** Validación de al menos 2 campos en las respuestas para asegurar la integridad de los datos.
*   **Headers:** Se valida que el `Content-Type` de las respuestas sea `application/json`.
*   **Tiempo de Respuesta:** Se incluyó una aserción para asegurar que la respuesta de la API se recibe en un tiempo razonable (menos de 5 segundos).

## 4. Hallazgos y Decisiones

**Hallazgo Principal: El Entorno de Pruebas `reqres.in` Requiere Autenticación.**

Durante la ejecución inicial, se descubrió que la API pública especificada en el caso de estudio (`https://reqres.in`) ha cambiado su política de acceso y ahora devuelve un error `401 Unauthorized` con el mensaje `{"error": "Missing API key"}` en todas las peticiones.

**Decisión Tomada:**

Para poder cumplir con los objetivos del caso de estudio y validar la lógica de las pruebas, se tomó la decisión de cambiar el entorno de pruebas a `https://jsonplaceholder.typicode.com`. Esta es una API pública ampliamente utilizada para simulación que no requiere autenticación y cuyo comportamiento es estable y predecible, permitiendo así una correcta validación de todos los verbos HTTP (GET, POST, PUT, DELETE) y los códigos de estado correspondientes.


Este hallazgo es crucial, ya que en un entorno de trabajo real, se reportaría al equipo de desarrollo para solicitar una clave de API para el entorno de QA o para corregir el acceso al mismo.
