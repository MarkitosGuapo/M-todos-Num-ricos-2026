package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EliminacionGaussianaSolucion {
    private List<EliminacionGaussianaRespuesta> pasos;
    private double[] solucion;
}
