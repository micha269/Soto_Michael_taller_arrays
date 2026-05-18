using System;
using System.Drawing;
using System.Windows.Forms;

namespace Ejercicio3Redimension
{
    static class Program
    {
        [STAThread]
        static void Main()
        {
            Application.SetHighDpiMode(HighDpiMode.SystemAware);
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            Application.Run(new FormPrincipal());
        }
    }

    public class FormPrincipal : Form
    {
        private Label lblTitulo, lblOriginal, lblNuevo, lblLog;
        private TextBox txtNuevosValores;
        private Button btnProcesar;
        private Panel panelControl;

        private int[] arrayOriginal = new int[] { 10, 20, 30, 40, 50 };

        public FormPrincipal()
        {
            this.Text = "Redimensión Manual de Arrays O(N)";
            this.Size = new Size(550, 420);
            this.StartPosition = FormStartPosition.CenterScreen;

            this.FormBorderStyle = FormBorderStyle.FixedSingle;
            this.MaximizeBox = false;
            this.BackColor = Color.FromArgb(248, 250, 252);

            lblTitulo = new Label() {
                Text = "Redimensión Estática vs Dinámica",
                Font = new Font("Arial", 14, FontStyle.Bold),
                ForeColor = Color.FromArgb(15, 23, 42),
                Location = new Point(20, 15),
                Size = new Size(500, 30),
                TextAlign = ContentAlignment.TopCenter
            };

            panelControl = new Panel() {
                Location = new Point(25, 60),
                Size = new Size(480, 140),
                BackColor = Color.White,
                BorderStyle = BorderStyle.FixedSingle
            };

            lblOriginal = new Label() {
                Text = $"Array Original (Longitud {arrayOriginal.Length}):  [" + string.Join(", ", arrayOriginal) + "]",
                Font = new Font("Arial", 10, FontStyle.Regular),
                Location = new Point(15, 20),
                Size = new Size(450, 25)
            };

            Label lblInputPrompt = new Label() {
                Text = "Valores a insertar en pos 5, 6 y 7 (separados por comas):",
                Font = new Font("Arial", 9, FontStyle.Bold),
                ForeColor = Color.FromArgb(100, 116, 139),
                Location = new Point(15, 55),
                Size = new Size(450, 20)
            };

            txtNuevosValores = new TextBox() {
                Text = "60, 70, 80",
                Font = new Font("Consolas", 11),
                Location = new Point(15, 80),
                Size = new Size(440, 25),
                TextAlign = HorizontalAlignment.Center
            };

            panelControl.Controls.Add(lblOriginal);
            panelControl.Controls.Add(lblInputPrompt);
            panelControl.Controls.Add(txtNuevosValores);

            btnProcesar = new Button() {
                Text = "Ejecutar Redimensión Manual ⚙️",
                Font = new Font("Arial", 10, FontStyle.Bold),
                BackColor = Color.FromArgb(79, 70, 229),
                ForeColor = Color.White,
                FlatStyle = FlatStyle.Flat,
                Location = new Point(25, 215),
                Size = new Size(480, 40),
                Cursor = Cursors.Hand
            };
            btnProcesar.FlatAppearance.BorderSize = 0;
            btnProcesar.Click += BtnProcesar_Click;

            lblNuevo = new Label() {
                Text = "Array Redimensionado:  -",
                Font = new Font("Arial", 10, FontStyle.Bold),
                ForeColor = Color.FromArgb(5, 150, 105),
                Location = new Point(25, 275),
                Size = new Size(480, 25)
            };

            lblLog = new Label() {
                Text = "Costo de operación: Esperando ejecución...",
                Font = new Font("Consolas", 9, FontStyle.Italic),
                ForeColor = Color.FromArgb(217, 119, 6),
                Location = new Point(25, 310),
                Size = new Size(480, 40)
            };

            this.Controls.Add(lblTitulo);
            this.Controls.Add(panelControl);
            this.Controls.Add(btnProcesar);
            this.Controls.Add(lblNuevo);
            this.Controls.Add(lblLog);
        }

        private void BtnProcesar_Click(object? sender, EventArgs e)
        {
            try
            {
                string[] partes = txtNuevosValores.Text.Split(',');
                if (partes.Length != 3)
                    throw new Exception("Debes ingresar exactamente 3 números enteros.");

                int val5 = int.Parse(partes[0].Trim());
                int val6 = int.Parse(partes[1].Trim());
                int val7 = int.Parse(partes[2].Trim());

                int nuevaCapacidad = 8;
                int[] arrayRedimensionado = RedimensionarArray(arrayOriginal, nuevaCapacidad);

                arrayRedimensionado[5] = val5;
                arrayRedimensionado[6] = val6;
                arrayRedimensionado[7] = val7;

                lblNuevo.Text = $"Array Final (Longitud {arrayRedimensionado.Length}):  [" + string.Join(", ", arrayRedimensionado) + "]";
                lblLog.Text = $"[LOG] Overhead O(N): Se creó un nuevo bloque de memoria contiguo y se copiaron {arrayOriginal.Length} elementos viejos con Array.Copy.";
            }
            catch (Exception ex)
            {
                MessageBox.Show($"Error en los datos ingresados:\n{ex.Message}", "Error de Entrada", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        public static int[] RedimensionarArray(int[] origen, int nuevaCapacidad)
        {
            int[] nuevoArray = new int[nuevaCapacidad];
            Array.Copy(origen, nuevoArray, origen.Length);
            return nuevoArray;
        }
    }
}
