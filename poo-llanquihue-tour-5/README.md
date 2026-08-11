# LlanquihueTourApp — Semana 7: Polimorfismo y colecciones genéricas

## Autor del proyecto

- **Nombre completo:** Pablo Smith

- **Carrera:** Analista Programador
- **Sede:** Campus Online

---

## Objetivo de la semana

Extender la jerarquía de servicios turísticos para gestionarlos de forma
dinámica desde una colección, aplicando polimorfismo y sobrescritura de métodos.
Se convierte la superclase en una clase abstracta con un método
`mostrarInformacion()` que cada subclase implementa a su manera, y se almacenan
los servicios en una `List<ServicioTuristico>` que se recorre invocando ese
método desde referencias de la superclase, sin comprobar el tipo con
`instanceof`.

---

## Descripción general del sistema

El sistema representa los servicios que ofrece la agencia Llanquihue Tour
(Región de Los Lagos). Todos los servicios comparten un nombre y una duración,
pero cada categoría agrega información propia. La superclase `ServicioTuristico`
es abstracta: no se instancia directamente, solo a través de sus subclases, ya
que un servicio turístico genérico no representa nada concreto en el dominio.

Cada clase de dominio valida sus propios datos en sus setters, y los
constructores delegan en esos setters, de modo que un objeto nunca pueda existir
en estado inválido. Los servicios se cargan en una colección
`List<ServicioTuristico>` y se recorren de forma polimórfica: al llamar a
`mostrarInformacion()` sobre cada referencia, se ejecuta la versión del tipo
real del objeto. Esto permite incorporar nuevas subclases sin modificar el
código que recorre y muestra la colección.

---

## Clases creadas

- **`ServicioTuristico`** (superclase abstracta): atributos `nombre` y
  `duracionHoras`. Define el método abstracto `mostrarInformacion()` y concentra
  la validación y el formato común mediante su `toString()`.
- **`RutaGastronomica`** (subclase): agrega `numeroDeParadas` y sobrescribe
  `mostrarInformacion()`.
- **`PaseoLacustre`** (subclase): agrega `tipoEmbarcacion` y sobrescribe
  `mostrarInformacion()`.
- **`ExcursionCultural`** (subclase): agrega `lugarHistorico` y sobrescribe
  `mostrarInformacion()`.
- **`GestorServicios`**: crea las instancias de prueba y las devuelve en una
  `List<ServicioTuristico>`.
- **`Main`**: solicita la lista al gestor y la recorre con un `for-each`,
  invocando `mostrarInformacion()` de forma polimórfica.

---

## Estructura del proyecto

```
src/
├── model/   Jerarquía de clases (ServicioTuristico abstracta y subclases)
├── data/    GestorServicios, crea la colección de servicios
└── ui/      Main, punto de entrada que recorre y muestra los servicios
```

---

## Requisitos

- **Java:** JDK 8 o superior (desarrollado y probado con JDK 25).
- **IDE recomendado:** IntelliJ IDEA.

El código no usa métodos dependientes de versiones recientes, por lo que
compila en cualquier entorno con Java 8 o posterior.

---

## Instrucciones para compilar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

   ```
   git clone https://github.com/Psmithortiz/poo-llanquihue-tour-5.git
   ```

2. Abre el proyecto en IntelliJ IDEA.
3. Ejecuta el archivo `Main.java` desde el paquete `ui`.
4. Revisa la salida en la consola: se imprimen los servicios cargados en la
   colección, cada uno con la información propia de su tipo.

---

**Repositorio GitHub:** https://github.com/Psmithortiz/poo-llanquihue-tour-5
**Fecha de entrega:** 06/07/2026