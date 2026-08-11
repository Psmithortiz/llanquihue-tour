# LlanquihueTourApp — Semana 8: Interfaces, polimorfismo y estructuras dinámicas

## Autor del proyecto

- **Nombre completo:** Pablo Smith
- **Carrera:** Analista Programador
- **Sede:** Campus Online

---

## Ejecución del programa

**Clase principal:** `ui/Main.java`

Ejecuta esa clase para iniciar la aplicación. Al arrancar se muestra un menú
principal que permite elegir qué gestionar: los servicios turísticos o los
recursos de la agencia.

---

## Objetivo de la semana

Ampliar el sistema de la agencia Llanquihue Tour para gestionar nuevas entidades
(guías turísticos, colaboradores externos y vehículos), integrando una interfaz
de comportamiento común, herencia entre clases, diferenciación de tipos en
tiempo de ejecución mediante `instanceof` y una interfaz gráfica que permite
ingresar y visualizar entidades.

Esta entrega evoluciona el proyecto de semanas anteriores: la jerarquía de
servicios turísticos (Semana 7) se conserva íntegra y convive con la nueva
jerarquía de recursos (Semana 8) dentro del mismo proyecto, sin fusionarse.

---

## Descripción general del sistema

El sistema representa dos áreas de la agencia Llanquihue Tour (Región de Los
Lagos) que conviven en un mismo proyecto:

- **Servicios turísticos** (Semana 7): rutas gastronómicas, paseos lacustres y
  excursiones culturales, organizados en una colección polimórfica.
- **Recursos de la agencia** (Semana 8): guías turísticos, colaboradores
  externos y vehículos, unificados a través de la interfaz `Registrable` y
  almacenados en una colección genérica `ArrayList<Registrable>`.

Ambas jerarquías son independientes: no se acoplan entre sí y se acceden por
separado desde el menú principal.

Cada clase de dominio valida sus propios datos en sus setters, y los
constructores delegan en esos setters, de modo que un objeto nunca pueda existir
en estado inválido. El formato de presentación de cada entidad se concentra en
su `toString()`, fuente única de la que dependen tanto `mostrarResumen()` (en
los recursos) como `mostrarInformacion()` (en los servicios), evitando duplicar
la lógica de display.

Los recursos se recorren de forma polimórfica y se diferencian por tipo con
`instanceof` en dos operaciones: el cálculo de la capacidad total de la flota
(que solo considera los vehículos) y la generación de un directorio de contacto
(que solo considera a las personas).

---

## Interfaz y clases utilizadas

### Interfaz

- **`Registrable`**: contrato común de las entidades gestionables. Declara el
  método `String mostrarResumen()`, que toda clase de recurso debe implementar.

### Jerarquía de recursos (Semana 8)

- **`RecursoAgencia`** (superclase abstracta): implementa `Registrable` y define
  el atributo común `nombre`. Hereda el método abstracto `mostrarResumen()` y
  traslada su implementación a las subclases concretas.
- **`Persona`** (clase abstracta intermedia): extiende `RecursoAgencia` y agrupa
  los atributos comunes a las personas (`rut`, `telefono`).
- **`GuiaTuristico`** (subclase concreta): extiende `Persona` y agrega
  `idiomas`.
- **`ColaboradorExterno`** (subclase concreta): extiende `Persona` y agrega
  `empresa` y `servicioQuePresta`.
- **`Vehiculo`** (subclase concreta): extiende `RecursoAgencia` directamente y
  agrega `patente`, `tipo` y `capacidad`.

### Jerarquía de servicios (Semana 7)

- **`ServicioTuristico`** (superclase abstracta): atributos `nombre` y
  `duracionHoras`, con el método `mostrarInformacion()`.
- **`RutaGastronomica`**, **`PaseoLacustre`**, **`ExcursionCultural`**
  (subclases): cada una agrega sus atributos propios y sobrescribe el display.

### Capa de datos

- **`GestorEntidades`**: administra la colección `ArrayList<Registrable>` de
  recursos, con métodos para listar resúmenes, calcular la capacidad de la flota
  y generar el directorio de contacto (estos dos últimos mediante `instanceof`).
- **`GestorServicios`**: administra la colección de servicios turísticos.

### Capa de interfaz

- **`Main`**: punto de entrada; lanza el menú principal sobre el hilo de eventos
  de Swing.
- **`MenuPrincipal`**: menú que permite elegir entre gestionar servicios o
  recursos.
- **`VentanaRegistro`**: interfaz gráfica (`JFrame`) que permite ingresar guías,
  colaboradores y vehículos mediante formularios, y visualizar los datos de la
  colección.

---

## Estructura del proyecto

```
src/
├── model/   Interfaz Registrable, jerarquía de recursos y jerarquía de servicios
├── data/    GestorEntidades (recursos) y GestorServicios (servicios)
└── ui/      Main, MenuPrincipal y VentanaRegistro (interfaz gráfica)
```

--- 

## Requisitos

- **Java:** JDK 8 o superior.
- **IDE recomendado:** IntelliJ IDEA.

El código no usa métodos dependientes de versiones recientes, por lo que compila
en cualquier entorno con Java 8 o posterior.

---

## Instrucciones para compilar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

   ```
   git clone https://github.com/Psmithortiz/poo-llanquihue-tour-6.git
   ```

2. Abre el proyecto en IntelliJ IDEA.
3. Ejecuta la clase `Main.java` desde el paquete `ui`.
4. En el menú principal, elige una opción:
    - **Servicios turísticos:** muestra el listado de servicios cargados.
    - **Recursos de la agencia:** abre la ventana de registro, donde puedes
      ingresar nuevas entidades y consultar los resúmenes, la capacidad de la
      flota y el directorio de contacto.

---

**Repositorio GitHub:** https://github.com/Psmithortiz/poo-llanquihue-tour-6.git
**Fecha de entrega:**  13/07/2026