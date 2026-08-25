package itses.edu.mx.marg.metodosnumericos.dto.integracion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IntegracionMultiple {
    private String fxy;
    private double ax;
    private double bx;
    private double ay;
    private double by;
    private int nx;
    private int ny;
}
