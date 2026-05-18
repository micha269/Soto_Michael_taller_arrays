<?php
// Valores por defecto del enunciado
$inputA = "10, 20, 30, 40";
$inputB = "30, 40, 50, 60";

$procesado = false;
$comparaciones = 0;
$union = [];
$interseccion = [];
$arrayA = [];
$arrayB = [];

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $inputA = $_POST['arrayA'] ?? '';
    $inputB = $_POST['arrayB'] ?? '';

    // Convertir cadenas de texto ingresadas por teclado a arrays numéricos
    $arrayA = array_map('intval', array_filter(explode(',', $inputA), 'strlen'));
    $arrayB = array_map('intval', array_filter(explode(',', $inputB), 'strlen'));

    $procesado = true;

    // --- 1. OPERACIÓN DE UNIÓN (Manual) ---
    foreach ($arrayA as $valA) {
        $union[] = $valA;
    }

    foreach ($arrayB as $valB) {
        $existe = false;
        foreach ($union as $valU) {
            $comparaciones++; 
            if ($valB === $valU) {
                $existe = true;
                break;
            }
        }
        if (!$existe) {
            $union[] = $valB;
        }
    }

    // --- 2. OPERACIÓN DE INTERSECCIÓN (Manual) ---
    foreach ($arrayA as $valA) {
        foreach ($arrayB as $valB) {
            $comparaciones++; 
            if ($valA === $valB) {
                $interseccion[] = $valA;
                break; 
            }
        }
    }
} else {
    // Carga inicial pasiva con los datos del enunciado
    $arrayA = [10, 20, 30, 40];
    $arrayB = [30, 40, 50, 60];
    $procesado = true;
    
    // Calcular comparaciones iniciales automáticas para la primera vista
    foreach ($arrayB as $valB) {
        foreach ($arrayA as $valA) {
            $comparaciones++;
            if ($valB === $valA) break;
        }
    }
    foreach ($arrayA as $valA) {
        foreach ($arrayB as $valB) {
            $comparaciones++;
            if ($valA === $valB) {
                $interseccion[] = $valA;
                break;
            }
        }
    }
    $union = [10, 20, 30, 40, 50, 60];
}
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ejercicio 8 - Unión e Intersección Manual</title>
    <!-- Vinculación estricta al archivo CSS local -->
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <div class="container">
        <h1>🔄 Operaciones Manuales de Arrays</h1>
        <div class="subtitle">Análisis Algorítmico Avanzado - Complejidad O(n · m)</div>

        <!-- Formulario para ingreso de datos por teclado -->
        <form method="POST" action="">
            <div class="form-group-row">
                <div>
                    <label>Array A (separado por comas):</label>
                    <input type="text" name="arrayA" value="<?php echo htmlspecialchars($inputA); ?>" required>
                </div>
                <div>
                    <label>Array B (separado por comas):</label>
                    <input type="text" name="arrayB" value="<?php echo htmlspecialchars($inputB); ?>" required>
                </div>
            </div>
            
            <button type="submit">Procesar Conjuntos ⚙️</button>
        </form>

        <!-- Panel de Resultados Visuales vinculados al CSS local -->
        <div class="results-panel">
            <h2>📊 Métricas e Impresión</h2>
            
            <div class="data-row">
                <span class="data-label">Array A:</span>
                <span class="data-value">[<?php echo implode(', ', $arrayA); ?>]</span>
            </div>

            <div class="data-row">
                <span class="data-label">Array B:</span>
                <span class="data-value">[<?php echo implode(', ', $arrayB); ?>]</span>
            </div>

            <div class="data-row highlight-union">
                <span class="data-label">Unión ($union):</span>
                <span class="data-value">[<?php echo implode(', ', $union); ?>]</span>
            </div>

            <div class="data-row highlight-intersect">
                <span class="data-label">Intersección ($interseccion):</span>
                <span class="data-value">[<?php echo implode(', ', $interseccion); ?>]</span>
            </div>

            <div class="meta-footer">
                <span class="badge">Pista Pedagógica: O(n · m)</span>
                <div class="counter-box">
                    <span class="counter-label">Comparaciones Totales</span>
                    <span class="counter-num"><?php echo $comparaciones; ?></span>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
