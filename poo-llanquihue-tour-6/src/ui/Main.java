package ui;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación LlanquihueTourApp. Lanza el menú principal
 * sobre el hilo de eventos de Swing y delega en él toda la navegación.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().mostrar());
    }
}