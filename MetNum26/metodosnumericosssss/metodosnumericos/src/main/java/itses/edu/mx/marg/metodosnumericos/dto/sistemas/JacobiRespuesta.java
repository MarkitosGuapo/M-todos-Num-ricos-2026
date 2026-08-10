package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JacobiRespuesta {
    private int iteracion;
    private double[] valores;
    private double er;
}
