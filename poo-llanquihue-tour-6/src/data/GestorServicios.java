package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

/**
 * Crea las instancias de prueba de los distintos servicios turísticos.
 * Centraliza la creación de objetos para que la capa de interfaz (Main) solo
 * se ocupe de mostrarlos.
 */
public class GestorServicios {

    /**
     * Crea un conjunto de servicios de prueba, dos objetos de cada
     * subclase.
     *
     * @return una lista de {@link ServicioTuristico} con los servicios creados
     */
    public List<ServicioTuristico> crearServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica(3, "Sabores de Frutillar", 4));
        servicios.add(new RutaGastronomica(2, "Ruta del Curanto Chilote", 3));

        servicios.add(new PaseoLacustre(2, "Travesia Lago Llanquihue", "Catamaran"));
        servicios.add(new PaseoLacustre(3, "Navegacion Lago Todos los Santos", "Lancha"));

        servicios.add(new ExcursionCultural(5, "Iglesias de Chiloe", "Castro"));
        servicios.add(new ExcursionCultural(7, "Fuerte Bulnes", "Punta Arenas"));

        return servicios;
    }
    /**
     * Recorre los servicios turísticos y devuelve el texto con la información de
     * cada uno. Se apoya en {@code toString()}, fuente única de formato de la
     * jerarquía de servicios, para no duplicar la lógica de presentación.
     *
     * @return el texto con la información de todos los servicios
     */
    public String listarServicios() {
        StringBuilder sb = new StringBuilder();
        for (ServicioTuristico servicio : crearServicios()) {
            sb.append(servicio).append("\n");
        }
        return sb.toString();
    }

}