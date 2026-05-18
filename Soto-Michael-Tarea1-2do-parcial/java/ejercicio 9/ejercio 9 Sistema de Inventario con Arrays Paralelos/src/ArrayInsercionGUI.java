import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class ArrayInsercionGUI extends JFrame {

    // Componentes de la interfaz
    private JTextField txtValor, txtIndice;
    private JButton btnInsertar, btnReiniciar;
    private JLabel lblEstadoArray, lblResultado;
    
    // Array interno para manejar la lógica
    private int[] miArray;

    public ArrayInsercionGUI() {
        // Configuración de la ventana principal
        setTitle("Ejercicio 9: Inserción con Desplazamiento");
        setSize(550, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        // Inicializar datos del array (Mismo estado inicial que la consola)
        inicializarArray();

        // 1. Panel superior para mostrar el array actual
        lblEstadoArray = new JLabel("", SwingConstants.CENTER);
        lblEstadoArray.setFont(new Font("Arial", Font.BOLD, 16));
        actualizarEtiquetaArray();
        add(lblEstadoArray);

        // 2. Panel de entradas (Valor e Índice)
        JPanel panelEntradas = new JPanel(new FlowLayout());
        panelEntradas.add(new JLabel("Valor:"));
        txtValor = new JTextField(5);
        panelEntradas.add(txtValor);
        
        panelEntradas.add(new JLabel("Índice:"));
        txtIndice = new JTextField(5);
        panelEntradas.add(txtIndice);
        add(panelEntradas);

        // 3. Panel de botones de acción
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnInsertar = new JButton("Insertar");
        btnReiniciar = new JButton("Reiniciar Array");
        panelBotones.add(btnInsertar);
        panelBotones.add(btnReiniciar);
        add(panelBotones);

        // 4. Etiqueta para mensajes y logs de error
        lblResultado = new JLabel("Ingresa datos y presiona Insertar.", SwingConstants.CENTER);
        lblResultado.setForeground(Color.BLUE);
        add(lblResultado);

        // --- Eventos de los Botones ---
        
        // Acción del botón Insertar
        btnInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarInsercion();
            }
        });

        // Acción del botón Reiniciar
        btnReiniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inicializarArray();
                actualizarEtiquetaArray();
                lblResultado.setText("Array reiniciado al estado inicial.");
                lblResultado.setForeground(Color.BLUE);
                txtValor.setText("");
                txtIndice.setText("");
            }
        });
    }

    // Lógica para inicializar o restaurar el array
    private void inicializarArray() {
        miArray = new int[]{10, 20, 30, 0, 0};
    }

    // Actualiza la visualización del array en la interfaz
    private void actualizarEtiquetaArray() {
        lblEstadoArray.setText("Array: " + Arrays.toString(miArray) + " | Tamaño: " + miArray.length);
    }

    // Método que conecta la interfaz gráfica con la lógica de inserción
    private void ejecutarInsercion() {
        try {
            // Validar que los campos no estén vacíos
            if (txtValor.getText().isEmpty() || txtIndice.getText().isEmpty()) {
                throw new IllegalArgumentException("Campos vacíos");
            }

            int valor = Integer.parseInt(txtValor.getText().trim());
            int indice = Integer.parseInt(txtIndice.getText().trim());

            // LÓGICA REQUERIDA POR EL EJERCICIO
            
            // Validar índice fuera de rango de forma manual (para lanzar la excepción solicitada)
            if (indice < 0 || indice > miArray.length) {
                throw new ArrayIndexOutOfBoundsException("Índice " + indice + " fuera de rango para tamaño " + miArray.length);
            }

            // Comprobar si está lleno (si el último elemento no es cero)
            boolean lleno = miArray[miArray.length - 1] != 0;

            if (lleno) {
                // Redimensionar: crear nuevo array tamaño + 1 y copiar
                int[] nuevoArray = new int[miArray.length + 1];
                for (int i = 0; i < miArray.length; i++) {
                    nuevoArray[i] = miArray[i];
                }
                miArray = nuevoArray;
                lblResultado.setText("¡Array lleno! Capacidad aumentada automáticamente.");
                lblResultado.setForeground(new Color(139, 69, 19)); // Color marrón pedagógico
            } else {
                lblResultado.setText("Inserción exitosa con desplazamiento O(N).");
                lblResultado.setForeground(new Color(0, 128, 0)); // Verde éxito
            }

            // Desplazamiento de elementos hacia la derecha
            for (int i = miArray.length - 1; i > indice; i--) {
                miArray[i] = miArray[i - 1];
            }
            
            // Insertar el valor
            miArray[indice] = valor;

            // Actualizar la interfaz gráfica
            actualizarEtiquetaArray();

        } catch (NumberFormatException ex) {
            lblResultado.setText("Error: Por favor ingresa solo números enteros.");
            lblResultado.setForeground(Color.RED);
        } catch (IllegalArgumentException ex) {
            lblResultado.setText("Error: Debes rellenar ambos campos.");
            lblResultado.setForeground(Color.RED);
        } catch (ArrayIndexOutOfBoundsException ex) {
            // Captura solicitada por el requisito del ejercicio
            lblResultado.setText("Excepción: " + ex.getMessage());
            lblResultado.setForeground(Color.RED);
        }
    }

    // Método principal para ejecutar la aplicación de VS Code
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ArrayInsercionGUI().setVisible(true);
            }
        });
    }
}
