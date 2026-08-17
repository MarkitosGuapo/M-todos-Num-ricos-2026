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
public class NewtonInterpolacionSolucion {
    private List<NewtonInterpolacionRespuesta> coeficientes;
    private String polinomio;
    private double yEstimado;
}
