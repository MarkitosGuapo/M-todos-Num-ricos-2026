package itses.edu.mx.marg.metodosnumericos.dto.derivacion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DerivacionRespuesta {
    private int orden;
    private String formula;
    private double valor;
}
