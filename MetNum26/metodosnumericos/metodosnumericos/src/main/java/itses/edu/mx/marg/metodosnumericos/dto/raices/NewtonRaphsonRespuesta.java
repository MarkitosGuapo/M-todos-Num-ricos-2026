package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewtonRaphsonRespuesta {
    private int iteracion;
    private double xi;
    private double fxi;
    private double fxiPrima;
    private double xiSiguiente;
    private double er;
}
