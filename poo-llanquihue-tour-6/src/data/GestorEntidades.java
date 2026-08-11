package data;

import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona una colección polimórfica de entidades registrables de la agencia
 * (guías, colaboradores y vehículos). Centraliza la creación de los objetos y
 * ofrece operaciones que diferencian el comportamiento según el tipo concreto
 * de cada entidad mediante {@code instanceof}.
 */
public class GestorEntidades {

    private final List<Registrable> entidades;

    /**
     * Crea el gestor e inicializa la colección con un conjunto de entidades de
     * prueba, combinando objetos de las distintas clases de la jerarquía.
     */
    public GestorEntidades() {
        entidades = new ArrayList<>();
        entidades.add(new GuiaTuristico("Ana Soto", "11111111-1", "+56911111111", "Espanol, Ingles"));
        entidades.add(new GuiaTuristico("Luis Vera", "22222222-2", "+56922222222", "Espanol, Aleman"));
        entidades.add(new ColaboradorExterno("Marta Diaz", "33333333-3", "+56933333333", "Turismo Sur", "Fotografia"));
        entidades.add(new Vehiculo("Van 1", "GHTR-45", "Van", 12));
        entidades.add(new Vehiculo("Bus 1", "JKLM-88", "Bus", 35));
    }

    /**
     * Agrega una entidad a la colección.
     *
     * @param entidad la entidad a agregar
     */
    public void agregar(Registrable entidad) {
        entidades.add(entidad);
    }

    /** @return la lista de entidades gestionadas */
    public List<Registrable> getEntidades() {
        return entidades;
    }

    /**
     * Recorre la colección y devuelve el resumen de cada entidad, aprovechando
     * el polimorfismo: cada objeto responde con la versión de
     * {@code mostrarResumen()} de su tipo real.
     *
     * @return el texto con el resumen de todas las entidades
     */
    public String listarResumenes() {
        StringBuilder sb = new StringBuilder();
        for (Registrable entidad : entidades) {
            sb.append(entidad.mostrarResumen()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Calcula la capacidad total de pasajeros sumando la capacidad de todos los
     * vehículos de la colección. Requiere identificar los objetos de tipo
     * {@link Vehiculo} con {@code instanceof} para acceder a un dato que solo
     * esa clase posee.
     *
     * @return la suma de capacidades de todos los vehículos
     */
    public int calcularCapacidadFlota() {
        int total = 0;
        for (Registrable entidad : entidades) {
            if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                total += vehiculo.getCapacidad();
            }
        }
        return total;
    }

    /**
     * Construye un directorio de contacto con el nombre y el teléfono de todas
     * las personas de la colección. Usa {@code instanceof Persona} para incluir
     * solo a las entidades que poseen teléfono, dejando fuera a los vehículos.
     *
     * @return el texto con el directorio de contacto de las personas
     */
    public String generarDirectorio() {
        StringBuilder sb = new StringBuilder();
        for (Registrable entidad : entidades) {
            if (entidad instanceof Persona) {
                Persona persona = (Persona) entidad;
                sb.append(persona.getNombre())
                        .append(" - ")
                        .append(persona.getTelefono())
                        .append("\n");
            }
        }
        return sb.toString();
    }
}