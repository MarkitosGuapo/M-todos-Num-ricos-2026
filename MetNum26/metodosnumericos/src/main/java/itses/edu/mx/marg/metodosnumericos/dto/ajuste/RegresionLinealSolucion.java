package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegresionLinealSolucion {
    private double sumX;
    private double sumY;
    private double sumXY;
    private double sumX2;
    private double a0;
    private double a1;
    private double r2;
    private String ecuacion;
}
