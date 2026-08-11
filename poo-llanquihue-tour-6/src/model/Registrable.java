package model;

/**
 * Contrato comun para toda entidad gestionable de la agencia. Obliga a quien
 * la implemente a ofrecer un resumen textual de si misma.
 */
public interface Registrable {

    /**
     * Devuelve un resumen textual de la entidad, apto para mostrarse tanto por
     * consola como en la interfaz grafica.
     *
     * @return el resumen de la entidad
     */
    String mostrarResumen();
}