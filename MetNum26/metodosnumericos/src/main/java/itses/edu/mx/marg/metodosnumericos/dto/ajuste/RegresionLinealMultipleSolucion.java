package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegresionLinealMultipleSolucion {
    private double b0;
    private double b1;
    private double b2;
    private double r2;
    private String ecuacion;
}
