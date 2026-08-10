package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuntoFijoSistemaRespuesta {
    private int iteracion;
    private double xi;
    private double yi;
    private double xiSiguiente;
    private double yiSiguiente;
    private double er;
}
