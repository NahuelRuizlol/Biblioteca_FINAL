package bibliotecaRespaldo;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

// Ventana que presenta el listado de todos los préstamos registrados en el sistema
public class vtnPrestamosEchos extends JFrame {
    // Instancia del gestor para acceder a la lógica de consulta y actualización de préstamos
    gestor ge = new gestor();

    // Modelo de tabla usado para representar los datos de préstamos en el JTable
    DefaultTableModel modelo;

    // Constructor principal, inicializa y configura la interfaz visual y funcionalidad de la ventana
    public vtnPrestamosEchos() {
        setTitle("Biblioteca - Préstamos Hechos");
        setSize(1000, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Etiqueta de título superior
        JLabel lblTitulo = new JLabel("Lista de Préstamos Hechos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

        // Configuración del modelo de la tabla: define columnas relevantes para los préstamos
        modelo = new DefaultTableModel();
        modelo.addColumn("Tipo");
        modelo.addColumn("CI");
        modelo.addColumn("Nombre y Apellido");
        modelo.addColumn("ISBN");
        modelo.addColumn("Fecha Préstamo");
        modelo.addColumn("Fin Préstamo");

        // Tabla visual con el modelo configurado, scroll para manejo de gran cantidad de registros
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // Ajustes: bloquea la reordenación de columnas y la edición de tamaño para mantener la estructura
        tabla.getTableHeader().setReorderingAllowed(false);
        TableColumnModel modeloColumnas = tabla.getColumnModel();
        for (int i = 0; i < modeloColumnas.getColumnCount(); i++)
            modeloColumnas.getColumn(i).setResizable(false);

        // Botón para actualizar/refrescar el listado de préstamos en pantalla
        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(0,157,67));
        btnActualizar.setForeground(Color.WHITE);

        // Botón para cerrar la ventana y retornar a las opciones de préstamos
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(new Color(255,51,51));
        btnCerrar.setForeground(Color.WHITE);

        // Panel inferior para agrupar los botones de acción
        JPanel panelBoton = new JPanel();
        panelBoton.add(btnActualizar);
        panelBoton.add(btnCerrar);

        // Configuración del layout principal para la ventana: título arriba, tabla al centro, botones abajo
        setLayout(new BorderLayout());
        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);

        // Lógica de llenado inicial: consulta y muestra todos los préstamos al abrir la ventana
        ge.listarPrestamos(modelo);

        // Listener para botón de actualizar, limpia y recarga todos los datos de préstamos
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modelo.setRowCount(0);
                ge.listarPrestamos(modelo); // Actualiza la tabla completamente y sincroniza con la BD
            }
        });

        // Listener para botón de cerrar, cierra ventana y abre el menú de opciones de préstamos
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                ge.mostrarOpcionesPrestamos();
            }
        });
    }
}
