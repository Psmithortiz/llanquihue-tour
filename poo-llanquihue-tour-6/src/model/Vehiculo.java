package model;

/**
 * Vehículo de la agencia utilizado para trasladar turistas. A diferencia de
 * las demás entidades, no es una persona: hereda directamente de
 * {@link RecursoAgencia}. Agrega patente, tipo y capacidad de pasajeros.
 */
public class Vehiculo extends RecursoAgencia {

    private String patente;
    private String tipo;
    private int capacidad;

    /**
     * Crea un vehículo.
     *
     * @param nombre     nombre identificador del vehículo; no puede estar vacío
     * @param patente    patente del vehículo; no puede estar vacía
     * @param tipo       tipo de vehículo (van, bus, etc.); no puede estar vacío
     * @param capacidad  capacidad de pasajeros; debe ser mayor a 0
     * @throws IllegalArgumentException si algún dato no cumple las validaciones
     */
    public Vehiculo(String nombre, String patente, String tipo, int capacidad) {
        super(nombre);
        setPatente(patente);
        setTipo(tipo);
        setCapacidad(capacidad);
    }

    /** @return la patente del vehículo */
    public String getPatente() {
        return patente;
    }

    /**
     * Asigna la patente del vehículo.
     *
     * @param patente patente no vacía
     * @throws IllegalArgumentException si la patente es nula o está vacía
     */
    public void setPatente(String patente) {
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }
        this.patente = patente;
    }

    /** @return el tipo de vehículo */
    public String getTipo() {
        return tipo;
    }

    /**
     * Asigna el tipo de vehículo.
     *
     * @param tipo tipo no vacío
     * @throws IllegalArgumentException si el tipo es nulo o está vacío
     */
    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo es obligatorio");
        }
        this.tipo = tipo;
    }

    /** @return la capacidad de pasajeros del vehículo */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Asigna la capacidad de pasajeros.
     *
     * @param capacidad capacidad; debe ser mayor a 0
     * @throws IllegalArgumentException si la capacidad es menor o igual a 0
     */
    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.capacidad = capacidad;
    }

    /**
     * @return el resumen del vehículo, reutilizando el nombre heredado y
     *         agregando patente, tipo y capacidad
     */
    @Override
    public String toString() {
        return "Vehiculo: " + super.toString()
                + " | Patente: " + patente
                + " | Tipo: " + tipo
                + " | Capacidad: " + capacidad + " pasajeros";
    }

    /**
     * @return el resumen del vehículo; delega en {@link #toString()} para
     *         mantener una única fuente de formato
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}