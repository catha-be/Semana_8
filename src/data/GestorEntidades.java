package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase GestorEntidades - Gestiona todas las entidades registrables del sistema
 * 
 * Utiliza una colección genérica ArrayList<Registrable> para almacenar
 * objetos de distintas clases que implementen la interfaz Registrable.
 * Proporciona métodos para agregar, eliminar y mostrar entidades,
 * diferenciando el comportamiento según el tipo específico mediante instanceof.
 */
public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();
    
    public GestorEntidades() {
        // El constructor queda limpio ya que la lista se inicializa arriba
    }
    /**
     * Carga algunas entidades iniciales para demostración
     */
    public void cargarDatosIniciales() {
        cargarEntidadesIniciales();
    }

    private void cargarEntidadesIniciales() {
        entidades.add(new GuiaTuristico("12.345.678-9", "Carlos", "Rodríguez", "+56912345678", 
                                        "carlos@llanquihue.cl", "Gastronomía", 8, "Español, Inglés", true));
        entidades.add(new Vehiculo("Hyundai", "H350", "XX-AB-123", 2020, 
                                   "Minibús", 15, true));
        entidades.add(new ColaboradorExterno("11.222.333-4", "Ana", "García", "+56987654321", 
                                             "ana@empresa.cl", "Tours Premium", 
                                             "Coordinadora", "Planificación"));
        entidades.add(new Cliente("10.555.666-7", "Juan", "Soto", "+56955555555", 
                                  "juan.soto@email.com", new Direccion("Los Leones", 123, "Providencia", "Santiago", "7500000")));
        entidades.add(new GuiaTuristico("15.678.901-2", "Roberto", "Pérez", "+56923456789", 
                                        "roberto@llanquihue.cl", "Historia", 5, "Español, Alemán", false));
        entidades.add(new Vehiculo("Mercedes-Benz", "Sprinter", "XX-CD-456", 2019, 
                                   "Bus", 45, true));
    }

    /**
     * Muestra todos los resúmenes de las entidades registradas
     * @return String con el reporte completo
     */
    public String mostrarTodosLosResumenes() {
        return generarReporte();
    }
    
    /**
     * Agrega una nueva entidad a la colección
     */
    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }
    
    /**
     * Obtiene la lista de entidades
     */
    public List<Registrable> obtenerEntidades() {
        return entidades;
    }
    
    /**
     * Muestra todas las entidades diferenciando por tipo
     */
    public void mostrarTodasLasEntidades() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📋 REGISTRO COMPLETO DE ENTIDADES - LLANQUIHUE TOUR");
        System.out.println("=".repeat(80) + "\n");
        
        int contador = 1;
        for (Registrable entidad : entidades) {
            System.out.println("[" + contador + "]");
            System.out.println(entidad.mostrarResumen());
            
            // Aplicar lógica diferenciada según el tipo
            if (entidad instanceof GuiaTuristico) {
                System.out.println("└─ Estado: GUÍA DISPONIBLE PARA ASIGNACIÓN");
            } else if (entidad instanceof Vehiculo) {
                System.out.println("└─ Estado: VEHÍCULO REGISTRADO EN FLOTILLA");
            } else if (entidad instanceof ColaboradorExterno) {
                System.out.println("└─ Estado: COLABORADOR ACTIVO EN SISTEMA");
            } else if (entidad instanceof Cliente) {
                System.out.println("└─ Estado: CLIENTE REGISTRADO");
            }
            
            System.out.println();
            contador++;
        }
        
        System.out.println("=".repeat(80));
        System.out.println("Total de entidades: " + entidades.size());
        System.out.println("=".repeat(80) + "\n");
    }
    
    /**
     * Muestra estadísticas de las entidades registradas
     */
    public void mostrarEstadisticas() {
        int guias = 0;
        int vehiculos = 0;
        int colaboradores = 0;
        int clientes = 0;
        
        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico) {
                guias++;
            } else if (entidad instanceof Vehiculo) {
                vehiculos++;
            } else if (entidad instanceof ColaboradorExterno) {
                colaboradores++;
            } else if (entidad instanceof Cliente) {
                clientes++;
            }
        }
        
        System.out.println("\n" + "─".repeat(50));
        System.out.println("📊 ESTADÍSTICAS DEL SISTEMA");
        System.out.println("─".repeat(50));
        System.out.println("Guías Turísticos: " + guias);
        System.out.println("Vehículos: " + vehiculos);
        System.out.println("Colaboradores Externos: " + colaboradores);
        System.out.println("Clientes: " + clientes);
        System.out.println("Total: " + entidades.size());
        System.out.println("─".repeat(50) + "\n");
    }
    
    /**
     * Busca entidades de un tipo específico
     */
    public List<Registrable> buscarPorTipo(Class<?> tipo) {
        List<Registrable> resultado = new ArrayList<>();
        for (Registrable entidad : entidades) {
            if (tipo.isInstance(entidad)) {
                resultado.add(entidad);
            }
        }
        return resultado;
    }
    
    /**
     * Genera un reporte general de todas las entidades
     */
    public String generarReporte() {
        StringBuilder reporte = new StringBuilder();
        reporte.append("\n╔════════════════════════════════════════════════════════════════════════════════╗\n");
        reporte.append("║                    REPORTE GENERAL - LLANQUIHUE TOUR                             ║\n");
        reporte.append("╚════════════════════════════════════════════════════════════════════════════════╝\n\n");
        
        for (Registrable entidad : entidades) {
            reporte.append(entidad.mostrarResumen()).append("\n\n");
        }
        
        reporte.append("╔════════════════════════════════════════════════════════════════════════════════╗\n");
        reporte.append("║                              FIN DEL REPORTE                                   ║\n");
        reporte.append("╚════════════════════════════════════════════════════════════════════════════════╝\n");
        
        return reporte.toString();
    }
}
