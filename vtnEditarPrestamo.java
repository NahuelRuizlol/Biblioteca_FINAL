package bibliotecaRespaldo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

// Ventana destinada a editar los datos de un préstamo existente en el sistema
public class vtnEditarPrestamo extends JFrame {

    // Constructor, recibe todos los datos que se pueden modificar y recursos para la edición y actualización visual
    public vtnEditarPrestamo(
        String isbn, String ci, String tipo, 
        String fecha, 
        String finPrestamo, String nombreApellido, 
        gestor ge, DefaultTableModel modelo, int filaSeleccionada
    ) {
        setTitle("Editar Préstamo");
        setSize(400, 330);
        setResizable(false);
        setLocationRelativeTo(null);

        // --- PANEL PRINCIPAL Y CAMPOS EDITABLES ---
        JPanel panel = new JPanel(new GridLayout(0,2,8,8));

        // Separar nombre y apellido si es posible
        String nombreNuevo = nombreApellido.contains(" ") 
            ? nombreApellido.substring(0, nombreApellido.indexOf(" ")) 
            : nombreApellido;
        String apellidoNuevo = nombreApellido.contains(" ") 
            ? nombreApellido.substring(nombreApellido.indexOf(" ")+1) 
            : "";

        // Campos del formulario:
        JTextField txtTipo = new JTextField(tipo);
        JTextField txtNombre = new JTextField(nombreNuevo);
        txtNombre.setEditable(false);
        JTextField txtApellido = new JTextField(apellidoNuevo);
        txtApellido.setEditable(false);
        JTextField txtFecha = new JTextField(fecha);
        JTextField txtFinPrestamo = new JTextField(finPrestamo);

        // Campos claves no editables: ISBN y CI para mantener integridad referencial
        JTextField txtISBN = new JTextField(isbn); txtISBN.setEditable(false);
        JTextField txtCI = new JTextField(ci); txtCI.setEditable(false);

        // Añade campos y etiquetas de forma organizada al panel
        panel.add(new JLabel("ISBN:"));         panel.add(txtISBN);
        panel.add(new JLabel("CI:"));           panel.add(txtCI);
        panel.add(new JLabel("Tipo:"));         panel.add(txtTipo);
        panel.add(new JLabel("Nombre:"));       panel.add(txtNombre);
        panel.add(new JLabel("Apellido:"));     panel.add(txtApellido);
        panel.add(new JLabel("Fecha:"));        panel.add(txtFecha);
        panel.add(new JLabel("Fin Préstamo:")); panel.add(txtFinPrestamo);

        // --- BOTONES DE ACCIÓN: GUARDAR CAMBIOS Y CANCELAR ---
        JButton btnGuardar = new JButton("Guardar cambios") {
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

        // Configuración de estilo de botones
        btnGuardar.setOpaque(false);
        btnGuardar.setContentAreaFilled(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        btnCancelar.setOpaque(false);
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setFocusPainted(false);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnGuardar); panelBotones.add(btnCancelar);

        // --- ACCIÓN GUARDAR: Actualiza datos en BD y refresca el modelo de la tabla
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String tipoNuevo        = txtTipo.getText();
                    String nombre           = txtNombre.getText();
                    String apellido         = txtApellido.getText();
                    String fechaNueva       = txtFecha.getText();
                    String finPrestamoNueva = txtFinPrestamo.getText();

                    // Ahora se pasan los datos
                    ge.editarPrestamo(
                        isbn, ci, tipoNuevo, fechaNueva, finPrestamoNueva, nombre, apellido
                    );

                    modelo.setRowCount(0);
                    ge.listarPrestamos(modelo);

                    JOptionPane.showMessageDialog(null, "Préstamo editado correctamente.");
                    dispose();
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al editar préstamo: " + ex.getMessage());
                }
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        // --- DISEÑO FINAL Y LAYOUT ---
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
