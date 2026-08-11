package model;

/**
 * Guía turístico de la agencia. Persona encargada de conducir a los turistas
 * durante los servicios. Agrega los idiomas que domina.
 */
public class GuiaTuristico extends Persona {

    private String idiomas;

    /**
     * Crea un guía turístico.
     *
     * @param nombre   nombre del guía; no puede estar vacío
     * @param rut      RUT del guía; no puede estar vacío
     * @param telefono teléfono de contacto; no puede estar vacío
     * @param idiomas  idiomas que domina; no puede estar vacío
     * @throws IllegalArgumentException si algún dato no cumple las validaciones
     */
    public GuiaTuristico(String nombre, String rut, String telefono, String idiomas) {
        super(nombre, rut, telefono);
        setIdiomas(idiomas);
    }

    /** @return los idiomas que domina el guía */
    public String getIdiomas() {
        return idiomas;
    }

    /**
     * Asigna los idiomas que domina el guía.
     *
     * @param idiomas idiomas no vacíos
     * @throws IllegalArgumentException si los idiomas son nulos o están vacíos
     */
    public void setIdiomas(String idiomas) {
        if (idiomas == null || idiomas.trim().isEmpty()) {
            throw new IllegalArgumentException("Los idiomas son obligatorios");
        }
        this.idiomas = idiomas;
    }

    /**
     * @return el resumen del guía, reutilizando el texto heredado y agregando
     *         los idiomas
     */
    @Override
    public String toString() {
        return "Guia turistico: " + super.toString() + " | Idiomas: " + idiomas;
    }

    /**
     * @return el resumen del guía; delega en {@link #toString()} para mantener
     *         una única fuente de formato
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}