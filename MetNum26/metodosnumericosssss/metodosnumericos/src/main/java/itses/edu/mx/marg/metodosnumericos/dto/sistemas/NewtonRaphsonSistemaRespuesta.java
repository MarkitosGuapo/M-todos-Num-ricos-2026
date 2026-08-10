package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewtonRaphsonSistemaRespuesta {
    private int iteracion;
    private double xi;
    private double yi;
    private double f1i;
    private double f2i;
    private double xiSiguiente;
    private double yiSiguiente;
    private double er;
}
