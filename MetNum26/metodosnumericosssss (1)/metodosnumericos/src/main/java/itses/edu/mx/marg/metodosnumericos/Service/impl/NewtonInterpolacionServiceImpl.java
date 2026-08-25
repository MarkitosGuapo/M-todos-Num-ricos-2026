package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.INewtonInterpolacionService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacionRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacionSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NewtonInterpolacionServiceImpl implements INewtonInterpolacionService {

    @Override
    public NewtonInterpolacionSolucion resolver(NewtonInterpolacion request) {

        int n = request.getN();
        if (n < 2 || n > 5) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser entre 2 y 5 (grado máximo 4).");
        }

        double[] x = request.getVectorX();
        double[] y = request.getVectorY();
        validarXsDistintos(x, n);

        // 0: Construye la tabla de diferencias divididas de orden 0: f[xi] = yi
        double[][] tabla = new double[n][n];
        for (int i = 0; i < n; i++) {
            tabla[i][0] = y[i];
        }

        // 1: Para cada orden k, calcula las diferencias divididas
        for (int k = 1; k < n; k++) {
            for (int i = 0; i < n - k; i++) {
                tabla[i][k] = (tabla[i + 1][k - 1] - tabla[i][k - 1]) / (x[i + k] - x[i]);
            }
        }

        // 2 y 3: Los coeficientes son la primera fila (diagonal superior) de la tabla
        List<NewtonInterpolacionRespuesta> coeficientes = new ArrayList<>();
        double[] b = new double[n];
        for (int k = 0; k < n; k++) {
            b[k] = tabla[0][k];
            coeficientes.add(NewtonInterpolacionRespuesta.builder()
                    .orden(k)
                    .coeficiente(b[k])
                    .build());
        }

        // 4: Construye la representación del polinomio
        String polinomio = construirPolinomio(b, x, n);

        // 5: Evalúa P(xEvaluar)
        double xEvaluar = request.getXEvaluar();
        double yEstimado = b[0];
        double productoTerminos = 1.0;
        for (int k = 1; k < n; k++) {
            productoTerminos *= (xEvaluar - x[k - 1]);
            yEstimado += b[k] * productoTerminos;
        }

        // 6: Regresa la solución
        return NewtonInterpolacionSolucion.builder()
                .coeficientes(coeficientes)
                .polinomio(polinomio)
                .yEstimado(yEstimado)
                .build();
    }

    private String construirPolinomio(double[] b, double[] x, int n) {
        StringBuilder sb = new StringBuilder();
        sb.append("P(x) = ").append(redondear(b[0]));
        for (int k = 1; k < n; k++) {
            sb.append(b[k] >= 0 ? " + " : " - ").append(redondear(Math.abs(b[k])));
            for (int j = 0; j < k; j++) {
                sb.append("(x - ").append(redondear(x[j])).append(")");
            }
        }
        return sb.toString();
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

    private double redondear(double valor) {
        return Math.round(valor * 1_000_000.0) / 1_000_000.0;
    }
}
