package model;

/**
 * Interfaz Registrable - Contrato común para todas las entidades gestionables
 * 
 * Define el comportamiento común que deben cumplir todas las clases que representen
 * entidades que pueden ser registradas y mostradas en el sistema de Llanquihue Tour.
 * 
 * Las clases que implementen esta interfaz serán almacenables en colecciones genéricas
 * y podrán ser diferenciadas mediante instanceof para aplicar lógica específica.
 */
public interface Registrable {
    
    /**
     * Método que genera un resumen de la información de la entidad
     * 
     * Cada clase que implemente esta interfaz debe proporcionar su propia
     * implementación, mostrando información específica según su tipo.
     * 
     * @return String con el resumen formateado de la entidad
     */
    String mostrarResumen();
}
