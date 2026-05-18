import tkinter as tk
from tkinter import messagebox
import matplotlib.pyplot as plt

# Lista de meses para las etiquetas
MESES = ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul', 'Ago', 'Sep', 'Oct', 'Nov', 'Dic']

def calcular_estadisticas():
    temperaturas = []
    
    # 1. Extracción y validación de datos ingresados por teclado
    try:
        for i in range(12):
            valor = entries[i].get()
            if not valor.strip():
                raise ValueError(f"Falta ingresar el valor para {MESES[i]}.")
            temperaturas.append(int(valor)) # Convierte a entero según el enunciado
    except ValueError as e:
        messagebox.showerror("Error de Entrada", f"Por favor ingresa solo números enteros válidos.\nDetalle: {e}")
        return

    # 2. Algoritmo O(N) en una sola pasada (Sin funciones nativas sum, max, min)
    suma_total = temperaturas[0]
    max_calido = temperaturas[0]
    min_frio = temperaturas[0]
    mes_max = MESES[0]
    mes_min = MESES[0]

    for i in range(1, len(temperaturas)):
        temp_actual = temperaturas[i]
        suma_total += temp_actual
        
        if temp_actual > max_calido:
            max_calido = temp_actual
            mes_max = MESES[i]
            
        if temp_actual < min_frio:
            min_frio = temp_actual
            mes_min = MESES[i]

    promedio_anual = suma_total / len(temperaturas)
    diferencia_termica = max_calido - min_frio

    # 3. Mostrar resultados en las etiquetas de la interfaz
    lbl_suma_val.config(text=f"{suma_total:.2f} °C")
    lbl_prom_val.config(text=f"{promedio_anual:.2f} °C")
    lbl_max_val.config(text=f"{max_calido:.2f} °C ({mes_max})")
    lbl_min_val.config(text=f"{min_frio:.2f} °C ({mes_min})")
    lbl_dif_val.config(text=f"{diferencia_termica:.2f} °C")

    # 4. Habilitar botón de gráfica y guardar datos para usar en ella
    btn_grafica.config(state="normal", command=lambda: mostrar_grafica(temperaturas, promedio_anual, max_calido, min_frio, mes_max, mes_min))

def mostrar_grafica(temperaturas, promedio, max_c, min_f, mes_max, mes_min):
    plt.figure(figsize=(8, 4))
    plt.plot(MESES, temperaturas, marker='o', color='teal', linewidth=2, label='Temp. Mensual')
    plt.axhline(y=promedio, color='orange', linestyle='--', label=f'Promedio Anual ({promedio:.2f}°C)')
    
    # Destacar puntos críticos calculados
    plt.scatter([mes_max], [max_c], color='red', s=100, zorder=5, label=f'Máx Cálido ({max_c}°C)')
    plt.scatter([mes_min], [min_f], color='blue', s=100, zorder=5, label=f'Mín Frío ({min_f}°C)')
    
    plt.title('Evolución de Temperaturas Mensuales Ingresadas', fontsize=12)
    plt.xlabel('Meses')
    plt.ylabel('Temperatura (°C)')
    plt.grid(True, linestyle=':', alpha=0.6)
    plt.legend(loc='upper right')
    plt.show()

# --- Construcción de la GUI con Tkinter ---
ventana = tk.Tk()
ventana.title("Analizador de Temperaturas O(N)")
ventana.geometry("650x420")
ventana.configure(bg="#f8fafc")

# Título Principal
tk.Label(ventana, text="Análisis Estadístico de Temperaturas", font=("Arial", 14, "bold"), bg="#f8fafc", fg="#1e293b").pack(pady=10)

# Contenedor Principal (Grid para entradas y resultados)
main_frame = tk.Frame(ventana, bg="#f8fafc")
main_frame.pack(padx=20, pady=5, fill="both", expand=True)

# Sección Izquierda: Entradas de teclado
frame_entradas = tk.LabelFrame(main_frame, text=" Ingresar Datos (Enteros) ", font=("Arial", 10, "bold"), bg="#ffffff", fg="#475569", padx=10, pady=10)
frame_entradas.pack(side="left", fill="both", expand=True, padx=5)

entries = []
for i in range(12):
    row = i % 6
    col = 0 if i < 6 else 2
    lbl_col = col
    ent_col = col + 1
    
    lbl = tk.Label(frame_entradas, text=f"{MESES[i]}:", font=("Arial", 10), bg="#ffffff", anchor="w", width=5)
    lbl.grid(row=row, column=lbl_col, padx=5, pady=4, sticky="w")
    
    ent = tk.Entry(frame_entradas, font=("Arial", 10), width=6, justify="center")
    ent.grid(row=row, column=ent_col, padx=5, pady=4)
    # Valores por defecto para pruebas rápidas
    ent.insert(0, str([12, 14, 17, 21, 26, 31, 34, 33, 28, 22, 16, 13][i]))
    entries.append(ent)

# Sección Derecha: Resultados
frame_resultados = tk.LabelFrame(main_frame, text=" Métricas Calculadas ", font=("Arial", 10, "bold"), bg="#ffffff", fg="#475569", padx=15, pady=15)
frame_resultados.pack(side="right", fill="both", expand=True, padx=5)

def crear_etiqueta_resultado(parent, texto, color_val="#1e293b"):
    row = tk.Frame(parent, bg="#ffffff")
    row.pack(fill="x", pady=4)
    tk.Label(row, text=texto, font=("Arial", 10), bg="#ffffff", fg="#64748b", anchor="w").pack(side="left")
    val = tk.Label(row, text="-", font=("Arial", 10, "bold"), bg="#ffffff", fg=color_val, anchor="e")
    val.pack(side="right", expand=True, fill="x")
    return val

lbl_suma_val = crear_etiqueta_resultado(frame_resultados, "Suma Total:")
lbl_prom_val = crear_etiqueta_resultado(frame_resultados, "Promedio Anual:", "#d97706")
lbl_max_val = crear_etiqueta_resultado(frame_resultados, "Mes más Cálido:", "#dc2626")
lbl_min_val = crear_etiqueta_resultado(frame_resultados, "Mes más Frío:", "#2563eb")
lbl_dif_val = crear_etiqueta_resultado(frame_resultados, "Diferencia Térmica:")

# Sección Inferior: Botones de Acción
frame_botones = tk.Frame(ventana, bg="#f8fafc")
frame_botones.pack(pady=15)

btn_calcular = tk.Button(frame_botones, text="Calcular Métricas ⚙️", font=("Arial", 10, "bold"), bg="#2563eb", fg="white", bd=0, padx=15, pady=8, command=calcular_estadisticas, cursor="hand2")
btn_calcular.pack(side="left", padx=10)

btn_grafica = tk.Button(frame_botones, text="Ver Gráfico 📊", font=("Arial", 10, "bold"), bg="#0d9488", fg="white", bd=0, padx=15, pady=8, state="disabled", cursor="hand2")
btn_grafica.pack(side="left", padx=10)

ventana.mainloop()
