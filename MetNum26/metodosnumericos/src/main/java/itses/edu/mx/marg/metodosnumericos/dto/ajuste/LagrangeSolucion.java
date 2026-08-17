package itses.edu.mx.marg.metodosnumericos.dto.ajuste;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LagrangeSolucion {
    private List<LagrangeRespuesta> terminos;
    private double yEstimado;
}
