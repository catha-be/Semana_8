package model;

/**
 * Clase Vehiculo - Representa un vehículo de transporte
 * 
 * Implementa Registrable directamente (no hereda de Persona)
 * para demostrar que múltiples clases distintas pueden implementar
 * la misma interfaz.
 */
public class Vehiculo implements Registrable {
    private String marca;
    private String modelo;
    private String patente;
    private int año;
    private String tipo; // Auto, Bus, Minibús, etc.
    private int capacidad;
    private boolean disponible;
    
    public Vehiculo(String marca, String modelo, String patente, int año, 
                    String tipo, int capacidad, boolean disponible) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía");
        }
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío");
        }
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía");
        }
        if (año < 1900) {
            throw new IllegalArgumentException("El año no es válido");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.patente = patente;
        this.año = año;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.disponible = disponible;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getPatente() {
        return patente;
    }
    
    public void setPatente(String patente) {
        this.patente = patente;
    }
    
    public int getAño() {
        return año;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public int getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    @Override
    public String mostrarResumen() {
        return String.format(
            "🚌 VEHÍCULO\n" +
            "├─ Tipo: %s\n" +
            "├─ Marca: %s\n" +
            "├─ Modelo: %s\n" +
            "├─ Patente: %s\n" +
            "├─ Año: %d\n" +
            "├─ Capacidad: %d personas\n" +
            "└─ Disponible: %s",
            tipo, marca, modelo, patente, año, capacidad,
            (disponible ? "Sí" : "No")
        );
    }
}
