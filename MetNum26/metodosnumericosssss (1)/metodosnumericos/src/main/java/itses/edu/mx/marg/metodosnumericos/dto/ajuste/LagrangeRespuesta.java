package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LagrangeRespuesta {
    private int termino;
    private double xi;
    private double yi;
    private double li;
    private double contribucion;
    private double yEstimadoParcial;
}
