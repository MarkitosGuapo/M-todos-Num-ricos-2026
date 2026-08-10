package itses.edu.mx.marg.metodosnumericos.dto.sistemas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeterminanteRespuesta {
    private int termino;
    private int fila;
    private int columna;
    private double elemento;
    private double menorComplementario;
    private double cofactor;
    private double determinanteParcial;
}
