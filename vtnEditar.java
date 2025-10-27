package bibliotecaRespaldo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

// Ventana que permite editar los datos de un libro seleccionado
public class vtnEditar extends JFrame {
    // Referencias necesarias para operar sobre la base y actualizar la tabla
    gestor ge;
    DefaultTableModel modelo;
    int fila;

    // Constructor: recibe información del libro a editar, el gestor, el modelo de tabla y el índice de fila
    public vtnEditar(String isbn, String nombre, String autor, String editorial, int ejemplares, String repetido, String estado, String donado, String genero, gestor ge, DefaultTableModel modelo, int fila) {

        this.ge = ge;
        this.modelo = modelo;
        this.fila = fila;

        setTitle("Biblioteca - Editar Libro");
        setSize(700, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);

        // Panel principal donde se organiza la ventana, color y sectores
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(60, 63, 65));
        setContentPane(mainPanel);

        // Título visual grande en la parte superior de la ventana
        JLabel titulo = new JLabel("Editar Libro", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(210, 210, 210));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        mainPanel.add(titulo, BorderLayout.NORTH);

        // Panel que contiene todos los campos editables del libro, con layout de grilla para organización vertical
        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(new Color(60, 63, 65));
        panelCampos.setPreferredSize(new Dimension(400, 370));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 18, 14, 18);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 15);
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);

        // Arreglo de etiquetas para cada campo
        JLabel[] labels = {
                new JLabel("ISBN:"), new JLabel("Nombre:"), new JLabel("Autor:"), new JLabel("Editorial:"),
                new JLabel("Ejemplares:"), new JLabel("Repetido:"), new JLabel("Estado:"), new JLabel("Donado:"), new JLabel("Género:")
        };

        // Arreglo de campos de texto editables (uno por atributo del libro)
        JTextField[] fields = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(labelFont);
            labels[i].setForeground(Color.WHITE);
            c.gridx = 0;
            c.gridy = i;
            c.weightx = 0.2;
            panelCampos.add(labels[i], c);

            fields[i] = new JTextField();
            fields[i].setFont(fieldFont);
            fields[i].setPreferredSize(new Dimension(260, 40));
            c.gridx = 1;
            c.weightx = 0.8;
            panelCampos.add(fields[i], c);
        }

        // Precarga los valores originales del libro para poder editarlos
        fields[0].setText(isbn); fields[0].setEditable(false);    // El ISBN se bloquea, es clave primaria y no se puede editar
        fields[1].setText(nombre);
        fields[2].setText(autor);
        fields[3].setText(editorial);
        fields[4].setText(String.valueOf(ejemplares));
        fields[5].setText(String.valueOf(repetido));
        fields[6].setText(estado);
        fields[7].setText(String.valueOf(donado));
        fields[8].setText(genero);

        mainPanel.add(panelCampos, BorderLayout.CENTER);

        // Panel inferior con botones de acción (guardar cambios o cerrar ventana)
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 18));
        panelBotones.setBackground(new Color(60, 63, 65));

        // Botón guardar, con diseño personalizado mediante paintComponent
        JButton btnEditar = new JButton("Guardar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(70, 190, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnEditar.setOpaque(false);
        btnEditar.setContentAreaFilled(false);
        btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEditar.setFocusPainted(false);
        btnEditar.setFont(new Font("Arial", Font.BOLD, 17));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setBorderPainted(false);

        // Botón cerrar, también con diseño visual propio para dar feedback de acción destructiva
        JButton btnCerrar = new JButton("Cerrar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(230, 70, 70));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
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

        panelBotones.add(btnEditar);
        panelBotones.add(btnCerrar);
        mainPanel.add(panelBotones, BorderLayout.SOUTH);

        // --- LÓGICA PRINCIPAL DE EDICIÓN (GUARDAR CAMBIOS) ---
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verifica que ninguno de los campos esté vacío antes de guardar
                for (JTextField campo : fields) {
                    if (campo.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete todos los campos");
                        return;
                    }
                }

                // Obtiene los valores actualizados de todos los campos
                String nuevoIsbn = fields[0].getText();
                String nuevoNombre = fields[1].getText();
                String nuevoAutor = fields[2].getText();
                String nuevaEditorial = fields[3].getText();
                String nuevoEstado = fields[6].getText();
                String nuevoGenero = fields[8].getText();
                int nuevoEjemplares;
                String nuevoRepetido = fields[5].getText();
                String nuevoDonado = fields[7].getText();

                // Convierte el campo "Ejemplares" a entero y valida el formato numérico
                try {
                    nuevoEjemplares = Integer.parseInt(fields[4].getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Campos numéricos inválidos.");
                    return;
                }

                // Envía los datos actualizados al gestor para modificar el registro en la base de datos
                ge.editarLibro(nuevoIsbn, nuevoNombre, nuevoAutor, nuevaEditorial,
                               nuevoEjemplares, nuevoRepetido, nuevoEstado, nuevoDonado, nuevoGenero);

                // Actualiza la fila respectiva en el modelo de la tabla (sincronización visual)
                modelo.setValueAt(nuevoNombre, fila, 1);
                modelo.setValueAt(nuevoAutor, fila, 2);
                modelo.setValueAt(nuevaEditorial, fila, 3);
                modelo.setValueAt(nuevoEjemplares, fila, 4);
                modelo.setValueAt(nuevoRepetido, fila, 5);
                modelo.setValueAt(nuevoEstado, fila, 6);
                modelo.setValueAt(nuevoDonado, fila, 7);
                modelo.setValueAt(nuevoGenero, fila, 8);

                // Muestra mensaje de éxito y cierra la ventana de edición
                JOptionPane.showMessageDialog(null, "Se editó correctamente");
                dispose();
            }
        });

        // Listener para cerrar ventana sin guardar cambios
        btnCerrar.addActionListener(e -> dispose());
    }
}
