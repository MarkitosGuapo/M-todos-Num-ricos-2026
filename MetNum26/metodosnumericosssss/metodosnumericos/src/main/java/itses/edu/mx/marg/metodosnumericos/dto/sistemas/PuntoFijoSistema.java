package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PuntoFijoSistema {
    private double x0;
    private double y0;
    private String g1;
    private String g2;
    private double er;
    private int maximoIteraciones;
}
