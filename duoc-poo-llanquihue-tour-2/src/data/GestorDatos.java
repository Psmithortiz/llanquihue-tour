package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Gestiona la carga de tours desde un archivo de texto.
 * Lee el archivo de datos, transforma cada línea en un objeto
 * {@link Tour} y los reúne en una colección.
 *
 * @author Pablo Smith
 * @version 1.0
 */
public class GestorDatos {


    public ArrayList<Tour> leerTours() {

        ArrayList<Tour> listaTours = new ArrayList<>();
        /**
         * Lee el archivo de tours línea por línea, separa los campos
         * y construye los objetos {@link Tour} en una lista.
         * Si el archivo no se puede leer o un precio tiene formato
         * inválido, captura la excepción y muestra el mensaje de error
         * por consola.
         *
         * @return lista con los tours cargados desde el archivo;
         *         vacía si ocurre un error durante la lectura
         */
        try (BufferedReader br = new BufferedReader(new FileReader("resources/tours.txt"))) {
            String linea;


            while ((linea = br.readLine()) != null) {


                String[] partes = linea.split(";");


                String nombre = partes[0];
                String comuna = partes[1];
                int precioPorPersona = Integer.parseInt(partes[2].trim());


                Tour nuevoTour = new Tour(nombre, comuna, precioPorPersona);

                listaTours.add(nuevoTour);
            }

        } catch (IOException e) {
            System.out.println("Error al intentar leer el archivo de datos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de formato: No se pudo convertir el precio a numero. " + e.getMessage());
        }


        return listaTours;
    }
}