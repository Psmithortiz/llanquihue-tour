package model;

/**
 * Representa a una persona vinculada a la agencia (guía o colaborador). Es una
 * clase abstracta intermedia que agrupa los atributos comunes a toda persona
 * (RUT y teléfono), de modo que sus subclases no los repitan.
 *
 * <p>Hereda de {@link RecursoAgencia} el método abstracto
 * {@code mostrarResumen()}. Al ser también abstracta, no está obligada a
 * implementarlo: lo traslada a sus subclases concretas.
 */
public abstract class Persona extends RecursoAgencia {

    private String rut;
    private String telefono;

    /**
     * Crea una persona. Delega el nombre en la superclase y valida sus propios
     * atributos mediante los setters.
     *
     * @param nombre   nombre de la persona; no puede estar vacío
     * @param rut      RUT de la persona; no puede estar vacío
     * @param telefono teléfono de contacto; no puede estar vacío
     * @throws IllegalArgumentException si algún dato no cumple las validaciones
     */
    public Persona(String nombre, String rut, String telefono) {
        super(nombre);
        setRut(rut);
        setTelefono(telefono);
    }

    /** @return el RUT de la persona */
    public String getRut() {
        return rut;
    }

    /**
     * Asigna el RUT de la persona.
     *
     * @param rut RUT no vacío
     * @throws IllegalArgumentException si el RUT es nulo o está vacío
     */
    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio");
        }
        this.rut = rut;
    }

    /** @return el teléfono de la persona */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Asigna el teléfono de la persona.
     *
     * @param telefono teléfono no vacío
     * @throws IllegalArgumentException si el teléfono es nulo o está vacío
     */
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El telefono es obligatorio");
        }
        this.telefono = telefono;
    }
    /**
     * @return el texto común a toda persona: el nombre heredado más el RUT y el
     *         teléfono. Las subclases lo reutilizan con {@code super.toString()}.
     */
    @Override
    public String toString() {
        return super.toString() + " | RUT: " + rut + " | Telefono: " + telefono;
    }

}