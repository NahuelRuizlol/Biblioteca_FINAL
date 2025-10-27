package bibliotecaRespaldo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Ventana destinada a registrar un nuevo libro en la base de datos
public class vtnAlta extends JFrame {

    // Instancia del gestor para acceder a la lógica de inserción en DB
    gestor ge = new gestor();
    // Frame auxiliar usado para mostrar mensajes de aviso
    JFrame aviso = new JFrame();

    // Constructor principal, configura la UI y los listeners
    public vtnAlta() {

        this.setTitle("Biblioteca - Registrar Libro");
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setSize(700, 750);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        // Panel principal que contiene todos los elementos de la ventana
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(60, 63, 65)); // Fondo oscuro
        this.setContentPane(mainPanel);

        // Título para la ventana, centrado y con fuente grande/borde inferior
        JLabel titulo = new JLabel("Nuevo Libro", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(210, 210, 210));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        mainPanel.add(titulo, BorderLayout.NORTH);

        // Panel con GridBagLayout para organizar campos de entrada del formulario
        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(new Color(60, 63, 65));
        panelCampos.setPreferredSize(new Dimension(400, 370));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 18, 14, 18);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 15);
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);

        // Etiquetas de cada campo requerido para el libro
        JLabel[] labels = {
            new JLabel("ISBN:"), new JLabel("Nombre:"), new JLabel("Autor:"), new JLabel("Editorial:"),
            new JLabel("Ejemplares:"), new JLabel("Repetido:"), new JLabel("Estado:"), new JLabel("Donado:"), new JLabel("Genero:")
        };

        // Campos de entrada correspondientes a cada atributo del libro
        JTextField[] fields = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(labelFont);
            labels[i].setForeground(Color.WHITE);
            c.gridx = 0; c.gridy = i;
            c.weightx = 0.2;
            panelCampos.add(labels[i], c);

            fields[i] = new JTextField();
            fields[i].setFont(fieldFont);
            fields[i].setPreferredSize(new Dimension(260, 40));
            c.gridx = 1; c.gridy = i;
            c.weightx = 0.8;
            panelCampos.add(fields[i], c);
        }
        mainPanel.add(panelCampos, BorderLayout.CENTER);

        // Panel inferior para agrupar botones de acción del formulario
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 18));
        panelBotones.setBackground(new Color(60, 63, 65));

        // Botón para registrar libro, con estilo visual customizado antialiasing y color verde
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
        btnAlta.setOpaque(false);
        btnAlta.setContentAreaFilled(false);
        btnAlta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAlta.setFocusPainted(false);
        btnAlta.setFont(new Font("Arial", Font.BOLD, 17));
        btnAlta.setForeground(Color.WHITE);
        btnAlta.setBorderPainted(false);

        // Botón de cerrar ventana, con diseño visual rojo
        JButton btnCerrar = new JButton("Cerrar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(new Color(230, 70, 70));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnCerrar.setOpaque(false);
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 17));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setBorderPainted(false);

        // Agrega ambos botones al panel y coloca el panel en la zona SOUTH del BorderLayout
        panelBotones.add(btnAlta);
        panelBotones.add(btnCerrar);
        mainPanel.add(panelBotones, BorderLayout.SOUTH);

        // Listener principal del botón registrar: validación, toma de datos y alta real en la base
        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verifica que todos los campos tengan información antes de intentar registrar
                for (JTextField campo : fields) {
                    if (campo.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(aviso, "Complete todos los campos");
                        return;
                    }
                }
                try {
                    // Obtención y asignación de valores capturados desde los campos del formulario
                    String isbn = fields[0].getText();
                    String nombre = fields[1].getText();
                    String autor = fields[2].getText();
                    String editorial = fields[3].getText();
                    int ejemplares = Integer.parseInt(fields[4].getText());
                    String repetido = fields[5].getText();
                    String estado = fields[6].getText();
                    String donado = fields[7].getText();
                    String genero = fields[8].getText();

                    // Invoca la lógica de gestor para crear el libro en la base de datos
                    ge.registrarLibro(
                        isbn, nombre, autor, editorial, ejemplares, repetido, estado, donado, genero
                    );

                    // Muestra mensaje confirmando la operación exitosa y limpia los campos del formulario
                    JOptionPane.showMessageDialog(aviso, "Libro registrado: " + nombre);
                    for (JTextField campo : fields) campo.setText("");
                } catch (NumberFormatException ex) {
                    // Si el usuario ingresa un valor no numérico en "Ejemplares", muestra error específico
                    JOptionPane.showMessageDialog(aviso, "Solo ‘Ejemplares’ requiere números.");
                }
            }
        });

        // Listener del botón cerrar, simplemente cierra/dispose la ventana de alta
        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vtnAlta.this.dispose();
            }
        });
    }
}
