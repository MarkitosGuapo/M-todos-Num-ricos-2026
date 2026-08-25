package itses.edu.mx.marg.metodosnumericos.dto.integracion;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IntegracionMultipleSolucion {
    private List<IntegracionMultipleRespuesta> pasos;
    private double integralFinal;
}
