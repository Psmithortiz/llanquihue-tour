package ui;

import data.GestorServicios;
import model.ServicioTuristico;

import java.util.List;

/**
 * Punto de entrada de la aplicacion. Solicita los servicios a
 *  {@link GestorServicios} y los muestra por consola recorriendo la lista y
 * llamando a mostrarInformacion() sobre cada servicio. Aprovecha el
 * polimorfismo: se ejecuta la version de mostrarInformacion() del tipo real.
 */
public class Main {

    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        List<ServicioTuristico> servicios = gestor.crearServicios();

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}