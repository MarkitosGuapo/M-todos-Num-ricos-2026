package itses.edu.mx.marg.metodosnumericos.dto.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IntegracionMultipleRespuesta {
    private int j;
    private double yj;
    private double integralParcialX;
}
