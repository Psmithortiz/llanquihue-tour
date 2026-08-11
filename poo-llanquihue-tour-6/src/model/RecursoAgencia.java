package model;

/**
 * Representa un recurso gestionable de la agencia Llanquihue Tour. Es la
 * superclase abstracta de la jerarquía de entidades (personas y vehículos) y
 * define el atributo común a todas ellas (nombre).
 *
 * <p>Implementa {@link Registrable}, de modo que todo recurso queda obligado a
 * ofrecer un resumen. Al ser abstracta, no implementa {@code mostrarResumen()}:
 * lo hereda como método abstracto y traslada la obligación a las subclases
 * concretas.
 */
public abstract class RecursoAgencia implements Registrable {

    private String nombre;

    /**
     * Crea un recurso de la agencia. La validación se delega en el setter, de
     * modo que un objeto nunca pueda existir en estado inválido.
     *
     * @param nombre nombre del recurso; no puede estar vacío
     * @throws IllegalArgumentException si el nombre no cumple la validación
     */
    public RecursoAgencia(String nombre) {
        setNombre(nombre);
    }

    /** @return el nombre del recurso */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del recurso.
     *
     * @param nombre nombre no vacío
     * @throws IllegalArgumentException si el nombre es nulo o está vacío
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    /**
     * @return el nombre del recurso, texto común que las subclases reutilizan
     *         con {@code super.toString()}
     */
    @Override
    public String toString() {
        return nombre;
    }
}