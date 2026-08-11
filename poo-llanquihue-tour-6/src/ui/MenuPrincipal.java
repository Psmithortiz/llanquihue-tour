package ui;

import data.GestorEntidades;
import data.GestorServicios;

import javax.swing.JOptionPane;

/**
 * Menú principal de la aplicación. Permite al usuario elegir qué gestionar:
 * los servicios turísticos (jerarquía de la Semana 7) o los recursos de la
 * agencia como guías, colaboradores y vehículos (jerarquía de la Semana 8).
 * Concentra la lógica de navegación de la interfaz, dejando a {@code Main} solo
 * el arranque de la aplicación.
 */
public class MenuPrincipal {

    private final GestorServicios gestorServicios;
    private final GestorEntidades gestorEntidades;

    /**
     * Crea el menú principal e inicializa los gestores de ambas jerarquías.
     */
    public MenuPrincipal() {
        gestorServicios = new GestorServicios();
        gestorEntidades = new GestorEntidades();
    }

    /**
     * Muestra el menú principal en bucle, atendiendo la opción elegida por el
     * usuario hasta que decida salir o entre a la ventana de recursos.
     */
    public void mostrar() {
        String[] opciones = {"Servicios turisticos", "Recursos de la agencia", "Salir"};

        boolean continuar = true;
        while (continuar) {
            int eleccion = JOptionPane.showOptionDialog(
                    null,
                    "Que desea gestionar?",
                    "Llanquihue Tour - Menu principal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            switch (eleccion) {
                case 0:
                    JOptionPane.showMessageDialog(null, gestorServicios.listarServicios());
                    break;
                case 1:
                    new VentanaRegistro(gestorEntidades).setVisible(true);
                    continuar = false;
                    break;
                default:
                    continuar = false;
                    break;
            }
        }
    }
}