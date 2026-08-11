# Semana 4 · Desarrollo Orientado a Objetos I

Sistema de gestión de catálogo de tours para la agencia de turismo **Llanquihue Tour**, basado en la lectura de datos desde un archivo de texto y el manejo de colecciones.

## Autor del proyecto

- **Nombre completo:** Pablo Smith Ortiz
- **Carrera:** Analista Programador
- **Sede:** Campus Online

## Descripción general del sistema

Este proyecto corresponde a la Experiencia 2 de la asignatura *Desarrollo Orientado a Objetos I*. Consiste en una aplicación de consola desarrollada en **Java** que lee un catálogo de tours desde un archivo de texto, instancia cada línea como un objeto y los almacena en una colección dinámica para recorrerlos y filtrarlos.

El diseño aplica los siguientes conceptos:

- **Lectura de archivos:** la clase `GestorDatos` lee `tours.txt` línea por línea usando `BufferedReader` con *try-with-resources*.
- **Parseo de datos:** cada línea se separa con `split(";")` y se convierte al tipo correspondiente para instanciar objetos `Tour`.
- **Colecciones:** los tours se almacenan en un `ArrayList<Tour>` que crece dinámicamente.
- **Recorrido y filtrado:** la clase `Main` recorre la colección completa y filtra los tours según un umbral de precio.
- **Encapsulamiento:** todos los atributos de `Tour` son `private` y se acceden mediante getters y setters.
- **Separación de responsabilidades:** el código se organiza en capas (`model`, `data`, `ui`).

## Estructura del proyecto

```
src/
├── model/   # Clase de dominio: Tour
├── data/    # Carga de datos: GestorDatos (lee el .txt y arma la lista)
└── ui/      # Clase principal: Main (recorre y filtra la colección)
resources/
└── tours.txt   # Datos de entrada (formato: nombre;comuna;precioPorPersona)
```

## Instrucciones para clonar y ejecutar

1. Clona el repositorio desde GitHub:

```
   git clone https://github.com/Psmithortiz/duoc-poo-llanquihue-tour-2.git
```

2. Abre el proyecto en **IntelliJ IDEA**.
3. Ejecuta el archivo `Main.java` ubicado en el paquete `ui`.
4. Revisa la salida por consola: el catálogo completo de tours y el listado filtrado por precio.

---

**Repositorio GitHub:** https://github.com/Psmithortiz/duoc-poo-llanquihue-tour-2 · **Fecha de entrega:** [15/06/2026]

© Duoc UC | Escuela de Informática y Telecomunicaciones