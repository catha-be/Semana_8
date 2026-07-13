package model;

/**
 * Clase Cliente - Representa un cliente de la agencia
 * 
 * Extiende Persona e incluye una Dirección (Composición).
 */
public class Cliente extends Persona {
    private Direccion direccion;

    public Cliente(String rut, String nombre, String apellido, String telefono, String email, Direccion direccion) {
        super(rut, nombre, apellido, telefono, email);
        if (direccion == null) {
            throw new IllegalArgumentException("La dirección no puede ser nula");
        }
        this.direccion = direccion;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String mostrarResumen() {
        return String.format(
            "👤 CLIENTE\n" +
            "├─ RUT: %s\n" +
            "├─ Nombre: %s\n" +
            "├─ Teléfono: %s\n" +
            "├─ Email: %s\n" +
            "└─ Dirección: %s",
            rut, getNombreCompleto(), telefono, email, direccion
        );
    }
}
