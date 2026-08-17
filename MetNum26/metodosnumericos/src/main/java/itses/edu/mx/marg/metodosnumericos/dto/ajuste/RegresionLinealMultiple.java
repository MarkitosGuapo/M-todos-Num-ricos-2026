package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegresionLinealMultiple {
    private int n;
    private double[] vectorX1 = new double[10];
    private double[] vectorX2 = new double[10];
    private double[] vectorY = new double[10];
}
