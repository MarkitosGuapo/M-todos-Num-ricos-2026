package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegresionPolinomialSolucion {
    private double[] coeficientes;
    private double r2;
    private String ecuacion;
}
