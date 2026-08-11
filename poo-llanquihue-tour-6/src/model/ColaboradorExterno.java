package model;

/**
 * Colaborador externo de la agencia. Persona que presta un servicio puntual a
 * través de una empresa distinta a Llanquihue Tour. Agrega la empresa a la que
 * pertenece y el servicio que presta.
 */
public class ColaboradorExterno extends Persona {

    private String empresa;
    private String servicioQuePresta;

    /**
     * Crea un colaborador externo.
     *
     * @param nombre            nombre del colaborador; no puede estar vacío
     * @param rut               RUT del colaborador; no puede estar vacío
     * @param telefono          teléfono de contacto; no puede estar vacío
     * @param empresa           empresa a la que pertenece; no puede estar vacío
     * @param servicioQuePresta servicio que presta; no puede estar vacío
     * @throws IllegalArgumentException si algún dato no cumple las validaciones
     */
    public ColaboradorExterno(String nombre, String rut, String telefono,
                              String empresa, String servicioQuePresta) {
        super(nombre, rut, telefono);
        setEmpresa(empresa);
        setServicioQuePresta(servicioQuePresta);
    }

    /** @return la empresa a la que pertenece el colaborador */
    public String getEmpresa() {
        return empresa;
    }

    /**
     * Asigna la empresa del colaborador.
     *
     * @param empresa empresa no vacía
     * @throws IllegalArgumentException si la empresa es nula o está vacía
     */
    public void setEmpresa(String empresa) {
        if (empresa == null || empresa.trim().isEmpty()) {
            throw new IllegalArgumentException("La empresa es obligatoria");
        }
        this.empresa = empresa;
    }

    /** @return el servicio que presta el colaborador */
    public String getServicioQuePresta() {
        return servicioQuePresta;
    }

    /**
     * Asigna el servicio que presta el colaborador.
     *
     * @param servicioQuePresta servicio no vacío
     * @throws IllegalArgumentException si el servicio es nulo o está vacío
     */
    public void setServicioQuePresta(String servicioQuePresta) {
        if (servicioQuePresta == null || servicioQuePresta.trim().isEmpty()) {
            throw new IllegalArgumentException("El servicio que presta es obligatorio");
        }
        this.servicioQuePresta = servicioQuePresta;
    }

    /**
     * @return el resumen del colaborador, reutilizando el texto heredado y
     *         agregando la empresa y el servicio
     */
    @Override
    public String toString() {
        return "Colaborador externo: " + super.toString()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicioQuePresta;
    }

    /**
     * @return el resumen del colaborador; delega en {@link #toString()} para
     *         mantener una única fuente de formato
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}