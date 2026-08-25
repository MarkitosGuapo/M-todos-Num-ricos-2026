package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EliminacionGaussiana {
    private int n;
    private double[][] matriz = new double[4][4];
    private double[] vectorB = new double[4];
}
