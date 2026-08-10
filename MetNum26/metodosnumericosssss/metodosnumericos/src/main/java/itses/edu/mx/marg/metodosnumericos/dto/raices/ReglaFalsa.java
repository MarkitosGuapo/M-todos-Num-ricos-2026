package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReglaFalsa {
    private double xl;
    private double xu;
    private String fx;
    private double er;
    private int maximoIteraciones;
}