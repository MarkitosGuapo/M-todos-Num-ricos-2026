package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GaussJordan {
    private int n;
    // Capacidad ampliada a 5x5: el módulo de Sistemas solo expone hasta 4x4 en su formulario,
    // pero Regresión Polinomial (módulo de Ajuste de Curvas) reutiliza este servicio con n=5
    // (grado 4 => 5 coeficientes a0..a4).
    private double[][] matriz = new double[5][5];
    private double[] vectorB = new double[5];
}
