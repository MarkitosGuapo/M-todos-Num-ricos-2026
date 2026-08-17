package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ILagrangeService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.Lagrange;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.LagrangeRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.LagrangeSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LagrangeServiceImpl implements ILagrangeService {

    @Override
    public LagrangeSolucion resolver(Lagrange request) {

        int n = request.getN();
        if (n < 2 || n > 5) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser entre 2 y 5 (grado máximo 4).");
        }

        double[] x = request.getVectorX();
        double[] y = request.getVectorY();
        validarXsDistintos(x, n);

        double xEvaluar = request.getXEvaluar();

        List<LagrangeRespuesta> terminos = new ArrayList<>();

        // 0: Inicializa yEstimado acumulado en 0
        double yEstimado = 0.0;

        for (int i = 0; i < n; i++) {

            // 1: Calcula el polinomio base Li(xEvaluar)
            double li = 1.0;
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    li *= (xEvaluar - x[j]) / (x[i] - x[j]);
                }
            }

            // 2: Calcula la contribución de este término
            double contribucion = y[i] * li;

            // 3: Acumula yEstimado
            yEstimado += contribucion;

            // 4: Almacena el término
            terminos.add(LagrangeRespuesta.builder()
                    .termino(i + 1)
                    .xi(x[i])
                    .yi(y[i])
                    .li(li)
                    .contribucion(contribucion)
                    .yEstimadoParcial(yEstimado)
                    .build());
        }

        // 5 y 6: Regresa la solución final
        return LagrangeSolucion.builder()
                .terminos(terminos)
                .yEstimado(yEstimado)
                .build();
    }

    private void validarXsDistintos(double[] x, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (x[i] == x[j]) {
                    throw new IllegalArgumentException("Error: los valores de X no pueden repetirse.");
                }
            }
        }
    }
}
