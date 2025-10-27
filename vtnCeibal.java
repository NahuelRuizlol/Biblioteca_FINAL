package bibliotecaRespaldo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

// Ventana para registrar préstamos: gestiona la interfaz y la lógica para asignar libros/laptops
public class vtnCeibal extends JFrame {
    // Referencia al gestor, encargado de la conexión y operaciones de base de datos
    gestor ge = new gestor();

    // Contador estático para asignar identificadores únicos a laptops prestadas
    private static int contadorLaptops = 0;
    // Constante que determina la cantidad máxima de días permitidos para un préstamo
    public static final int DIAS_MAX_PRESTAMO = 15;

    // Constructor principal de la ventana
    public vtnCeibal() {
        // Configuración general de la ventana - tamaño, título, posición y terminación
        this.setTitle("Biblioteca - Registrar Préstamo");
        this.setSize(600, 500); 
        this.setLocationRelativeTo(null); 
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setResizable(false);

        // Panel principal con layout de grilla para organizar los campos y controles gráficos
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230, 230, 220)); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título central
        JLabel lblTitulo = new JLabel("REGISTRAR PRÉSTAMO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);
        gbc.gridwidth = 1;

        // Campo y etiqueta para ingresar la cédula
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblCedula, gbc);

        JTextField tfCedula = new JTextField(15);
        gbc.gridx = 1;
        panel.add(tfCedula, gbc);

        // Botón para buscar persona por cédula, con estilo visual personalizado
        JButton btnBuscar = new JButton("Buscar") {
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
        btnBuscar.setOpaque(false);
        btnBuscar.setContentAreaFilled(false);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 13));
        btnBuscar.setBorderPainted(false);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(btnBuscar, gbc);

        // Campo y etiqueta para mostrar nombre (autocompletado si encuentra la CI)
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(lblNombre, gbc);

        JTextField tfNombre = new JTextField(15);
        tfNombre.setEditable(false);
        gbc.gridx = 1;
        panel.add(tfNombre, gbc);

        // Campo y etiqueta para mostrar apellido (idem nombre)
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(lblApellido, gbc);

        JTextField tfApellido = new JTextField(15);
        tfApellido.setEditable(false);
        gbc.gridx = 1;
        panel.add(tfApellido, gbc);

        // Etiqueta y selector para el tipo de préstamo (Libro o Laptop)
        JLabel lblTipo = new JLabel("Tipo de prést.:");
        lblTipo.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(lblTipo, gbc);

        String[] opciones = {"Libro", "Laptop"};
        JComboBox<String> comboTipo = new JComboBox<>(opciones);
        gbc.gridx = 1;
        panel.add(comboTipo, gbc);

        // Campo para ISBN, editable solo si es préstamo de libro
        JLabel lblISBN = new JLabel("ISBN (si es una laptop, ponga 0):");
        lblISBN.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(lblISBN, gbc);

        JTextField tfISBN = new JTextField(15);
        gbc.gridx = 1;
        panel.add(tfISBN, gbc);

        // Calcula límite de fecha de entrega, desde hoy hasta 15 días después (valor máximo permitido)
        Date hoy = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(hoy);
        cal.add(Calendar.DAY_OF_MONTH, DIAS_MAX_PRESTAMO);
        Date fechaMax = cal.getTime();

        // Etiqueta y campo para seleccionar fecha máxima de devolución permitida (spinner)
        JLabel lblFechaFin = new JLabel("Fecha límite:");
        lblFechaFin.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(lblFechaFin, gbc);

        SpinnerDateModel spinnerModel = new SpinnerDateModel(hoy, hoy, fechaMax, Calendar.DAY_OF_MONTH);
        JSpinner spinnerFechaFin = new JSpinner(spinnerModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinnerFechaFin, "yyyy-MM-dd");
        spinnerFechaFin.setEditor(editor);
        gbc.gridx = 1;
        panel.add(spinnerFechaFin, gbc);

        // Texto informativo sobre cantidad máxima de días posibles de préstamo
        JLabel ayudaLimite = new JLabel("Máximo días permitidos: " + DIAS_MAX_PRESTAMO);
        ayudaLimite.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1; gbc.gridy = 8;
        panel.add(ayudaLimite, gbc);

        // Botón para registrar el préstamo, con estilo visual propio
        JButton btnRegistrar = new JButton("Registrar Préstamo") {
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
        btnRegistrar.setOpaque(false);
        btnRegistrar.setContentAreaFilled(false);
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 13));
        btnRegistrar.setBorderPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 9;
        panel.add(btnRegistrar, gbc);

        // Botón para cerrar la ventana, con color especial para indicar acción destructiva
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
        btnCerrar.setOpaque(false);
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 13));
        btnCerrar.setBorderPainted(false);
        gbc.gridx = 1;
        panel.add(btnCerrar, gbc);

        // Añade el panel construido a la ventana principal
        this.add(panel);

        // Listener: Busca la persona ingresada por su CI y completa los campos de nombre y apellido si existe
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String ci = tfCedula.getText().trim();
                Persona datosPersona = ge.buscarPersonaPorCI(ci);
                if (datosPersona != null) {
                    tfNombre.setText(datosPersona.getNombre());
                    tfApellido.setText(datosPersona.getApellido());
                } else {
                    JOptionPane.showMessageDialog(vtnCeibal.this, "La CI puesta no está en la base de datos");
                    tfNombre.setText("");
                    tfApellido.setText("");
                }
            }
        });

        // Listener: Realiza el proceso de registro del préstamo en la base de datos
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String ci = tfCedula.getText().trim();
                String nombre = tfNombre.getText().trim();
                String apellido = tfApellido.getText().trim();
                String tipo = comboTipo.getSelectedItem().toString();

                String isbn;
                if (tipo.equals("Libro")) {
                    isbn = tfISBN.getText().trim();
                } else {
                    isbn = tfISBN.getText().trim(); // para laptops el número es generado automáticamente
                }

                String fecha = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                Date fechaFinDate = (Date) spinnerFechaFin.getValue();
                String finPrestamo = new SimpleDateFormat("yyyy-MM-dd").format(fechaFinDate);

                // Verifica que todos los campos obligatorios estén completos
                if (ci.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                    JOptionPane.showMessageDialog(vtnCeibal.this, "Completa todos los campos y busca la CI primero.");
                } else {
                    // Realiza inserción de datos; el gestor invoca el método que crea el registro en la base
                    ge.registrarPrestamo(isbn, nombre, apellido, ci, fecha, finPrestamo, tipo);
                    JOptionPane.showMessageDialog(vtnCeibal.this, "Préstamo registrado\nDesde: " + fecha + " hasta: " + finPrestamo);
                }
            }
        });
        
        // Listener: Controla el comportamiento del campo ISBN según el tipo de préstamo seleccionado por el usuario
        comboTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tipoSeleccionado = comboTipo.getSelectedItem().toString();
                if (tipoSeleccionado.equals("Laptop")) {
                    tfISBN.setEditable(false);     // Si es laptop, bloquea edición
                    contadorLaptops++;            // Asigna identificador secuencial
                    tfISBN.setText(String.valueOf(contadorLaptops));
                } else {
                    tfISBN.setEditable(true);     // Si es libro, habilita edición manual
                    tfISBN.setText("");           // Borra contenido anterior
                }
            }
        });

        // Listener para cerrar y desechar la ventana
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                vtnCeibal.this.dispose();
            }
        });
    }
}
