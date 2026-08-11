
Semana 3 · Desarrollo Orientado a Objetos I 

Sistema base de modelado de personas para la agencia de turismo **Llanquihue Tour**.

---

##  Autor del proyecto

- **Nombre completo:** Pablo Smith Ortiz 

- **Carrera:** Analista Programador
- **Sede:** Campus Online

---

## Descripción general del sistema

Este proyecto corresponde a la Experiencia 1 de la asignatura *Desarrollo Orientado a Objetos I*. Consiste en un sistema orientado a objetos desarrollado en **Java**, que modela a las personas vinculadas a la agencia de turismo Llanquihue Tour (Región de Los Lagos), estableciendo una base estructurada y reutilizable sobre la cual se construirá el sistema completo en fases futuras.

El diseño aplica los principios fundamentales de la programación orientada a objetos:

- **Encapsulamiento:** todos los atributos son `private` y se acceden mediante getters y setters.
- **Composición:** la clase `Persona` contiene objetos `Rut` y `Direccion` como atributos.
- **Herencia:** la clase `Guia` extiende a `Persona`, reutilizando su estructura.
- **Validación con excepciones:** el RUT se valida en el constructor de `Rut` mediante una excepción personalizada (`RutInvalidoException`), garantizando que no pueda existir un objeto `Rut` con formato inválido.

---

## Estructura del proyecto

```
📁 src/
├── app/     # Clase principal (Main) que ejecuta y prueba el sistema
├── model/   # Clases de dominio: Persona, Guia, Rut, Direccion
└── util/    # Excepción personalizada: RutInvalidoException
```



##  Instrucciones para clonar y ejecutar

1. Clona el repositorio desde GitHub:

   ```bash
   git clone https://github.com/Psmithortiz/poo-llanquihue-tour.git
   ```

2. Abre el proyecto en **IntelliJ IDEA**.

3. Ejecuta el archivo `Main.java` ubicado en el paquete `app`.

4. Revisa la salida por consola con los datos de los objetos creados.

---

**Repositorio GitHub:** https://github.com/Psmithortiz/poo-llanquihue-tour.git
**Fecha de entrega:** [08/06/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones