package bibliotecaRespaldo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class vtnInicioSesion extends JFrame {
    gestor ge = new gestor();

    private final String CONTRASENA_PERMITIDA = "alvarofigueredo";

    public vtnInicioSesion() {
        this.setTitle("Biblioteca - Inicio Sesión");

        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle bounds = env.getMaximumWindowBounds();
        this.setBounds(bounds);

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 255, 255));
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints cMain = new GridBagConstraints();
        cMain.fill = GridBagConstraints.BOTH;
        cMain.weightx = 1;
        cMain.weighty = 1;

        JPanel panelCampos = new JPanel();
        panelCampos.setPreferredSize(new Dimension(400, 200));
        panelCampos.setBackground(new Color(0, 0, 0, 180));
        panelCampos.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel jlbCon = new JLabel("Contraseña:");
        jlbCon.setForeground(Color.WHITE);
        c.gridx = 0;
        c.gridy = 0;
        panelCampos.add(jlbCon, c);

        //Limitador de caracteres usando DocumentFilter
        JPasswordField tfCon = new JPasswordField(16); // Campo para la contraseña, máximo 16 caracteres visibles

        tfCon.setEchoChar('*');

        // Limita a 16 caracteres ("alvarofigueredo")
        tfCon.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                if (str == null) return;
                // solo permite insertar si no supera los caracteres permitidos
                if ((getLength() + str.length()) <= CONTRASENA_PERMITIDA.length()) {
                    super.insertString(offs, str, a);
                }
            }
        });

        c.gridx = 1;
        panelCampos.add(tfCon, c);

        JButton btnInicio = new JButton("Iniciar Sesión") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 30;
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnInicio.setOpaque(false);
        btnInicio.setContentAreaFilled(false);
        btnInicio.setSize(60, 40);
        btnInicio.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnInicio.setFocusPainted(false);
        btnInicio.setFont(new Font("Arial", Font.BOLD, 14));
        btnInicio.setBackground(new Color(160, 152, 128));
        btnInicio.setBorderPainted(false);
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 2;
        panelCampos.add(btnInicio, c);

        ImageIcon imgOriginal = new ImageIcon("C:/Users/nahue/OneDrive/Desktop/biblioteca.jpg");
        Image imgEscalada = imgOriginal.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(imgEscalada));
        logo.setOpaque(false);
        logo.setHorizontalAlignment(SwingConstants.CENTER);

        cMain.gridx = 0;
        cMain.gridy = 0;
        cMain.weightx = 0.4;
        mainPanel.add(panelCampos, cMain);

        cMain.gridx = 1;
        cMain.weightx = 0.6;
        mainPanel.add(logo, cMain);

        this.setContentPane(mainPanel);

        //Accion para iniciar sesión 
        ActionListener iniciarSesionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String contrasena = new String(tfCon.getPassword()).trim();

                if (contrasena.equals(CONTRASENA_PERMITIDA)) {
                    vtnInicioSesion.this.dispose();
                    ge.mostrarPrincipal();
                } else {
                    JOptionPane.showMessageDialog(null, "Contraseña incorrecta.");
                }
            }
        };

        btnInicio.addActionListener(iniciarSesionListener);

        //Permite presionar enter en el campo contraseña para iniciar sesion
        tfCon.addActionListener(iniciarSesionListener);

        
    }
}
