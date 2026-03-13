# 🐾 AUTO_API_PETSTORE_SCREENPLAY

![Serenity BDD](https://img.shields.io/badge/Serenity_BDD-4.0.12-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Cucumber](https://img.shields.io/badge/Cucumber-7.15.0-blue.svg)

Proyecto de automatización para la API de **Swagger Petstore** utilizando el patrón **Screenplay**, **Serenity BDD** y **Rest-Assured**.

---

## 🏗️ Arquitectura: Screenplay Pattern

Este proyecto implementa el patrón **Screenplay**, que se centra en los **Actores**, las **Habilidades** que poseen, las **Tareas** que realizan e **Interacciones** y las **Preguntas** que hacen sobre el estado del sistema.

### 🧩 Componentes del proyecto

- **Actors**: En este proyecto, el `Tester` es el actor principal que interactúa con la API.
- **Tasks**: Representan acciones de alto nivel (ej. `CrearMascota`, `EliminarMascota`).
- **Questions**: Utilizadas para verificar respuestas de la API (ej. `EstadoRespuesta`, `NombreMascota`).
- **Models**: POJOs que representan las entidades de la API (ej. `Mascota`).
- **Step Definitions**: Conectan los pasos de Gherkin con la lógica de Screenplay.

---

## 📂 Estructura de Carpetas

```text
src/test/java/com/automatizacion/
  ├── models/      # Entidades de datos (Mascota)
  ├── tasks/       # Acciones de negocio (POST, GET, PUT, DELETE)
  ├── questions/   # Validaciones y assertions
  ├── steps/       # Definiciones de pasos de Cucumber
  └── runners/     # Ejecución de suites de prueba
src/test/resources/
  ├── features/    # Escenarios en lenguaje Gherkin
  └── serenity.conf # Configuración del framework
```

---

## 🚀 Cómo empezar

### Requisitos previos
- **Java 21**
- **Gradle** (o usar el wrapper incluido `./gradlew`)

### Ejecución de Pruebas

Para ejecutar el ciclo de vida completo de una mascota:
```bash
./gradlew test -Dcucumber.filter.tags="@crud"
```

Para ejecutar todas las pruebas:
```bash
./gradlew test
```

---

## 📊 Reportes de Prueba

Serenity genera reportes vivos y detallados después de cada ejecución.

1.  Ejecuta las pruebas.
2.  Abre el archivo generado en tu navegador:
    `target/site/serenity/index.html`

El reporte incluye:
- Pasos de Gherkin detallados.
- **REST Query Details**: Headers, Body y Response (JSON) de cada llamada HTTP.
- Gráficos de éxito/fallo.

---

## 📝 Escenarios implementados

### Gestión de Mascotas (`@crud`)
Se valida el flujo completo:
1.  **POST**: Registro de nueva mascota con ID dinámico.
2.  **GET**: Consulta de datos registrados.
3.  **PUT**: Actualización de nombre de la mascota.
4.  **DELETE**: Eliminación del sistema.
5.  **GET (404)**: Verificación de que el recurso ya no existe.

---
*Desarrollado con ❤️ para automatización de APIs de calidad.*
