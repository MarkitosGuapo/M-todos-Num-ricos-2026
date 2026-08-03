package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecanteModificada {
    private double x0;
    private String fx;
    private double delta;
    private double er;
    private int maximoIteraciones;
}
