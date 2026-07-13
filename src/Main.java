import ui.InterfazGUI;
import javax.swing.SwingUtilities;

/**
 * Clase Main - Punto de entrada de la aplicación
 * 
 * Configurada para lanzar directamente la interfaz gráfica de usuario (GUI).
 */
public class Main {
    public static void main(String[] args) {
        // Lanzamos la interfaz gráfica en el hilo de despacho de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            new InterfazGUI().setVisible(true);
        });
    }
}
