package model;

/**
 * Clase GuiaTuristico - Representa un guía de turismo especializado
 * 
 * Extiende Persona e implementa Registrable para ser gestionado
 * como una entidad registrable del sistema.
 */
public class GuiaTuristico extends Persona {
    private String especialidad;
    private int experiencia; // en años
    private String idiomas;
    private boolean disponible;
    
    public GuiaTuristico(String rut, String nombre, String apellido, String telefono, String email, 
                         String especialidad, int experiencia, String idiomas, boolean disponible) {
        super(rut, nombre, apellido, telefono, email);
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía");
        }
        if (experiencia < 0) {
            throw new IllegalArgumentException("La experiencia no puede ser negativa");
        }
        this.especialidad = especialidad;
        this.experiencia = experiencia;
        this.idiomas = idiomas;
        this.disponible = disponible;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public int getExperiencia() {
        return experiencia;
    }
    
    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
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
            "📍 GUÍA TURÍSTICO\n" +
            "├─ RUT: %s\n" +
            "├─ Nombre: %s\n" +
            "├─ Especialidad: %s\n" +
            "├─ Experiencia: %d años\n" +
            "├─ Idiomas: %s\n" +
            "├─ Disponible: %s\n" +
            "├─ Teléfono: %s\n" +
            "└─ Email: %s",
            rut, getNombreCompleto(), especialidad, experiencia, idiomas,
            (disponible ? "Sí" : "No"), telefono, email
        );
    }
}
