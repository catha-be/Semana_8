package ui;

import model.*;
import data.GestorEntidades;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Clase InterfazGUI - Interfaz gráfica para gestionar entidades
 * 
 * Proporciona una interfaz visual simple utilizando JFrame que permite:
 * - Ingresar datos para crear nuevas entidades (GuiaTuristico, Vehiculo)
 * - Visualizar un resumen de las entidades registradas
 * - Diferenciar visualmente entre distintos tipos de entidades
 */
public class InterfazGUI extends JFrame {
    private GestorEntidades gestor;
    private JTextArea areaTexto;
    private JPanel panelBotones;
    
    public InterfazGUI() {
        this.gestor = new GestorEntidades();
        inicializarVentana();
    }
    
    /**
     * Inicializa la ventana principal
     */
    private void inicializarVentana() {
        setTitle("Llanquihue Tour - Gestor de Entidades");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Área de texto para mostrar información
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 11));
        areaTexto.setText("Bienvenido a Llanquihue Tour - Gestor de Entidades\n\n" +
                         "Selecciona una opción en los botones de abajo para comenzar.\n");
        
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setPreferredSize(new Dimension(900, 500));
        
        // Panel de botones
        panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(new Color(240, 240, 240));
        
        JButton btnAgregarGuia = new JButton("Agregar Guía Turístico");
        JButton btnAgregarVehiculo = new JButton("Agregar Vehículo");
        JButton btnAgregarCliente = new JButton("Agregar Cliente");
        JButton btnAgregarColaborador = new JButton("Agregar Colaborador");
        JButton btnVerTodas = new JButton("Ver Todas las Entidades");
        JButton btnEstadisticas = new JButton("Estadísticas");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnSalir = new JButton("Salir");
        
        btnAgregarGuia.addActionListener(e -> agregarGuia());
        btnAgregarVehiculo.addActionListener(e -> agregarVehiculo());
        btnAgregarCliente.addActionListener(e -> agregarCliente());
        btnAgregarColaborador.addActionListener(e -> agregarColaborador());
        btnVerTodas.addActionListener(e -> verTodasLasEntidades());
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas());
        btnLimpiar.addActionListener(e -> areaTexto.setText(""));
        btnSalir.addActionListener(e -> System.exit(0));
        
        panelBotones.add(btnAgregarGuia);
        panelBotones.add(btnAgregarVehiculo);
        panelBotones.add(btnAgregarCliente);
        panelBotones.add(btnAgregarColaborador);
        panelBotones.add(btnVerTodas);
        panelBotones.add(btnEstadisticas);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnSalir);
        
        // Agregar componentes al panel principal
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        
        add(panelPrincipal);
        setVisible(true);
    }
    
    /**
     * Abre diálogo para agregar un nuevo colaborador externo
     */
    private void agregarColaborador() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField rut = new JTextField();
        JTextField nombre = new JTextField();
        JTextField apellido = new JTextField();
        JTextField telefono = new JTextField();
        JTextField email = new JTextField();
        JTextField empresa = new JTextField();
        JTextField puesto = new JTextField();
        JTextField tipoServicio = new JTextField();
        
        panel.add(new JLabel("RUT:")); panel.add(rut);
        panel.add(new JLabel("Nombre:")); panel.add(nombre);
        panel.add(new JLabel("Apellido:")); panel.add(apellido);
        panel.add(new JLabel("Teléfono:")); panel.add(telefono);
        panel.add(new JLabel("Email:")); panel.add(email);
        panel.add(new JLabel("Empresa:")); panel.add(empresa);
        panel.add(new JLabel("Puesto:")); panel.add(puesto);
        panel.add(new JLabel("Tipo de Servicio:")); panel.add(tipoServicio);
        
        int resultado = JOptionPane.showConfirmDialog(this, panel, 
                                                      "Agregar Nuevo Colaborador Externo", 
                                                      JOptionPane.OK_CANCEL_OPTION);
        
        if (resultado == JOptionPane.OK_OPTION) {
            try {
                ColaboradorExterno colaborador = new ColaboradorExterno(
                    rut.getText(),
                    nombre.getText(),
                    apellido.getText(),
                    telefono.getText(),
                    email.getText(),
                    empresa.getText(),
                    puesto.getText(),
                    tipoServicio.getText()
                );
                
                gestor.agregarEntidad(colaborador);
                areaTexto.append("\n✓ Colaborador agregado exitosamente:\n");
                areaTexto.append(colaborador.mostrarResumen() + "\n");
                areaTexto.append("\n");
                
                JOptionPane.showMessageDialog(this, "Colaborador agregado exitosamente", 
                                             "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), 
                                             "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Abre diálogo para agregar un nuevo cliente
     */
    private void agregarCliente() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField rut = new JTextField();
        JTextField nombre = new JTextField();
        JTextField apellido = new JTextField();
        JTextField telefono = new JTextField();
        JTextField email = new JTextField();
        
        // Campos de Dirección
        JTextField calle = new JTextField();
        JTextField numero = new JTextField();
        JTextField comuna = new JTextField();
        JTextField ciudad = new JTextField();
        JTextField zip = new JTextField();
        
        panel.add(new JLabel("--- Datos Personales ---")); panel.add(new JLabel(""));
        panel.add(new JLabel("RUT:")); panel.add(rut);
        panel.add(new JLabel("Nombre:")); panel.add(nombre);
        panel.add(new JLabel("Apellido:")); panel.add(apellido);
        panel.add(new JLabel("Teléfono:")); panel.add(telefono);
        panel.add(new JLabel("Email:")); panel.add(email);
        
        panel.add(new JLabel("--- Dirección ---")); panel.add(new JLabel(""));
        panel.add(new JLabel("Calle:")); panel.add(calle);
        panel.add(new JLabel("Número:")); panel.add(numero);
        panel.add(new JLabel("Comuna:")); panel.add(comuna);
        panel.add(new JLabel("Ciudad:")); panel.add(ciudad);
        panel.add(new JLabel("Cód. Postal:")); panel.add(zip);
        
        int resultado = JOptionPane.showConfirmDialog(this, panel, 
                                                      "Agregar Nuevo Cliente", 
                                                      JOptionPane.OK_CANCEL_OPTION);
        
        if (resultado == JOptionPane.OK_OPTION) {
            try {
                // Primero creamos la Dirección (Composición)
                Direccion dir = new Direccion(
                    calle.getText(),
                    Integer.parseInt(numero.getText()),
                    comuna.getText(),
                    ciudad.getText(),
                    zip.getText()
                );
                
                // Luego creamos el Cliente
                Cliente cliente = new Cliente(
                    rut.getText(),
                    nombre.getText(),
                    apellido.getText(),
                    telefono.getText(),
                    email.getText(),
                    dir
                );
                
                gestor.agregarEntidad(cliente);
                areaTexto.append("\n✓ Cliente agregado exitosamente:\n");
                areaTexto.append(cliente.mostrarResumen() + "\n");
                areaTexto.append("\n");
                
                JOptionPane.showMessageDialog(this, "Cliente agregado exitosamente", 
                                             "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), 
                                             "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Abre diálogo para agregar un nuevo guía turístico
     */
    private void agregarGuia() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField rut = new JTextField();
        JTextField nombre = new JTextField();
        JTextField apellido = new JTextField();
        JTextField telefono = new JTextField();
        JTextField email = new JTextField();
        JTextField especialidad = new JTextField();
        JTextField experiencia = new JTextField();
        JTextField idiomas = new JTextField();
        JCheckBox disponible = new JCheckBox("Disponible");
        disponible.setSelected(true);
        
        panel.add(new JLabel("RUT:"));
        panel.add(rut);
        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);
        panel.add(new JLabel("Apellido:"));
        panel.add(apellido);
        panel.add(new JLabel("Teléfono:"));
        panel.add(telefono);
        panel.add(new JLabel("Email:"));
        panel.add(email);
        panel.add(new JLabel("Especialidad:"));
        panel.add(especialidad);
        panel.add(new JLabel("Años de Experiencia:"));
        panel.add(experiencia);
        panel.add(new JLabel("Idiomas:"));
        panel.add(idiomas);
        panel.add(new JLabel(""));
        panel.add(disponible);
        
        int resultado = JOptionPane.showConfirmDialog(this, panel, 
                                                      "Agregar Nuevo Guía Turístico", 
                                                      JOptionPane.OK_CANCEL_OPTION);
        
        if (resultado == JOptionPane.OK_OPTION) {
            try {
                GuiaTuristico guia = new GuiaTuristico(
                    rut.getText(),
                    nombre.getText(),
                    apellido.getText(),
                    telefono.getText(),
                    email.getText(),
                    especialidad.getText(),
                    Integer.parseInt(experiencia.getText()),
                    idiomas.getText(),
                    disponible.isSelected()
                );
                
                gestor.agregarEntidad(guia);
                areaTexto.append("\n✓ Guía Turístico agregado exitosamente:\n");
                areaTexto.append(guia.mostrarResumen() + "\n");
                areaTexto.append("\n");
                
                JOptionPane.showMessageDialog(this, "Guía Turístico agregado exitosamente", 
                                             "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa valores válidos", 
                                             "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Abre diálogo para agregar un nuevo vehículo
     */
    private void agregarVehiculo() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField marca = new JTextField();
        JTextField modelo = new JTextField();
        JTextField patente = new JTextField();
        JTextField año = new JTextField();
        JTextField tipo = new JTextField();
        JTextField capacidad = new JTextField();
        JCheckBox disponible = new JCheckBox("Disponible");
        disponible.setSelected(true);
        
        panel.add(new JLabel("Marca:"));
        panel.add(marca);
        panel.add(new JLabel("Modelo:"));
        panel.add(modelo);
        panel.add(new JLabel("Patente:"));
        panel.add(patente);
        panel.add(new JLabel("Año:"));
        panel.add(año);
        panel.add(new JLabel("Tipo (Auto/Bus/Minibús):"));
        panel.add(tipo);
        panel.add(new JLabel("Capacidad (personas):"));
        panel.add(capacidad);
        panel.add(new JLabel(""));
        panel.add(disponible);
        
        int resultado = JOptionPane.showConfirmDialog(this, panel, 
                                                      "Agregar Nuevo Vehículo", 
                                                      JOptionPane.OK_CANCEL_OPTION);
        
        if (resultado == JOptionPane.OK_OPTION) {
            try {
                Vehiculo vehiculo = new Vehiculo(
                    marca.getText(),
                    modelo.getText(),
                    patente.getText(),
                    Integer.parseInt(año.getText()),
                    tipo.getText(),
                    Integer.parseInt(capacidad.getText()),
                    disponible.isSelected()
                );
                
                gestor.agregarEntidad(vehiculo);
                areaTexto.append("\n✓ Vehículo agregado exitosamente:\n");
                areaTexto.append(vehiculo.mostrarResumen() + "\n");
                areaTexto.append("\n");
                
                JOptionPane.showMessageDialog(this, "Vehículo agregado exitosamente", 
                                             "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa valores válidos", 
                                             "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Muestra todas las entidades registradas
     */
    private void verTodasLasEntidades() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════════════════════════════╗\n");
        sb.append("║                    TODAS LAS ENTIDADES REGISTRADAS                             ║\n");
        sb.append("╚════════════════════════════════════════════════════════════════════════════════╝\n\n");
        
        List<Registrable> entidades = gestor.obtenerEntidades();
        int contador = 1;
        
        for (Registrable entidad : entidades) {
            sb.append("[").append(contador).append("]\n");
            sb.append(entidad.mostrarResumen()).append("\n");
            
            if (entidad instanceof GuiaTuristico) {
                sb.append("└─ TIPO: Guía Turístico\n\n");
            } else if (entidad instanceof Vehiculo) {
                sb.append("└─ TIPO: Vehículo\n\n");
            } else if (entidad instanceof ColaboradorExterno) {
                sb.append("└─ TIPO: Colaborador Externo\n\n");
            } else if (entidad instanceof Cliente) {
                sb.append("└─ TIPO: Cliente\n\n");
            }
            
            contador++;
        }
        
        sb.append("╔════════════════════════════════════════════════════════════════════════════════╗\n");
        sb.append("║                            Total: ").append(entidades.size()).append(" entidades\n");
        sb.append("╚════════════════════════════════════════════════════════════════════════════════╝\n");
        
        areaTexto.setText(sb.toString());
    }
    
    /**
     * Muestra estadísticas del sistema
     */
    private void mostrarEstadisticas() {
        List<Registrable> entidades = gestor.obtenerEntidades();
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
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════════════════════════════╗\n");
        sb.append("║                              ESTADÍSTICAS DEL SISTEMA                          ║\n");
        sb.append("╚════════════════════════════════════════════════════════════════════════════════╝\n\n");
        sb.append("📍 Guías Turísticos: ").append(guias).append("\n");
        sb.append("🚌 Vehículos: ").append(vehiculos).append("\n");
        sb.append("🤝 Colaboradores Externos: ").append(colaboradores).append("\n");
        sb.append("👤 Clientes: ").append(clientes).append("\n");
        sb.append("📊 Total de Entidades: ").append(entidades.size()).append("\n\n");
        sb.append("╚════════════════════════════════════════════════════════════════════════════════╝\n");
        
        areaTexto.setText(sb.toString());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfazGUI());
    }
}
