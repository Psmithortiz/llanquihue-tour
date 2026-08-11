package model;

/**
 * Representa una persona con nombre, RUT y dirección.
 * Actúa como clase base para tipos más específicos de persona.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class Persona {
    private String nombre;
    private Rut rut;
    private Direccion direccion;

    /**
     * Crea una persona con sus datos básicos.
     *
     * @param nombre    nombre de la persona
     * @param rut       RUT de la persona
     * @param direccion dirección de la persona
     */
    public Persona(String nombre, Rut rut, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nombre nombre de la persona
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el RUT de la persona.
     *
     * @return RUT de la persona
     */
    public Rut getRut() {
        return rut;
    }

    /**
     * Establece el RUT de la persona.
     *
     * @param rut RUT de la persona
     */
    public void setRut(Rut rut) {
        this.rut = rut;
    }

    /**
     * Obtiene la dirección de la persona.
     *
     * @return dirección de la persona
     */
    public Direccion getDireccion() {
        return direccion;
    }

    /**
     * Establece la dirección de la persona.
     *
     * @param direccion dirección de la persona
     */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Retorna una representación legible de la persona.
     *
     * @return cadena con nombre, RUT y dirección
     */
    @Override
    public String toString() {
        return
                "* Nombre: " + nombre +
                        " - RUT: " + rut + "\n" +
                        "* Dirección: " + direccion;
    }
}