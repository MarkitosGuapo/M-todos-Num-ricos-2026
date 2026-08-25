package itses.edu.mx.marg.metodosnumericos.dto.derivacion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Derivacion {
    private String fx;
    private double x;
    private double h;
}
