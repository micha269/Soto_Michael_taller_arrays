using System;
using System.Drawing;
using System.Windows.Forms;

namespace Ejercicio7PatternMatching
{
    static class Program
    {
        [STAThread]
        static void Main()
        {
            Application.SetHighDpiMode(HighDpiMode.SystemAware);
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            Application.Run(new FormHistograma());
        }
    }

    public class FormHistograma : Form
    {
        private Label lblTitulo, lblPrompt, lblResultado;
        private TextBox txtNotas;
        private Button btnProcesar;
        private Panel panelEntrada;

        public FormHistograma()
        {
            // Configuración del contenedor gráfico principal
            this.Text = "Clasificador de Rangos con Pattern Matching";
            this.Size = new Size(580, 440);
            this.StartPosition = FormStartPosition.CenterScreen;
            this.FormBorderStyle = FormBorderStyle.FixedSingle;
            this.MaximizeBox = false;
            this.BackColor = Color.FromArgb(248, 250, 252); // Gris azulado claro #f8fafc

            // Título Principal
            lblTitulo = new Label() {
                Text = "Histograma de Calificaciones (C# 9+)",
                Font = new Font("Arial", 14, FontStyle.Bold),
                ForeColor = Color.FromArgb(15, 23, 42),
                Location = new Point(20, 15),
                Size = new Size(520, 30),
                TextAlign = ContentAlignment.TopCenter
            };

            // Panel de Control para la entrada por teclado
            panelEntrada = new Panel() {
                Location = new Point(25, 60),
                Size = new Size(510, 110),
                BackColor = Color.White,
                BorderStyle = BorderStyle.FixedSingle
            };

            lblPrompt = new Label() {
                Text = "Introduce las notas (separadas por comas entre 0 y 10):",
                Font = new Font("Arial", 9, FontStyle.Bold),
                ForeColor = Color.FromArgb(100, 116, 139),
                Location = new Point(15, 15),
                Size = new Size(480, 20)
            };

            txtNotas = new TextBox() {
                Text = "3, 7, 5, 9, 2, 8, 6, 4", // Valores del enunciado base
                Font = new Font("Consolas", 11),
                Location = new Point(15, 45),
                Size = new Size(475, 25),
                TextAlign = HorizontalAlignment.Center
            };

            panelEntrada.Controls.Add(lblPrompt);
            panelEntrada.Controls.Add(txtNotas);

            // Botón ejecutor
            btnProcesar = new Button() {
                Text = "Generar Histograma 📊",
                Font = new Font("Arial", 10, FontStyle.Bold),
                BackColor = Color.FromArgb(79, 70, 229), // Índigo
                ForeColor = Color.White,
                FlatStyle = FlatStyle.Flat,
                Location = new Point(25, 185),
                Size = new Size(510, 40),
                Cursor = Cursors.Hand
            };
            btnProcesar.FlatAppearance.BorderSize = 0;
            btnProcesar.Click += BtnProcesar_Click;

            // Bloque de salida para el Histograma
            lblResultado = new Label() {
                Text = "Presiona el botón para procesar las métricas...",
                Font = new Font("Consolas", 11, FontStyle.Bold),
                ForeColor = Color.FromArgb(51, 65, 85),
                BackColor = Color.FromArgb(241, 245, 249),
                Location = new Point(25, 240),
                Size = new Size(510, 140),
                Padding = new Padding(15),
                BorderStyle = BorderStyle.FixedSingle
            };

            // Inyectar elementos a la ventana
            this.Controls.Add(lblTitulo);
            this.Controls.Add(panelEntrada);
            this.Controls.Add(btnProcesar);
            this.Controls.Add(lblResultado);

            // Carga inicial automatizada
            ProcesarYClasificar();
        }

        private void BtnProcesar_Click(object? sender, EventArgs e)
        {
            ProcesarYClasificar();
        }

        private void ProcesarYClasificar()
        {
            try
            {
                // Procesar e interpretar la entrada de datos por teclado
                string[] segmentos = txtNotas.Text.Split(',');
                int[] notas = new int[segmentos.Length];

                for (int i = 0; i < segmentos.Length; i++)
                {
                    int nota = int.Parse(segmentos[i].Trim());
                    if (nota < 0 || nota > 10)
                        throw new ArgumentOutOfRangeException("Las notas deben estar estrictamente entre 0 y 10.");
                    
                    notas[i] = nota;
                }

                // Invocar método algorítmico
                string histogramaTexto = ContarPorRangos(notas);
                lblResultado.Text = histogramaTexto;
            }
            catch (Exception ex)
            {
                MessageBox.Show($"Error en los datos:\n{ex.Message}", "Validación Fallida", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        /// <summary>
        /// Clasifica un array de notas usando Switch Pattern Matching (C# 9+)
        /// Genera una salida estructurada tipo histograma de texto.
        /// </summary>
        public static string ContarPorRangos(int[] notas)
        {
            int rango0_4 = 0;
            int rango5_6 = 0;
            int rango7_8 = 0;
            int rango9_10 = 0;

            // Bucle foreach obligatorio por requisitos
            foreach (int nota in notas)
            {
                // Implementación de Switch moderno con patrones de rango relacionales
                switch (nota)
                {
                    case >= 0 and <= 4:
                        rango0_4++;
                        break;
                    case >= 5 and <= 6:
                        rango5_6++;
                        break;
                    case >= 7 and <= 8:
                        rango7_8++;
                        break;
                    case >= 9 and <= 10:
                        rango9_10++;
                        break;
                }
            }

            // Generación visual del histograma usando barras simples de caracteres
            string res = "RESULTADO DEL HISTOGRAMA:\n";
            res += $"[0-4]  ({rango0_4}) : {new string('■', rango0_4)}\n";
            res += $"[5-6]  ({rango5_6}) : {new string('■', rango5_6)}\n";
            res += $"[7-8]  ({rango7_8}) : {new string('■', rango7_8)}\n";
            res += $"[9-10] ({rango9_10}) : {new string('■', rango9_10)}";

            return res;
        }
    }
}
