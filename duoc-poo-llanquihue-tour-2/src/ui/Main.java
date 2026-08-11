package ui;

import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

/**
 * Punto de entrada de la aplicación.
 * Carga los tours desde el archivo, muestra el catálogo completo
 * y luego el listado filtrado por precio, todo por consola.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class Main {
    /**
     * Precio máximo, en pesos, para considerar económico a un tour.
     */
    private static final int UMBRAL_PRECIO_ECONOMICO = 20000;
    /**
     * Línea separadora para dar formato a la salida por consola.
     */
    private static final String SEPARADOR_LINEA = "=".repeat(50);

    /**
     * Ejecuta la carga de tours y muestra el catálogo completo
     * junto con los tours filtrados por precio.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();
        ArrayList<Tour> todosLosTours = gestor.leerTours();

        if (todosLosTours.isEmpty()) {
            System.out.println("No se encontraron tours para mostrar o hubo un error en la carga.");
            return;
        }

        System.out.println(SEPARADOR_LINEA);
        System.out.println("               CATALOGO COMPLETO                  ");
        System.out.println(SEPARADOR_LINEA);
        for (Tour tour : todosLosTours) {
            System.out.printf("- %s (%s) -> Precio: $%s por persona.%n", tour.getNombre(), tour.getComuna(), String.format("%,d", tour.getPrecioPorPersona()));
        }
        System.out.println();

        System.out.println(SEPARADOR_LINEA);
        System.out.println("      TOURS ECONOMICOS (Bajo $" + String.format("%,d", UMBRAL_PRECIO_ECONOMICO) + ")       ");
        System.out.println(SEPARADOR_LINEA);

        int contadorFiltrados = 0;
        for (Tour tour : todosLosTours) {
            if (tour.getPrecioPorPersona() < UMBRAL_PRECIO_ECONOMICO) {
                System.out.printf("- %s (%s) -> Precio: $%s por persona.%n",
                        tour.getNombre(),
                        tour.getComuna(),
                        String.format("%,d", tour.getPrecioPorPersona()));
                contadorFiltrados++;
            }
        }

        if (contadorFiltrados == 0) {
            System.out.println("No hay tours disponibles bajo el presupuesto de $" + UMBRAL_PRECIO_ECONOMICO);
        }
        System.out.println(SEPARADOR_LINEA);
    }
}