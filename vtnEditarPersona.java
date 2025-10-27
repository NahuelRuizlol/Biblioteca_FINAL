package bibliotecaRespaldo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

// Ventana destinada a editar los datos de una persona registrada en el sistema
public class vtnEditarPersona extends JFrame {

    // Constructor principal, recibe los datos actuales y referencias para actualizar la tabla
    public vtnEditarPersona(String tipo, String ci, String nombreApellido,
                            String telefono, String direccion,
                            gestor ge, DefaultTableModel modelo, int filaSeleccionada) {

        setTitle("Editar Persona");
        setSize(400, 330);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal para organizar campos y controles visuales
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

        // Campos de texto del formulario; tipo y CI no son editables
        JTextField tfTipo = new JTextField(tipo); tfTipo.setEditable(false);
        JTextField tfCI = new JTextField(ci); tfCI.setEditable(false);
        JTextField tfNombreApellido = new JTextField(nombreApellido);
        JTextField tfTelefono = new JTextField(telefono);
        JTextField tfDireccion = new JTextField(direccion);

        // Agrega todos los campos al panel y les asigna sus etiquetas
        panel.add(new JLabel("Tipo:"));           panel.add(tfTipo);
        panel.add(new JLabel("CI:"));             panel.add(tfCI);
        panel.add(new JLabel("Nombre y Apellido:")); panel.add(tfNombreApellido);
        panel.add(new JLabel("Teléfono:"));       panel.add(tfTelefono);
        panel.add(new JLabel("Dirección:"));      panel.add(tfDireccion);

        // Botón guardar cambios, estilo redondeado y verde
        JButton btnGuardar = new JButton("Guardar Cambios") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(70, 190, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setContentAreaFilled(false);

        // Botón cancelar edición, estilo rojo
        JButton btnCancelar = new JButton("Cancelar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(255, 51, 51));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.addActionListener(e -> dispose());

        // Panel inferior donde se agrupan los botones de acción
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        // Listener para guardar cambios: actualiza la persona en la base y refresca la fila en la tabla visual
        btnGuardar.addActionListener(e -> {
            try {
                String nuevoNombre = tfNombreApellido.getText();
                String nuevoTelefono = tfTelefono.getText();
                String nuevaDireccion = tfDireccion.getText();

                // Llamada al backend para actualizar los datos en la BD
                ge.editarPersona(ci, nuevoNombre, nuevoTelefono, nuevaDireccion);

                // Sincronización: actualiza la fila respectiva en la tabla visual (JTable)
                modelo.setValueAt(nuevoNombre, filaSeleccionada, 2);
                modelo.setValueAt(nuevoTelefono, filaSeleccionada, 3);
                modelo.setValueAt(nuevaDireccion, filaSeleccionada, 4);

                // Muestra mensaje de éxito y cierra la ventana
                JOptionPane.showMessageDialog(null, "Persona editada correctamente.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al editar persona: " + ex.getMessage());
            }
        });

        // Layout final de la ventana, organizando paneles y botones
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
