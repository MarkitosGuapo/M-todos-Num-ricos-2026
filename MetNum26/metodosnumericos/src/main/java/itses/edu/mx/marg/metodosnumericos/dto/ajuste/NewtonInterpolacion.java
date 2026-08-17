package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewtonInterpolacion {
    private int n;
    private double[] vectorX = new double[5];
    private double[] vectorY = new double[5];
    private double xEvaluar;
}
