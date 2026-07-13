package model;

/**
 * Clase ColaboradorExterno - Representa un colaborador externo de la agencia
 * 
 * Extiende Persona e implementa Registrable para ser gestionado
 * como una entidad registrable del sistema.
 */
public class ColaboradorExterno extends Persona {
    private String empresa;
    private String puesto;
    private String tipoServicio;
    
    public ColaboradorExterno(String rut, String nombre, String apellido, String telefono, String email,
                             String empresa, String puesto, String tipoServicio) {
        super(rut, nombre, apellido, telefono, email);
        this.empresa = empresa;
        this.puesto = puesto;
        this.tipoServicio = tipoServicio;
    }
    
    public String getEmpresa() {
        return empresa;
    }
    
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public String getTipoServicio() {
        return tipoServicio;
    }
    
    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }
    
    @Override
    public String mostrarResumen() {
        return String.format(
            "🤝 COLABORADOR EXTERNO\n" +
            "├─ RUT: %s\n" +
            "├─ Nombre: %s\n" +
            "├─ Empresa: %s\n" +
            "├─ Puesto: %s\n" +
            "├─ Tipo de Servicio: %s\n" +
            "├─ Teléfono: %s\n" +
            "└─ Email: %s",
            rut, getNombreCompleto(), empresa, puesto, tipoServicio, telefono, email
        );
    }
}
