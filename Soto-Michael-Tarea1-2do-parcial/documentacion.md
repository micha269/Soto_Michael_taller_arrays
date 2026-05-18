# Documentación Técnica: Análisis de Complejidad y Diseño

## 📌 Decisiones de Diseño por Lenguaje

1. **Python (Ecosistema GUI y Análisis)**: Se seleccionó `Tkinter` para interfaces rápidas y seguras. Se integró `Matplotlib` para transformar arrays en curvas visuales de dispersión térmica, mapeando máximos y mínimos sin usar funciones del lenguaje.
2. **PHP (Paradigma Imperativo Web)**: Al carecer de GUIs nativas de escritorio, se optó por un diseño web responsivo acoplado a un archivo `style.css` puro y local. Se aplicó tipado estricto `(float)` para blindar la aritmética frente al tipado débil innato de PHP.
3. **C# (Evolución de Sintaxis)**: Se implementaron ventanas nativas mediante .NET Windows Forms (`WinExe`). Se aprovechó el *Pattern Matching* relacional (`case >= X and <= Y`) de C# 9+ para optimizar la legibilidad de categorización de rangos frente a estructuras redundantes.
4. **Java (Robustez de Memoria)**: Se utilizó `Java Swing` con el hilo seguro `SwingUtilities.invokeLater`. Se diseñaron algoritmos con manejo estricto de desbordamientos de arreglos estáticos, forzando y capturando la excepción `ArrayIndexOutOfBoundsException`.

---

## 📈 Tabla Analítica de Complejidad Algorítmica


| Ejercicio | Lenguaje | Operación Núcleo | Complejidad Temporal | Complejidad Espacial | Justificación Técnica |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **E1** | Python | Análisis Térmico | $O(N)$ | $O(1)$ | Una sola pasada sobre las temperaturas sin re-filtrar datos. |
| **E2/4** | Java/PHP| Clasificación de Rangos| $O(N)$ | $O(N)$ | Evaluación lineal contigua asignando categorías a un nuevo array. |
| **E3** | C# | Redimensión Manual | $O(N)$ | $O(N)$ | La copia física de elementos mediante `Array.Copy` genera costo lineal. |
| **E5** | Python | Extremos con Empates | $O(N)$ | $O(N)$ | Rastreo de índices máximos/mínimos duplicados en una sola pasada. |
| **E6** | Java | Aliasing vs Copia | $O(1)$ v $O(N)$ | $O(1)$ v $O(N)$ | El Aliasing solo copia punteros; la copia profunda duplica memoria Heap. |
| **E7** | C# | Histograma Pattern | $O(N)$ | $O(1)$ | Conteo de categorías mediante un solo recorrido secuencial. |
| **E8** | PHP | Conjuntos Manuales | $O(N \cdot M)$ | $O(N + M)$ | Ciclos anidados para verificar existencia sin usar funciones nativas. |
| **E9** | Java | Inserción Desplazada | $O(N)$ | $O(N)$ | Desplazamiento iterativo inverso de elementos para abrir espacio en memoria. |

---

## ⚠️ Desafíos Encontrados y Soluciones

1. **Gestión de Excepciones en Inserciones**: En el Ejercicio 9, el reto consistió en simular un arreglo estático con capacidad límite variable. Se solucionó validando manualmente los punteros y reasignando dinámicamente un espacio físico de tamaño `N+1` únicamente cuando el arreglo se encuentra totalmente lleno.
2. **Incompatibilidad de Fuentes en GUI**: El renderizado de iconos gestores o emojis provocaba caracteres nulos (``) en sistemas operativos Windows sin soporte UTF-8 nativo en Swing. Se solucionó depurando las cadenas de texto a fuentes tipográficas estándar del sistema (`Font.BOLD`, `Arial`).
3. **Overhead en Operaciones de Conjuntos**: Al prohibir `array_unique()`, la búsqueda cuadrática $O(N \cdot M)$ elevó drásticamente el número de comparaciones primitivas. Esto sirvió como base pedagógica para comprender la necesidad latente de implementar estructuras indexadas avanzadas (*HashSets*).
