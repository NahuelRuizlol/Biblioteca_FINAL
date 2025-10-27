package bibliotecaRespaldo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Ventana para registrar una nueva persona en el sistema (estudiante o profesor)
public class vtnAltaPersona extends JFrame {
    // Referencia al gestor, utilizado para delegar la lógica de registro en backend
    gestor ge;

    // Constructor principal. Recibe el gestor para poder intercambiar datos con la capa lógica.
    public vtnAltaPersona(gestor ge) {
        this.ge = ge;
        setTitle("Biblioteca - Registrar Persona");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con GridBagLayout para organización flexible de componentes
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(60,63,65));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 18, 12, 18);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campo desplegable para seleccionar tipo de persona ("Estudiante" o "Profesor")
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setFont(new Font("Arial", Font.BOLD, 15));
        lblTipo.setForeground(Color.WHITE);
        panel.add(lblTipo, gbc);
        JComboBox<String> cbTipo = new JComboBox<>(new String[] { "Estudiante", "Profesor" });
        gbc.gridx = 1;
        panel.add(cbTipo, gbc);

        // Campos de texto correspondientes: CI, Nombre y Apellido, Teléfono y Dirección
        String[] campos = { "CI", "Nombre y Apellido", "Telefono", "Direccion" };
        JTextField[] fields = new JTextField[campos.length];
        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i+1;
            JLabel label = new JLabel(campos[i]+":");
            label.setFont(new Font("Arial", Font.BOLD, 15));
            label.setForeground(Color.WHITE);
            panel.add(label, gbc);
            gbc.gridx = 1;
            fields[i] = new JTextField(16);
            panel.add(fields[i], gbc);
        }

        // Botón registrar con estilo visual customizado (redondeado y verde)
        gbc.gridx = 0;
        gbc.gridy = campos.length+2;
        JButton btnAlta = new JButton("Registrar") {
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
        btnAlta.setForeground(Color.WHITE);
        btnAlta.setFont(new Font("Arial", Font.BOLD, 15));
        btnAlta.setFocusPainted(false);
        btnAlta.setBorderPainted(false);
        btnAlta.setContentAreaFilled(false);
        btnAlta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(btnAlta, gbc);

        // Botón cerrar ventana con estilo rojo
        gbc.gridx = 1;
        JButton btnCerrar = new JButton("Cerrar") {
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
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 15));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnCerrar, gbc);

        // Acción: Validación y registro de datos al presionar "Registrar"
        btnAlta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Validación: chequea que todos los campos de texto estén completos antes de registrar
                for (JTextField campo : fields) {
                    if (campo.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(vtnAltaPersona.this, "Todos los campos son obligatorios.");
                        return;
                    }
                }

                // Traslada los valores del formulario a la base de datos vía gestor
                ge.registrarPersona(
                    cbTipo.getSelectedItem().toString(),  // Tipo (combo)
                    fields[0].getText().trim(),           // CI
                    fields[1].getText().trim(),           // Nombre y Apellido
                    fields[2].getText().trim(),           // Teléfono
                    fields[3].getText().trim()            // Dirección
                );

                // Confirmación visual del registro exitoso, luego se cierra la ventana
                JOptionPane.showMessageDialog(vtnAltaPersona.this, "Persona registrada correctamente.");
                dispose();
            }
        });

        // Acción: cerrar/desechar ventana cuando el usuario pulsa "Cerrar"
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        // Establece el panel principal como contenido de la ventana
        add(panel);
    }
}
