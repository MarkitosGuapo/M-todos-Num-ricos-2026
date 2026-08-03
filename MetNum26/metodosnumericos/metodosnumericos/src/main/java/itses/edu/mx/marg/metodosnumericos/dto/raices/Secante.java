package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Secante {
    private double x0;
    private double x1;
    private String fx;
    private double er;
    private int maximoIteraciones;
}
