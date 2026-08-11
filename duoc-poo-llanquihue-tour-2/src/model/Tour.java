package model;

/**
 * Representa un tour ofrecido por la agencia Llanquihue Tour.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class Tour {

    private String nombre;
    private String comuna;
    private int precioPorPersona;

    /**
     * Crea un tour con su nombre, comuna y precio por persona.
     *
     * @param nombre           nombre del tour
     * @param comuna           comuna donde se realiza el tour
     * @param precioPorPersona precio por persona, en pesos chilenos
     */
    public Tour(String nombre, String comuna, int precioPorPersona) {
        this.nombre = nombre;
        this.comuna = comuna;
        this.precioPorPersona = precioPorPersona;
    }

    /**
     * Obtiene el nombre del tour.
     *
     * @return nombre del tour
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del tour.
     *
     * @param nombre nombre del tour
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la comuna del tour.
     *
     * @return comuna donde se realiza el tour
     */
    public String getComuna() {
        return comuna;
    }

    /**
     * Establece la comuna del tour.
     *
     * @param comuna comuna donde se realiza el tour
     */
    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    /**
     * Obtiene el precio por persona del tour.
     *
     * @return precio por persona, en pesos chilenos
     */
    public int getPrecioPorPersona() {
        return precioPorPersona;
    }

    /**
     * Establece el precio por persona del tour.
     *
     * @param precioPorPersona precio por persona, en pesos chilenos
     */
    public void setPrecioPorPersona(int precioPorPersona) {
        this.precioPorPersona = precioPorPersona;
    }

    /**
     * Retorna una representación legible del tour.
     *
     * @return cadena con nombre, comuna y precio por persona
     */
    @Override
    public String toString() {
        return "Tour{" +
                "nombre='" + nombre + '\'' +
                ", comuna='" + comuna + '\'' +
                ", precioPorPersona=$" + precioPorPersona +
                '}';
    }
}