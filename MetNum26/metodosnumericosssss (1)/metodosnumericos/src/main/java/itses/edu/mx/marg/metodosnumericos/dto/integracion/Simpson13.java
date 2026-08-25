package itses.edu.mx.marg.metodosnumericos.dto.integracion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Simpson13 {
    private String fx;
    private double a;
    private double b;
    private int n;
}
