package itses.edu.mx.marg.metodosnumericos.dto.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Simpson38Respuesta {
    private int i;
    private double xi;
    private double fxi;
}
