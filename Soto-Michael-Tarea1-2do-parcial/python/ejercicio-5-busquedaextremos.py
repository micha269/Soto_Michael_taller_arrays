import tkinter as tk
from tkinter import messagebox
import random

def extremos_con_indices(arr):
    """
    Busca el máximo y mínimo con sus respectivos índices en una sola pasada O(N).
    No utiliza funciones nativas como max(), min() ni arr.index().
    """
    if not arr:
        return None

    # Inicialización con el primer elemento
    nota_max = arr[0]
    nota_min = arr[0]
    indices_max = [0]
    indices_min = [0]

    # Una sola pasada por el array (desde el segundo elemento)
    for i in range(1, len(arr)):
        nota_actual = arr[i]

        # Evaluación del Máximo
        if nota_actual > nota_max:
            nota_max = nota_actual
            indices_max = [i]  # Reinicia la lista con el nuevo índice
        elif nota_actual == nota_max:
            indices_max.append(i)  # Agrega en caso de empate

        # Evaluación del Mínimo
        if nota_actual < nota_min:
            nota_min = nota_actual
            indices_min = [i]  # Reinicia la lista con el nuevo índice
        elif nota_actual == nota_min:
            indices_min.append(i)  # Agrega en caso de empate

    return nota_max, indices_max, nota_min, indices_min

# --- Funciones de la Interfaz Gráfica ---

def procesar_calculo():
    try:
        # Obtener el texto ingresado por teclado y convertirlo a una lista de enteros
        texto_usuario = entry_datos.get()
        if not texto_usuario.strip():
            raise ValueError("El campo de texto está vacío.")
        
        # Divide por comas y elimina espacios vacíos
        lista_notas = [int(x.strip()) for x in texto_usuario.split(",") if x.strip() != ""]
        
        if not lista_notas:
            raise ValueError("No se encontraron números válidos.")
            
        ejecutar_analisis(lista_notas)
        
    except ValueError as e:
        messagebox.showerror("Error de Entrada", "Por favor ingresa números enteros separados por comas.\nEjemplo: 85, 92, 78, 95, 95, 88")

def generar_aleatorios():
    # Genera entre 6 y 10 calificaciones aleatorias para la prueba con datos
    tamano = random.randint(6, 10)
    # Rango de calificaciones de 50 a 100
    notas_aleatorias = [random.randint(50, 100) for _ in range(tamano)]
    
    # Insertar en la caja de texto
    entry_datos.delete(0, tk.END)
    entry_datos.insert(0, ", ".join(map(str, notas_aleatorias)))
    
    ejecutar_analisis(notas_aleatorias)

def ejecutar_analisis(lista_notas):
    # Invocar la función con lógica O(N)
    nota_max, ind_max, nota_min, ind_min = extremos_con_indices(lista_notas)
    
    # Actualizar la interfaz con los resultados
    lbl_original_val.config(text=str(lista_notas))
    lbl_max_val.config(text=f"{nota_max}  (Posiciones / Índices: {ind_max})")
    lbl_min_val.config(text=f"{nota_min}  (Posiciones / Índices: {ind_min})")

# --- Construcción de la Ventana (Tkinter) ---
ventana = tk.Tk()
ventana.title("Búsqueda de Extremos con Índices Múltiples")
ventana.geometry("600x380")
ventana.configure(bg="#f1f5f9")

# Título Principal
tk.Label(ventana, text="Análisis del Array: Máximos y Mínimos con Empates", font=("Arial", 12, "bold"), bg="#f1f5f9", fg="#0f172a").pack(pady=12)

# Contenedor de entrada por teclado
frame_input = tk.LabelFrame(ventana, text=" Entrada de Calificaciones ", font=("Arial", 10, "bold"), bg="#ffffff", fg="#475569", padx=15, pady=10)
frame_input.pack(fill="x", padx=20, pady=5)

tk.Label(frame_input, text="Notas (separadas por comas):", font=("Arial", 10), bg="#ffffff").pack(anchor="w")
entry_datos = tk.Entry(frame_input, font=("Arial", 11), width=50)
entry_datos.pack(fill="x", pady=5)
entry_datos.insert(0, "85, 92, 78, 95, 95, 88")  # Valores del enunciado base por defecto

# Botones de Acción
frame_acciones = tk.Frame(ventana, bg="#f1f5f9")
frame_acciones.pack(pady=10)

btn_calcular = tk.Button(frame_acciones, text="Analizar Datos ⚙️", font=("Arial", 10, "bold"), bg="#2563eb", fg="white", bd=0, padx=12, pady=6, command=procesar_calculo, cursor="hand2")
btn_calcular.pack(side="left", padx=10)

btn_random = tk.Button(frame_acciones, text="Datos Aleatorios 🎲", font=("Arial", 10, "bold"), bg="#475569", fg="white", bd=0, padx=12, pady=6, command=generar_aleatorios, cursor="hand2")
btn_random.pack(side="left", padx=10)

# Contenedor de Resultados
frame_res = tk.LabelFrame(ventana, text=" Resultados O(N) ", font=("Arial", 10, "bold"), bg="#ffffff", fg="#475569", padx=15, pady=15)
frame_res.pack(fill="both", expand=True, padx=20, pady=10)

def crear_fila_res(parent, texto, color_fg="#0f172a"):
    row = tk.Frame(parent, bg="#ffffff")
    row.pack(fill="x", pady=4)
    tk.Label(row, text=texto, font=("Arial", 10, "bold"), bg="#ffffff", fg="#64748b", anchor="w", width=18).pack(side="left")
    val = tk.Label(row, text="-", font=("Arial", 10), bg="#ffffff", fg=color_fg, anchor="w")
    val.pack(side="left", fill="x", expand=True)
    return val

lbl_original_val = crear_fila_res(frame_res, "Array Evaluado:")
lbl_max_val = crear_fila_res(frame_res, "Nota Máxima:", "#dc2626")
lbl_min_val = crear_fila_res(frame_res, "Nota Mínima:", "#2563eb")

# Ejecutar el análisis inicial con los datos del enunciado
procesar_calculo()

ventana.mainloop()
