import java.awt.*;
import javax.swing.*;

public class App extends JFrame {

    private final JTextArea txtResultado;
    private final JButton btnDemostrar;

    public App() {
        // Configuración básica del contenedor gráfico Swing
        setTitle("Demostración de Memoria: Aliasing vs Copia");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(248, 250, 252)); // #f8fafc

        // 1. Panel Superior (Título)
        JLabel lblTitulo = new JLabel("Aliasing vs Copias en Arrays (Java)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(15, 23, 42));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. Panel Central (Espacio para el Reporte Comparativo)
        txtResultado = new JTextArea();
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 11));
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.WHITE);
        txtResultado.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JScrollPane scrollPane = new JScrollPane(txtResultado);
        
        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panelCentro.setBackground(new Color(248, 250, 252));
        panelCentro.add(scrollPane, BorderLayout.CENTER);
        add(panelCentro, BorderLayout.CENTER);

        // 3. Panel Inferior (Botón de Acción)
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 20, 20, 20));
        panelInferior.setBackground(new Color(248, 250, 252));

        btnDemostrar = new JButton("Ejecutar Análisis de Memoria");
        btnDemostrar.setFont(new Font("Arial", Font.BOLD, 11));
        btnDemostrar.setBackground(new Color(79, 70, 229)); // Índigo
        btnDemostrar.setForeground(Color.WHITE);
        btnDemostrar.setFocusPainted(false);
        btnDemostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelInferior.add(btnDemostrar, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Disparar la acción usando expresiones Lambda
        btnDemostrar.addActionListener(e -> ejecutarAnalisis());

        // Carga automática inicial al abrir la ventana
        ejecutarAnalisis();
    }

    private void ejecutarAnalisis() {
        StringBuilder sb = new StringBuilder();

        // =========================================================================
        // FASE 1: DEMOSTRACIÓN DE ALIASING (Referencias Compartidas)
        // =========================================================================
        int[] arrayA = {1, 2, 3};
        
        // Asignación directa de referencia (Efecto Aliasing)
        int[] arrayB = arrayA; 
        
        sb.append("=== FASE 1: EFECTO DE ALIASING (REFERENCIA COMPARTIDA) ===\n");
        sb.append(String.format("Estado inicial:   A = %-12s | B = %s\n", arrayToString(arrayA), arrayToString(arrayB)));
        
        // Modificación de un elemento a través de la variable B
        arrayB[0] = 99;
        
        sb.append("Modificación:     Se asigna B[0] = 99;\n");
        sb.append(String.format("Estado posterior: A = %-12s | B = %s\n", arrayToString(arrayA), arrayToString(arrayB)));
        
        // Validación de identidad de punteros de memoria
        boolean mismoObjeto = (arrayA == arrayB);
        sb.append(String.format("¿Apuntan al mismo objeto en la Heap? (arrayA == arrayB) -> %B\n", mismoObjeto));
        sb.append("----------------------------------------------------------------------\n\n");

        // =========================================================================
        // FASE 2: IMPLEMENTACIÓN DE COPIA AISLADA (Independiente)
        // =========================================================================
        int[] arrayC = {1, 2, 3};
        
        // Requisito: Implementar copia profunda/aislada usando System.arraycopy()
        int[] arrayD = new int[arrayC.length];
        System.arraycopy(arrayC, 0, arrayD, 0, arrayC.length);
        
        sb.append("=== FASE 2: IMPLEMENTACIÓN DE COPIA AISLADA INDEPENDIENTE ===\n");
        sb.append(String.format("Estado inicial:   C = %-12s | D = %s\n", arrayToString(arrayC), arrayToString(arrayD)));
        
        // Modificación del elemento en el nuevo objeto clonado
        arrayD[0] = 99;
        
        sb.append("Modificación:     Se asigna D[0] = 99;\n");
        sb.append(String.format("Estado posterior: C = %-12s | D = %s\n", arrayToString(arrayC), arrayToString(arrayD)));
        
        // Validación de identidad de punteros de memoria
        boolean objetosDistintos = (arrayC != arrayD);
        sb.append(String.format("¿Son objetos totalmente aislados en la Heap? (arrayC != arrayD) -> %B\n", objetosDistintos));
        sb.append("----------------------------------------------------------------------\n\n");

        // =========================================================================
        // EXPLICACIÓN DE LA MEMORIA HEAP (Pista Pedagógica)
        // =========================================================================
        sb.append("=== COMENTARIOS SOBRE EL COMPORTAMIENTO DE LA MEMORIA HEAP ===\n");
        sb.append("1. ALIASING: En Java, las variables de tipo array guardan una DIRECCIÓN de memoria.\n");
        sb.append("   Al hacer 'B = A', no se duplican los datos; ambas variables apuntan al MISMO objeto\n");
        sb.append("   alojado en la Heap. Cualquier cambio en B altera colateralmente a A.\n\n");
        sb.append("2. COPIA INDEPENDIENTE: 'System.arraycopy()' reserva un nuevo bloque físico de memoria\n");
        sb.append("   en la Heap. Al hacer 'D[0] = 99', la estructura C permanece intacta porque las\n");
        sb.append("   referencias que manejan las variables son completamente distintas.");

        txtResultado.setText(sb.toString());
    }

    /**
     * Convierte un array de enteros en un formato de texto legible [x, y, z]
     */
    private String arrayToString(int[] arr) {
        return "[" + stringJoin(", ", arr) + "]";
    }

    /**
     * Equivalente manual de simulación de string join para evitar incompatibilidades 
     */
    private String stringJoin(String delimiter, int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // Inicializar la interfaz gráfica de forma segura en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
