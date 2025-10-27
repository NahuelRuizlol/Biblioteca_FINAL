package bibliotecaRespaldo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

// Ventana principal del sistema, gestiona el menú y la navegación entre inventario y préstamos
public class vtnPrincipal extends JFrame {
    // Paneles y layout para alternar entre tablas de inventario y préstamos
    private JPanel panelTablas;
    private CardLayout cardTablas;
    private JPanel panelTablaL, panelTablaP;

    // Paneles y layout para alternar grupos de botones entre modos de inventario y préstamos
    private JPanel panelBotones;
    private CardLayout cardBotones;
    private JPanel panelBotonesInventario, panelBotonesPrestamos;

    // Botones principales de la interfaz
    JButton btnVerP, btnAlta, btnBaja, btnEdit, btnAct, btnVerPersonas, btnRegistrarPersona, btnInstrucciones, btnCerrar;
    JButton btnVerL, btnPrestamo, btnBajaP, btnEditP, btnActP;

    // Instancia del gestor que se encarga de la lógica y acceso a datos
    gestor ge = new gestor();

    // Constructor: configura estructura gráfica, botones, listeners y funcionalidad general
    public vtnPrincipal() {

        this.setTitle("Biblioteca - Menu principal");
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setResizable(false);

        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle bounds = env.getMaximumWindowBounds();
        this.setBounds(bounds);

        // --- TABLAS ---
        cardTablas = new CardLayout();
        panelTablas = new JPanel(cardTablas);

        DefaultTableModel modeloL = new DefaultTableModel();
        modeloL.addColumn("ISBN");
        modeloL.addColumn("NOMBRE");
        modeloL.addColumn("AUTOR");
        modeloL.addColumn("EDITORIAL");
        modeloL.addColumn("EJEMPLARES");
        modeloL.addColumn("REPETIDO");
        modeloL.addColumn("ESTADO");
        modeloL.addColumn("DONADO");
        modeloL.addColumn("GENERO");

        JTable tablaL = new JTable(modeloL);
        JScrollPane scrollL = new JScrollPane(tablaL);
        panelTablaL = new JPanel(new BorderLayout());
        JLabel lblTituloTablaL = new JLabel("Inventario Libros", SwingConstants.CENTER);
        lblTituloTablaL.setFont(new Font("Arial", Font.BOLD, 14));
        lblTituloTablaL.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        panelTablaL.add(lblTituloTablaL, BorderLayout.NORTH);
        panelTablaL.add(scrollL, BorderLayout.CENTER);

        DefaultTableModel modeloP = new DefaultTableModel();
        modeloP.addColumn("Tipo");
        modeloP.addColumn("CI");
        modeloP.addColumn("Nombre y Apellido");
        modeloP.addColumn("ISBN");
        modeloP.addColumn("Fecha Préstamo");
        modeloP.addColumn("Fin Préstamo");

        JTable tablaP = new JTable(modeloP);
        JScrollPane scrollP = new JScrollPane(tablaP);
        panelTablaP = new JPanel(new BorderLayout());
        JLabel lblTituloTablaP = new JLabel("Préstamos Hechos", SwingConstants.CENTER);
        lblTituloTablaP.setFont(new Font("Arial", Font.BOLD, 14));
        lblTituloTablaP.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        panelTablaP.add(lblTituloTablaP, BorderLayout.NORTH);
        panelTablaP.add(scrollP, BorderLayout.CENTER);

        panelTablas.add(panelTablaL, "libros");
        panelTablas.add(panelTablaP, "prestamos");

        // --- BOTONES PERSONALIZADOS ---
        btnVerP = nuevoBotonColor("Cambiar a préstamos", new Color(210, 100, 67));
        btnAlta = nuevoBotonColor("Alta libro", new Color(0,157,67));
        btnBaja = nuevoBotonColor("Baja Libro", new Color(210, 100, 67));
        btnEdit = nuevoBotonColor("Editar libro", new Color(42, 122, 162));
        btnAct = nuevoBotonColor("Actualizar lista", new Color(102, 102, 255));
        btnVerPersonas = nuevoBotonColor("Personas registradas", new Color(0,157,67));
        btnRegistrarPersona = nuevoBotonColor("Registrar persona", new Color(0,157,67));
        btnInstrucciones = nuevoBotonColor("Instrucciones de uso", new Color(190, 112, 110));
        btnCerrar = nuevoBotonColor("Cerrar sesión", new Color(210, 100, 67));

        btnVerL = nuevoBotonColor("Cambiar a inventario", new Color(210, 100, 67));
        btnPrestamo = nuevoBotonColor("Alta Préstamo", new Color(0,157,67));
        btnBajaP = nuevoBotonColor("Baja Préstamo", new Color(210, 100, 67));
        btnEditP = nuevoBotonColor("Editar Préstamo", new Color(42,122,162));
        btnActP = nuevoBotonColor("Actualizar préstamos", new Color(102, 102, 255));

        // --- Agrupación de botones en paneles separados (inventario y préstamos) ---
        panelBotonesInventario = new JPanel();
        panelBotonesInventario.setLayout(new BoxLayout(panelBotonesInventario, BoxLayout.Y_AXIS));
        for (JButton b : new JButton[]{btnVerP, btnAlta, btnBaja, btnEdit, btnAct, btnVerPersonas, btnRegistrarPersona, btnInstrucciones, btnCerrar}) {
            b.setMaximumSize(new Dimension(180, 40));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelBotonesInventario.add(b);
            panelBotonesInventario.add(Box.createVerticalStrut(8));
        }

        panelBotonesPrestamos = new JPanel();
        panelBotonesPrestamos.setLayout(new BoxLayout(panelBotonesPrestamos, BoxLayout.Y_AXIS));
        for (JButton b : new JButton[]{btnVerL, btnPrestamo, btnBajaP, btnEditP, btnActP, btnVerPersonas, btnRegistrarPersona, btnCerrar}) {
            b.setMaximumSize(new Dimension(180, 40));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelBotonesPrestamos.add(b);
            panelBotonesPrestamos.add(Box.createVerticalStrut(8));
        }

        cardBotones = new CardLayout();
        panelBotones = new JPanel(cardBotones);
        panelBotones.add(panelBotonesInventario, "inventario");
        panelBotones.add(panelBotonesPrestamos, "prestamos");

        // --- Estrutura layout principal ---
        this.setLayout(new BorderLayout());
        this.add(panelBotones, BorderLayout.WEST);
        this.add(panelTablas, BorderLayout.CENTER);

        cardTablas.show(panelTablas, "libros");
        cardBotones.show(panelBotones, "inventario");

        // --- LISTENERS ---
        btnVerP.addActionListener(e -> {
            cardTablas.show(panelTablas, "prestamos");
            cardBotones.show(panelBotones, "prestamos");
        });
        btnVerL.addActionListener(e -> {
            cardTablas.show(panelTablas, "libros");
            cardBotones.show(panelBotones, "inventario");
        });

        btnAlta.addActionListener(e -> ge.mostrarAlta());
        btnBaja.addActionListener(e -> {
            int filaSeleccionada = tablaL.getSelectedRow();
            if (filaSeleccionada != -1) {
                String isbn = modeloL.getValueAt(filaSeleccionada, 0).toString();
                int confirmacion = JOptionPane.showConfirmDialog(
                        null, "¿Seguro que quieres borrar el libro con ISBN: " + isbn + "?",
                        "Confirmar borrado", JOptionPane.YES_NO_OPTION
                );
                if (confirmacion == JOptionPane.YES_OPTION) {
                    ge.borrarLibro(isbn);
                    modeloL.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(null, "Libro borrado correctamente.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero un libro de la tabla.");
            }
        });
        btnEdit.addActionListener(e -> {
            int filaSeleccionada = tablaL.getSelectedRow();
            if (filaSeleccionada != -1) {
                String isbn = modeloL.getValueAt(filaSeleccionada, 0).toString();
                String nombre = modeloL.getValueAt(filaSeleccionada, 1).toString();
                String autor = modeloL.getValueAt(filaSeleccionada, 2).toString();
                String editorial = modeloL.getValueAt(filaSeleccionada, 3).toString();
                int ejemplares = Integer.parseInt(modeloL.getValueAt(filaSeleccionada, 4).toString());
                String repetido = modeloL.getValueAt(filaSeleccionada, 5).toString();
                String estado = modeloL.getValueAt(filaSeleccionada, 6).toString();
                String donado = modeloL.getValueAt(filaSeleccionada, 7).toString();
                String genero = modeloL.getValueAt(filaSeleccionada, 8).toString();
                vtnEditar vtE = new vtnEditar(isbn, nombre, autor, editorial, ejemplares, repetido, estado, donado, genero, ge, modeloL, filaSeleccionada);
                vtE.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero un libro de la tabla.");
            }
        });
        btnInstrucciones.addActionListener(e -> ge.mostrarInstrucciones());
        btnCerrar.addActionListener(e -> {
            this.dispose();
            vtnInicioSesion vt1 = new vtnInicioSesion();
            vt1.setVisible(true);
        });
        btnAct.addActionListener(e -> ge.listarLibros(modeloL));
        btnVerPersonas.addActionListener(e -> ge.mostrarPersonasRegistradas());
        btnRegistrarPersona.addActionListener(e -> ge.mostrarAltaPersona());

        btnPrestamo.addActionListener(e -> ge.mostrarPrestamo());
        btnBajaP.addActionListener(e -> {
            int filaSeleccionada = tablaP.getSelectedRow();
            if (filaSeleccionada != -1) {
                String ci = modeloP.getValueAt(filaSeleccionada, 1).toString();
                String isbn = modeloP.getValueAt(filaSeleccionada, 3).toString();
                int confirmacion = JOptionPane.showConfirmDialog(
                        null, "¿Seguro que quieres borrar el préstamo con CI: " + ci + " e ISBN: " + isbn + "?",
                        "Confirmar borrado de préstamo", JOptionPane.YES_NO_OPTION
                );
                if (confirmacion == JOptionPane.YES_OPTION) {
                    ge.borrarPrestamo(isbn, ci);
                    modeloP.setRowCount(0);
                    ge.listarPrestamos(modeloP);
                    JOptionPane.showMessageDialog(null, "Préstamo borrado correctamente.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero un préstamo de la tabla.");
            }
        });
        btnEditP.addActionListener(e -> {
            int filaSeleccionada = tablaP.getSelectedRow();
            if (filaSeleccionada != -1) {
                String tipo = modeloP.getValueAt(filaSeleccionada, 0).toString();
                String ci = modeloP.getValueAt(filaSeleccionada, 1).toString();
                String nombreApellido = modeloP.getValueAt(filaSeleccionada, 2).toString();
                String isbn = modeloP.getValueAt(filaSeleccionada, 3).toString();
                String fecha = modeloP.getValueAt(filaSeleccionada, 4).toString();
                String finPrestamo = modeloP.getValueAt(filaSeleccionada, 5).toString();
                vtnEditarPrestamo ventanaEditar = new vtnEditarPrestamo(isbn, ci, tipo, fecha, finPrestamo, nombreApellido, ge, modeloP, filaSeleccionada
                );
                ventanaEditar.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero un préstamo de la tabla.");
            }
        });
        btnActP.addActionListener(e -> {
            modeloP.setRowCount(0);
            ge.listarPrestamos(modeloP);
        });
    }

    // Utilidad para crear botones custom redondeados con color específico
    private JButton nuevoBotonColor(String texto, Color color) {
        JButton b = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = getHeight();
                g2.setColor(color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFont(new Font("Arial", Font.BOLD, 12));
        return b;
    }
}
