package bibliotecaRespaldo;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

// Ventana para mostrar, editar y borrar las personas registradas en el sistema
public class vtnPersonasRegistradas extends JFrame {
    // Instancia del gestor para operar sobre la base de datos
    gestor ge = new gestor();

    // Modelo de tabla para almacenar y visualizar datos de personas
    DefaultTableModel modelo;

    // Constructor principal; configura interfaz, eventos y carga de datos inicial
    public vtnPersonasRegistradas() {
        setTitle("Personas Registradas");
        setSize(700, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        // Definición de columnas de la tabla correspondiente a los atributos de la persona
        modelo = new DefaultTableModel();
        modelo.addColumn("Tipo");
        modelo.addColumn("CI");
        modelo.addColumn("Nombre y Apellido");
        modelo.addColumn("Telefono");
        modelo.addColumn("Direccion");

        // Creación y configuración visual de la tabla
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // Llenado inicial de la tabla usando datos de la base de datos
        ge.listarPersonas(modelo);

        // Botón para iniciar la edición de persona, diseño redondeado y color celeste
        JButton btnEditar = new JButton("Editar Persona") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(42, 122, 162));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setFont(new Font("Arial", Font.BOLD, 15));
        btnEditar.setFocusPainted(false);
        btnEditar.setBorderPainted(false);
        btnEditar.setContentAreaFilled(false);

        // Botón para borrar persona con estilo naranja
        JButton btnBorrar = new JButton("Borrar Persona") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(210, 100, 67));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnBorrar.setForeground(Color.WHITE);
        btnBorrar.setFont(new Font("Arial", Font.BOLD, 15));
        btnBorrar.setFocusPainted(false);
        btnBorrar.setBorderPainted(false);
        btnBorrar.setContentAreaFilled(false);

        // Botón para actualizar la tabla con color azul
        JButton btnActualizar = new JButton("Actualizar Tabla") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(102, 102, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setFont(new Font("Arial", Font.BOLD, 15));
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorderPainted(false);
        btnActualizar.setContentAreaFilled(false);

        // Botón para cerrar la ventana con color rojo
        JButton btnCerrar = new JButton("Cerrar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(255,51,51));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 15));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.setContentAreaFilled(false);

        // Panel inferior que agrupa todos los botones de acción
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnEditar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // --- EVENTOS Y LÓGICA DE BOTONES ---

        // Acción borrar persona: solicita confirmación y elimina el registro de la base y la tabla visual
        btnBorrar.addActionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();
            if (filaSeleccionada != -1) {
                String ci = modelo.getValueAt(filaSeleccionada, 1).toString();
                int confirmacion = JOptionPane.showConfirmDialog(
                        null,
                        "¿Seguro que quieres borrar la persona con CI: " + ci + "?",
                        "Confirmar borrado de persona",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmacion == JOptionPane.YES_OPTION) {
                    try {
                        ge.borrarPersona(ci);
                        modelo.removeRow(filaSeleccionada);
                        JOptionPane.showMessageDialog(null, "Persona borrada correctamente.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error al borrar persona: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero una persona de la tabla.");
            }
        });

        // Acción editar persona: invoca la ventana de edición con los datos de la persona seleccionada
        btnEditar.addActionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();
            if (filaSeleccionada != -1) {
                String tipo = modelo.getValueAt(filaSeleccionada, 0).toString();
                String ci = modelo.getValueAt(filaSeleccionada, 1).toString();
                String nombreApellido = modelo.getValueAt(filaSeleccionada, 2).toString();
                String telefono = modelo.getValueAt(filaSeleccionada, 3).toString();
                String direccion = modelo.getValueAt(filaSeleccionada, 4).toString();
                vtnEditarPersona ventanaEditar = new vtnEditarPersona(
                        tipo, ci, nombreApellido, telefono, direccion, ge, modelo, filaSeleccionada
                );
                ventanaEditar.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Selecciona primero una persona de la tabla.");
            }
        });

        // Actualiza la tabla limpiando y recargando todos los registros desde la base
        btnActualizar.addActionListener(e -> {
            modelo.setRowCount(0);
            ge.listarPersonas(modelo);
        });

        // Cierra la ventana cuando se presiona el botón cerrar
        btnCerrar.addActionListener(e -> dispose());
    }
}
