package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewtonRaphsonSistema {
    private double x0;
    private double y0;
    private String f1;
    private String f2;
    private double er;
    private int maximoIteraciones;
}
