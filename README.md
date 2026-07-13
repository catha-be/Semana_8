# Llanquihue Tour - Sistema de Gestión de Entidades (Semana 8)

## Descripción del Sistema
Este sistema es una solución integral para la gestión de recursos de la agencia de turismo **Llanquihue Tour**. El sistema permite el registro, administración y visualización de diversas entidades (Guías Turísticos, Vehículos, Clientes y Colaboradores Externos) utilizando una arquitectura orientada a objetos avanzada.

El proyecto destaca por el uso de **interfaces**, **polimorfismo** y **colecciones heterogéneas**, permitiendo tratar objetos de distinta naturaleza de forma uniforme bajo un contrato común, además de diferenciar comportamientos específicos mediante la lógica de `instanceof`.

## Arquitectura del Proyecto

### Interfaces
*   **`Registrable`**: Interfaz base que define el contrato `mostrarResumen()`. Es el núcleo del polimorfismo en el sistema.

### Clases de Modelo
*   **`Persona` (Abstracta)**: Implementa `Registrable`. Clase base para todos los recursos humanos.
    *   **`GuiaTuristico`**: Representa a los guías con especialidad e idiomas.
    *   **`ColaboradorExterno`**: Representa personal externo con datos de empresa y servicio.
    *   **`Cliente`**: Representa a los clientes, incluyendo una relación de **Composición** con la clase `Direccion`.
*   **`Vehiculo`**: Implementa `Registrable` directamente. Demuestra cómo objetos que no son personas pueden ser parte de la misma colección.
*   **`Direccion`**: Clase de apoyo para la gestión de ubicaciones de clientes.

### Lógica y Datos
*   **`GestorEntidades`**: Clase encargada de administrar la colección `List<Registrable>`. Contiene la lógica para agregar entidades, generar reportes y calcular estadísticas utilizando `instanceof`.

### Interfaz de Usuario
*   **`InterfazGUI`**: Ventana principal desarrollada en Java Swing que proporciona un entorno visual simple e intuitivo para interactuar con el sistema.

## Instrucciones de Ejecución

Para ejecutar el programa en IntelliJ IDEA o cualquier IDE de Java, siga estos pasos:

1.  Localice el archivo **`Main.java`** en el directorio `src/`.
2.  Haga clic derecho sobre el archivo y seleccione **Run 'Main.main()'**.
3.  El sistema iniciará automáticamente la **Interfaz Gráfica (GUI)**.
4.  La aplicación cargará datos iniciales de prueba para que pueda visualizar el funcionamiento de inmediato.
5.  Utilice los botones de la parte inferior para:
    *   Registrar nuevas entidades a través de formularios.
    *   Ver el reporte completo de todas las entidades registradas.
    *   Visualizar estadísticas basadas en el tipo de objeto.

---
*Desarrollado para el curso de Desarrollo Orientado a Objetos - Semana 8.*
