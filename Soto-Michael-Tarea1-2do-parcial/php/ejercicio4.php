<?php
// Valores iniciales por defecto según el enunciado
$inputPrecios = "45.50, 120.00, 89.90, 210.00, 30.00";

$preciosOriginales = [];
$preciosFinales = [];
$descuentosAplicados = [];

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $inputPrecios = $_POST['precios'] ?? '';
}

// Transformar la entrada de texto por teclado en un array de cadenas
$rawArray = array_filter(explode(',', $inputPrecios), 'strlen');

// Lógica Imperativa con bucle foreach y conversión forzada (float)
foreach ($rawArray as $item) {
    // Fuerza conversión para evitar comportamiento débilmente tipado de PHP
    $precioOriginal = (float)trim($item);
    
    // Evaluar rango de precio para el descuento
    if ($precioOriginal >= 100.0) {
        $porcentaje = 0.15; // 15%
    } else {
        $porcentaje = 0.05; // 5%
    }
    
    // Cálculos financieros con precisión flotante
    $montoDescuento = $precioOriginal * $porcentaje;
    $precioFinal = $precioOriginal - $montoDescuento;
    
    // Guardar resultados en listas/arrays paralelos
    $preciosOriginales[] = $precioOriginal;
    $descuentosAplicados[] = $porcentaje * 100;
    $preciosFinales[] = $precioFinal;
}
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ejercicio 4 - Descuentos por Rangos de Precio</title>
    <!-- Enlace al archivo CSS local compartido -->
    <link rel="stylesheet" href="style.css">
    <style>
        /* Estilos específicos adicionales para la visualización en tabla */
        .tabla-precios {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            font-size: 0.9rem;
        }
        .tabla-precios th, .tabla-precios td {
            padding: 10px;
            text-align: right;
            border-bottom: 1px solid var(--border-color);
        }
        .tabla-precios th {
            color: var(--text-muted);
            font-weight: 600;
            background-color: #f8fafc;
        }
        .tabla-precios td.font-mono {
            font-family: monospace;
        }
        .text-left { text-align: left !important; }
        .text-danger { color: #dc2626; font-weight: 600; }
        .text-success { color: var(--success); font-weight: 700; }
    </style>
</head>
<body>

    <div class="container">
        <h1>🏷️ Descuentos por Rangos</h1>
        <div class="subtitle">Transformación Masiva con Tipado Forzado (float)</div>

        <!-- Formulario para ingreso de datos por teclado -->
        <form method="POST" action="">
            <div>
                <label>Precios de productos (separados por comas):</label>
                <input type="text" name="precios" value="<?php echo htmlspecialchars($inputPrecios); ?>" required>
            </div>
            <button type="submit">Calcular Descuentos Masivos ⚙️</button>
        </form>

        <!-- Panel de Resultados Visuales integrado al CSS global -->
        <div class="results-panel">
            <h2>📋 Tabla de Precios Finales</h2>
            
            <table class="tabla-precios">
                <thead>
                    <tr>
                        <th class="text-left"># Item</th>
                        <th>Precio Base</th>
                        <th>Descuento</th>
                        <th>Precio Final</th>
                    </tr>
                </thead>
                <tbody>
                    <?php for ($i = 0; $i < count($preciosOriginales); $i++): ?>
                        <tr>
                            <td class="text-left text-muted"><?php echo ($i + 1); ?></td>
                            <td class="font-mono">$<?php echo number_format($preciosOriginales[$i], 2); ?></td>
                            <td class="<?php echo ($descuentosAplicados[$i] == 15) ? 'text-danger' : ''; ?>">
                                <?php echo $descuentosAplicados[$i]; ?>%
                            </td>
                            <td class="font-mono text-success">$<?php echo number_format($preciosFinales[$i], 2); ?></td>
                        </tr>
                    <?php endfor; ?>
                </tbody>
            </table>

            <div class="meta-footer">
                <span class="badge">Conversión: (float) Imperativo</span>
                <div class="counter-box">
                    <span class="counter-label">Total Productos</span>
                    <span class="counter-num"><?php echo count($preciosOriginales); ?></span>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
