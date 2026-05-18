import java.awt.*;
import javax.swing.*;

public class App extends JFrame {

    // Componentes de la Interfaz Gráfica (Swing)
    private JTextArea txtResultado;
    private JTextField txtEntrada;
    private JButton btnProcesar;

    public App() {
        // Configuración básica de la ventana
        setTitle("Clasificador de Edades - Java");
        setSize(550, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(248, 250, 252));

        // 1. Panel Superior (Título)
        JLabel lblTitulo = new JLabel("Clasificación Categórica de Edades", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16)); // Corregido: Font.BOLD
        lblTitulo.setForeground(new Color(15, 23, 42));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. Panel Central (Controles de Entrada por teclado)
        JPanel panelControl = new JPanel(new GridLayout(2, 1, 5, 5));
        panelControl.setBackground(Color.WHITE);
        panelControl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20),
                BorderFactory.createLineBorder(new Color(226, 232, 240))
        ));

        JLabel lblPrompt = new JLabel(" Edades a clasificar (separadas por comas):");
        lblPrompt.setFont(new Font("Arial", Font.BOLD, 10)); // Corregido: Font.BOLD
        lblPrompt.setForeground(new Color(100, 116, 139));

        txtEntrada = new JTextField("12, 17, 25, 34, 48, 65, 72");
        txtEntrada.setFont(new Font("Consolas", Font.PLAIN, 11)); // Corregido: Font.PLAIN
        txtEntrada.setHorizontalAlignment(JTextField.CENTER);

        panelControl.add(lblPrompt);
        panelControl.add(txtEntrada);

        // 3. Panel Inferior (Botón y Área de Reporte Alineado)
        JPanel panelInferior = new JPanel(new BorderLayout(5, 10));
        panelInferior.setBackground(new Color(248, 250, 252));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 20, 20, 20));

        btnProcesar = new JButton("Generar Reporte Alineado ⚙️");
        btnProcesar.setFont(new Font("Arial", Font.BOLD, 10)); // Corregido: Font.BOLD
        btnProcesar.setBackground(new Color(79, 70, 229));
        btnProcesar.setForeground(Color.WHITE);
        btnProcesar.setFocusPainted(false);
        btnProcesar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        txtResultado = new JTextArea();
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 10)); // Corregido: Font.PLAIN
        txtResultado.setEditable(false);
        txtResultado.setBackground(new Color(241, 245, 249));
        txtResultado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(txtResultado);

        panelInferior.add(btnProcesar, BorderLayout.NORTH);
        panelInferior.add(scrollPane, BorderLayout.CENTER);

        add(panelControl, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Evento del botón simplificado con expresión Lambda
        btnProcesar.addActionListener(e -> ejecutarProcesamiento());

        ejecutarProcesamiento();
    }

    private void ejecutarProcesamiento() {
        try {
            String[] partes = txtEntrada.getText().split(",");
            int[] edades = new int[partes.length];

            for (int i = 0; i < partes.length; i++) {
                edades[i] = Integer.parseInt(partes[i].trim());
            }

            String reporte = clasificarEdadesReporte(edades);
            txtResultado.setText(reporte);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa únicamente números enteros válidos separados por comas.", 
                "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (ArrayIndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error crítico de índices controlado:\n" + ex.getMessage(), 
                "Excepción Atrapada", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Evalúa y formatea el reporte utilizando expresiones switch-case estándar
     * compatibles con todas las versiones de Java modernas sin activar "preview features".
     */
           public static String clasificarEdadesReporte(int[] edades) {
        StringBuilder sb = new StringBuilder();
        // Encabezado alineado
        sb.append(String.format("%-10s | %-12s | %-15s\n", "ÍNDICE", "EDAD", "CATEGORÍA"));
        sb.append("-------------------------------------------\n");

        // CAMBIO AQUÍ: Cambiamos '<=' por '<' para que sea un ciclo seguro que no desborde
        for (int i = 0; i < edades.length; i++) {
            int edadActual = edades[i];
            String categoria;

            if (edadActual >= 0 && edadActual <= 12) {
                categoria = "INFANTIL";
            } else if (edadActual >= 13 && edadActual <= 17) {
                categoria = "JUVENIL";
            } else if (edadActual >= 18 && edadActual <= 59) {
                categoria = "ADULTO";
            } else {
                categoria = "SENIOR";
            }

            sb.append(String.format("Posición %-2d | %-3d años     | %-15s\n", i, edadActual, categoria));
        }

        // BORRAMOS el 'throw new ArrayIndexOutOfBoundsException' que estaba aquí abajo
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
