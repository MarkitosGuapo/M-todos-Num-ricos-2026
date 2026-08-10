package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GaussSeidel {
    private int n;
    private double[][] matriz = new double[4][4];
    private double[] vectorB = new double[4];
    private double[] vectorX0 = new double[4];
    private double er;
    private int maximoIteraciones;
}
