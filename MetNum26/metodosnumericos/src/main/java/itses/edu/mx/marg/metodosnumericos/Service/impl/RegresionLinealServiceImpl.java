package itses.edu.mx.marg.metodosnumericos.Service.impl;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IRegresionLinealService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLineal;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RegresionLinealServiceImpl implements IRegresionLinealService {

    @Override
    public RegresionLinealSolucion resolver(RegresionLineal request) {

        int n = request.getN();
        if (n < 2 || n > 10) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser entre 2 y 10.");
        }

        double[] x = request.getVectorX();
        double[] y = request.getVectorY();

        // 0: Calcula las sumatorias
        double sumX = 0.0;
        double sumY = 0.0;
        double sumXY = 0.0;
        double sumX2 = 0.0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
        }

        // 1: Calcula la pendiente
        double denominador = (n * sumX2 - sumX * sumX);
        if (denominador == 0.0) {
            throw new IllegalArgumentException("Error: no se puede calcular la regresión (todos los valores de X son iguales).");
        }
        double a1 = (n * sumXY - sumX * sumY) / denominador;

        // 2: Calcula el intercepto
        double a0 = (sumY - a1 * sumX) / n;

        // 3: Calcula el coeficiente de determinación r²
        double yMedia = sumY / n;
        double ssTot = 0.0;
        double ssRes = 0.0;
        for (int i = 0; i < n; i++) {
            double yEstimado = a0 + a1 * x[i];
            ssTot += Math.pow(y[i] - yMedia, 2);
            ssRes += Math.pow(y[i] - yEstimado, 2);
        }
        double r2 = (ssTot == 0.0) ? 1.0 : 1.0 - (ssRes / ssTot);

        // 4: Construye la ecuación final
        String ecuacion = "y = " + redondear(a0) + (a1 >= 0 ? " + " : " - ") + redondear(Math.abs(a1)) + "*x";

        // 5: Regresa la solución
        return RegresionLinealSolucion.builder()
                .sumX(sumX)
                .sumY(sumY)
                .sumXY(sumXY)
                .sumX2(sumX2)
                .a0(a0)
                .a1(a1)
                .r2(r2)
                .ecuacion(ecuacion)
                .build();
    }

    private double redondear(double valor) {
        return Math.round(valor * 1_000_000.0) / 1_000_000.0;
    }
}
