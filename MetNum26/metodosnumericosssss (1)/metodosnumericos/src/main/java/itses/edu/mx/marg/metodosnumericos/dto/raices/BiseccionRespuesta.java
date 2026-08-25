package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BiseccionRespuesta {
    private int iteracion;
    private double xi;
    private double xu;
    private double xr;
    private double fxi;
    private double fxr;
    private double fxi_fxr;
    private double error;
}