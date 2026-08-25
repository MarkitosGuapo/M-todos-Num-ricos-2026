package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SecanteModificadaRespuesta {
    private int iteracion;
    private double xi;
    private double fxi;
    private double xiPerturbado;
    private double fxiPerturbado;
    private double xiSiguiente;
    private double er;
}
