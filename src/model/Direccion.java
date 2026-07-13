package model;

/**
 * Clase Direccion - Representa una dirección física
 */
public class Direccion {
    private String calle;
    private int numero;
    private String comuna;
    private String ciudad;
    private String codigoPostal;

    public Direccion(String calle, int numero, String comuna, String ciudad, String codigoPostal) {
        if (calle == null || calle.trim().isEmpty()) {
            throw new IllegalArgumentException("La calle no puede estar vacía");
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número debe ser mayor a 0");
        }
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public String getCalle() { return calle; }
    public int getNumero() { return numero; }
    public String getComuna() { return comuna; }
    public String getCiudad() { return ciudad; }
    public String getCodigoPostal() { return codigoPostal; }

    public void setCalle(String calle) { this.calle = calle; }
    public void setNumero(int numero) { this.numero = numero; }
    public void setComuna(String comuna) { this.comuna = comuna; }

    public String getDireccionCompleta() {
        return calle + " " + numero + ", " + comuna + ", " + ciudad + " (" + codigoPostal + ")";
    }

    @Override
    public String toString() {
        return getDireccionCompleta();
    }
}
