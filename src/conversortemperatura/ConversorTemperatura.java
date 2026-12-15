
package conversortemperatura;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class ConversorTemperatura extends JFrame {

    private JTextField txtTemperatura;
    private JComboBox<String> cmbConversion;
    private JLabel lblResultado;
    private JLabel lblFormula;

    private final Color AZUL_OSCURO = new Color(20, 35, 100);
    private final Color VIOLETA = new Color(105, 45, 220);
    private final Color AZUL = new Color(45, 105, 220);
    private final Color FONDO = new Color(239, 242, 255);

    public ConversorTemperatura() {

        setTitle("Conversor de Temperatura");
        setSize(650, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel principal = new JPanel(new BorderLayout(0, 0));
        principal.setBackground(FONDO);

        // ENCABEZADO
        JPanel encabezado = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
                );

                GradientPaint gradiente = new GradientPaint(
                    0, 0, AZUL_OSCURO,
                    getWidth(), getHeight(), VIOLETA
                );

                g2.setPaint(gradiente);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        encabezado.setPreferredSize(new Dimension(650, 155));
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("🌡 CONVERSOR DE TEMPERATURA");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(Color.WHITE);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Celsius  ↔  Fahrenheit");
        subtitulo.setFont(new Font("Arial", Font.ITALIC, 18));
        subtitulo.setForeground(new Color(225, 225, 255));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        encabezado.add(Box.createVerticalStrut(35));
        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(15));
        encabezado.add(subtitulo);

        // PANEL CENTRAL
        JPanel contenido = new JPanel();
        contenido.setBackground(FONDO);
        contenido.setBorder(new EmptyBorder(30, 45, 25, 45));
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        JLabel lblTemperatura = crearEtiqueta("Ingrese la temperatura");

        txtTemperatura = new JTextField();
        txtTemperatura.setFont(new Font("Arial", Font.PLAIN, 18));
        txtTemperatura.setMaximumSize(new Dimension(550, 48));
        txtTemperatura.setPreferredSize(new Dimension(550, 48));
        txtTemperatura.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(155, 165, 220), 2
                ),
                new EmptyBorder(5, 15, 5, 15)
            )
        );

        JLabel lblTipo = crearEtiqueta("Seleccione la conversión");

        cmbConversion = new JComboBox<>(new String[]{
            "Celsius a Fahrenheit",
            "Fahrenheit a Celsius"
        });

        cmbConversion.setFont(new Font("Arial", Font.PLAIN, 16));
        cmbConversion.setMaximumSize(new Dimension(550, 45));
        cmbConversion.setPreferredSize(new Dimension(550, 45));

        // BOTONES
        JButton btnConvertir = crearBoton("⟳  CONVERTIR", VIOLETA);
        JButton btnLimpiar = crearBoton("✕  LIMPIAR", AZUL_OSCURO);

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 15, 0));
        panelBotones.setBackground(FONDO);
        panelBotones.setMaximumSize(new Dimension(550, 55));
        panelBotones.add(btnConvertir);
        panelBotones.add(btnLimpiar);

        // PANEL RESULTADO
        JPanel panelResultado = new JPanel();
        panelResultado.setLayout(new BoxLayout(
            panelResultado, BoxLayout.Y_AXIS
        ));
        panelResultado.setBackground(Color.WHITE);
        panelResultado.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(155, 125, 240), 2
                ),
                new EmptyBorder(18, 15, 18, 15)
            )
        );
        panelResultado.setMaximumSize(new Dimension(550, 125));

        JLabel tituloResultado = new JLabel("RESULTADO");
        tituloResultado.setFont(new Font("Arial", Font.BOLD, 16));
        tituloResultado.setForeground(VIOLETA);
        tituloResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblResultado = new JLabel("--");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 34));
        lblResultado.setForeground(AZUL_OSCURO);
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblFormula = new JLabel("Esperando conversión...");
        lblFormula.setFont(new Font("Arial", Font.ITALIC, 12));
        lblFormula.setForeground(Color.GRAY);
        lblFormula.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelResultado.add(tituloResultado);
        panelResultado.add(Box.createVerticalStrut(10));
        panelResultado.add(lblResultado);
        panelResultado.add(Box.createVerticalStrut(5));
        panelResultado.add(lblFormula);

        // AGREGAR COMPONENTES
        contenido.add(lblTemperatura);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(txtTemperatura);
        contenido.add(Box.createVerticalStrut(22));

        contenido.add(lblTipo);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(cmbConversion);
        contenido.add(Box.createVerticalStrut(28));

        contenido.add(panelBotones);
        contenido.add(Box.createVerticalStrut(25));
        contenido.add(panelResultado);

        // PIE DE PAGINA
        JPanel pie = new JPanel();
        pie.setBackground(AZUL_OSCURO);
        pie.setPreferredSize(new Dimension(650, 40));

        JLabel textoPie = new JLabel(
            "Conversor de Temperatura | Java Swing"
        );
        textoPie.setForeground(Color.WHITE);
        textoPie.setFont(new Font("Arial", Font.PLAIN, 12));

        pie.add(textoPie);

        // EVENTOS
        btnConvertir.addActionListener(e -> convertir());

        btnLimpiar.addActionListener(e -> limpiar());

        txtTemperatura.addActionListener(e -> convertir());

        // VENTANA
        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(contenido, BorderLayout.CENTER);
        principal.add(pie, BorderLayout.SOUTH);

        add(principal);
    }

    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 15));
        etiqueta.setForeground(AZUL_OSCURO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);

        return etiqueta;
    }

    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getModel().isPressed()
                    ? color.darker() : color);

                g2.fill(new RoundRectangle2D.Double(
                    0, 0, getWidth(), getHeight(), 18, 18
                ));

                g2.dispose();

                super.paintComponent(g);
            }
        };

        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }

    private void convertir() {

        try {

            String valor = txtTemperatura.getText()
                .trim().replace(",", ".");

            if (valor.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingrese una temperatura.",
                    "Campo vacío",
                    JOptionPane.WARNING_MESSAGE
                );
                txtTemperatura.requestFocus();
                return;
            }

            double temperatura = Double.parseDouble(valor);

            if (!Double.isFinite(temperatura)) {
                throw new NumberFormatException();
            }

            double resultado;

            if (cmbConversion.getSelectedIndex() == 0) {

                resultado = (temperatura * 9 / 5) + 32;

                lblResultado.setText(
                    String.format("%.2f °F", resultado)
                );

                lblFormula.setText(
                    String.format(
                        "%.2f °C × 9/5 + 32 = %.2f °F",
                        temperatura, resultado
                    )
                );

            } else {

                resultado = (temperatura - 32) * 5 / 9;

                lblResultado.setText(
                    String.format("%.2f °C", resultado)
                );

                lblFormula.setText(
                    String.format(
                        "(%.2f °F - 32) × 5/9 = %.2f °C",
                        temperatura, resultado
                    )
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Ingrese un número válido.",
                "Error de conversión",
                JOptionPane.ERROR_MESSAGE
            );

            txtTemperatura.requestFocus();
            txtTemperatura.selectAll();
        }
    }

    private void limpiar() {

        txtTemperatura.setText("");
        lblResultado.setText("--");
        lblFormula.setText("Esperando conversión...");

        cmbConversion.setSelectedIndex(0);
        txtTemperatura.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

            new ConversorTemperatura().setVisible(true);
        });
    }
}
