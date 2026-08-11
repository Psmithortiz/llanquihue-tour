package model;

/**
 * Representa a un guía turístico.
 * Extiende a {@link Persona} agregando el idioma que domina
 * y sus años de experiencia.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class Guia extends Persona {
    private String idioma;
    private int anosExperiencia;

    /**
     * Crea un guía con sus datos personales y profesionales.
     *
     * @param nombre          nombre del guía
     * @param rut             RUT del guía
     * @param direccion       dirección del guía
     * @param idioma          idioma o idiomas que domina
     * @param anosExperiencia años de experiencia (entre 0 y 60)
     * @throws IllegalArgumentException si los años de experiencia están fuera de rango
     */
    public Guia(String nombre, Rut rut, Direccion direccion, String idioma, int anosExperiencia) {
        super(nombre, rut, direccion);
        this.idioma = idioma;
        setAnosExperiencia(anosExperiencia);
    }

    /**
     * Obtiene el idioma del guía.
     *
     * @return idioma o idiomas que domina
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * Establece el idioma del guía.
     *
     * @param idioma idioma o idiomas que domina
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * Obtiene los años de experiencia del guía.
     *
     * @return años de experiencia
     */
    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    /**
     * Establece los años de experiencia, validando que estén dentro del rango permitido.
     *
     * @param anosExperiencia años de experiencia (entre 0 y 60)
     * @throws IllegalArgumentException si el valor es menor que 0 o mayor que 60
     */
    public void setAnosExperiencia(int anosExperiencia) {

        if (anosExperiencia < 0 || anosExperiencia > 60) {
            throw new IllegalArgumentException("Años de experiencia inválidos: "+ getNombre());
        }
        this.anosExperiencia = anosExperiencia;
    }

    /**
     * Determina la categoría del guía según sus años de experiencia.
     *
     * @return "Guía Senior" si tiene 5 o más años de experiencia,
     *         "Guía Junior" en caso contrario
     */
    public String getCategoria() {
        if (anosExperiencia >= 5) return "Guía Senior";
        return "Guía Junior";
    }

    /**
     * Retorna una representación legible del guía.
     *
     * @return cadena con los datos de la persona más idioma, experiencia y categoría
     */
    @Override
    public String toString() {
        return super.toString() +"\n" +
                "* Idioma: " + idioma +
                " - Experiencia: " + anosExperiencia + " años" +
                " - Categoría: " + getCategoria();
    }
}