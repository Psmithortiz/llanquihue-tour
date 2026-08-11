package app;

import model.*;
import util.RutInvalidoException;

/**
 * Punto de entrada de la aplicación.
 * Crea guías de ejemplo y prueba las validaciones de RUT y de años
 * de experiencia, mostrando los resultados por consola.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class Main {

    /**
     * Ejecuta el registro de guías de ejemplo y las pruebas de validación.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        System.out.println("=== Registro Llanquihue Tour ===");

        // TEST NORMAL 1
        generarGuia("Constanza Pérez", "12.345.678-k", "Av. Vicente Pérez Rosales", 450, "Llanquihue", "Los Lagos", "Inglés y Alemán", 6);

        // TEST NORMAL 2
        generarGuia("Matías González", "9.876.543-2", "Av. Diego Portales", 1200, "Puerto Montt", "Los Lagos", "Inglés", 3);

        // TEST NORMAL 3
        generarGuia("Javiera Soto", "15.234.876-9", "Camino a Ensenada", 3500, "Puerto Varas", "Los Lagos", "Inglés y Portugués", 10);

        // TEST RUT MALO
        generarGuia("Constanza Pérez", "12.345.678-kXA", "Av. Vicente Pérez Rosales", 450, "Llanquihue", "Los Lagos", "Inglés y Alemán", 6);

        // TEST AÑOS EXPERIENCIA NEGATIVOS
        generarGuia("Constanza Pérez", "12.345.678-k", "Av. Vicente Pérez Rosales", 450, "Llanquihue", "Los Lagos", "Inglés y Alemán", -6);
    }

    /**
     * Crea un guía con los datos entregados y muestra su información por consola.
     * Si el RUT tiene un formato inválido o los años de experiencia están fuera
     * de rango, captura la excepción y muestra el mensaje de error.
     *
     * @param nombre          nombre del guía
     * @param numero          RUT del guía en formato de texto (por ejemplo, "12.345.678-K")
     * @param calle           nombre de la calle
     * @param numeroCalle     número de la calle
     * @param comuna          nombre de la comuna
     * @param region          nombre de la región
     * @param idioma          idioma o idiomas que domina
     * @param anosExperiencia años de experiencia (entre 0 y 60)
     */
    public static void generarGuia(String nombre, String numero, String calle, int numeroCalle, String comuna, String region, String idioma, int anosExperiencia) {
        System.out.println("=".repeat(50));
        try {
            Guia guia = new Guia(nombre, new Rut(numero), new Direccion(calle, numeroCalle, comuna, region), idioma, anosExperiencia);


            System.out.println(guia);
        } catch (RutInvalidoException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}