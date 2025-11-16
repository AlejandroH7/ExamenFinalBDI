# Proyecto Importadora - Instrucciones de Ejecución

A continuación se detallan los pasos para configurar y ejecutar el proyecto de la API de la importadora.

## 1. Prerrequisitos

Asegúrate de tener instalado el siguiente software en tu sistema:

*   **Java 17 o superior:** Puedes verificar tu versión con `java -version`.
*   **Apache Maven:** Puedes verificar tu versión con `mvn -version`.
*   **PostgreSQL:** Una base de datos PostgreSQL en ejecución.

## 2. Configuración de la Base de Datos

1.  **Crear la Base de Datos:**
    *   Abre una terminal de `psql` o tu cliente de PostgreSQL preferido.
    *   Crea una nueva base de datos llamada `inventario_db`:
        ```sql
        CREATE DATABASE inventario_db;
        ```

2.  **Configurar la Conexión:**
    *   Abre el archivo `src/main/resources/application.properties`.
    *   Asegúrate de que las siguientes propiedades coincidan con la configuración de tu base de datos:
        ```properties
        spring.datasource.url=jdbc:postgresql://localhost:5432/inventario_db
        spring.datasource.username=tu_usuario_de_postgres
        spring.datasource.password=tu_contraseña_de_postgres
        ```
    *   Reemplaza `tu_usuario_de_postgres` y `tu_contraseña_de_postgres` con tus credenciales.

## 3. Construir el Proyecto

1.  **Navega al Directorio del Proyecto:**
    *   Abre una terminal y navega a la raíz del proyecto `ExamenFinalBDI`.

2.  **Construir con Maven:**
    *   Ejecuta el siguiente comando para compilar el proyecto y descargar las dependencias:
        ```bash
        mvn clean install
        ```
    *   Esto generará un archivo `.jar` en el directorio `target`.

## 4. Ejecutar el Proyecto

Hay dos formas de ejecutar la aplicación:

### Opción A: Usando Maven

*   En la misma terminal, en la raíz del proyecto, ejecuta:
    ```bash
    mvn spring-boot:run
    ```

### Opción B: Usando el archivo JAR

*   Navega al directorio `target` y ejecuta el archivo `.jar` generado:
    ```bash
    java -jar target/importadora-0.0.1-SNAPSHOT.jar
    ```

## 5. Verificar la Aplicación

*   Una vez que la aplicación se haya iniciado, verás en la consola un mensaje similar a:
    ```
    Tomcat started on port(s): 8080 (http) with context path ''
    Started ImportadoraApplication in X.XXX seconds
    ```
*   Esto indica que la aplicación está en funcionamiento y lista para recibir peticiones en `http://localhost:8080`.

¡Y eso es todo! Ahora puedes usar la colección de Postman que te proporcioné para probar la API.
