package itses.edu.mx.marg.metodosnumericos.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IGaussJordanService;
import itses.edu.mx.marg.metodosnumericos.Service.IRegresionLinealMultipleService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultipleSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordan;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RegresionLinealMultipleServiceImpl implements IRegresionLinealMultipleService {

    @Autowired
    private IGaussJordanService gaussJordanService;

    @Override
    public RegresionLinealMultipleSolucion resolver(RegresionLinealMultiple request) {

        int n = request.getN();
        if (n < 2 || n > 10) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser entre 2 y 10.");
        }

        double[] x1 = request.getVectorX1();
        double[] x2 = request.getVectorX2();
        double[] y = request.getVectorY();

        // 0: Calcula las sumatorias necesarias
        double sumX1 = 0.0, sumX2 = 0.0, sumY = 0.0;
        double sumX1_2 = 0.0, sumX2_2 = 0.0, sumX1X2 = 0.0;
        double sumX1Y = 0.0, sumX2Y = 0.0;

        for (int i = 0; i < n; i++) {
            sumX1 += x1[i];
            sumX2 += x2[i];
            sumY += y[i];
            sumX1_2 += x1[i] * x1[i];
            sumX2_2 += x2[i] * x2[i];
            sumX1X2 += x1[i] * x2[i];
            sumX1Y += x1[i] * y[i];
            sumX2Y += x2[i] * y[i];
        }

        // 1: Construye el sistema de ecuaciones normales 3x3 para b0, b1, b2
        double[][] matriz = {
                { n, sumX1, sumX2 },
                { sumX1, sumX1_2, sumX1X2 },
                { sumX2, sumX1X2, sumX2_2 }
        };
        double[] vectorB = { sumY, sumX1Y, sumX2Y };

        // 2: Resuelve el sistema reutilizando IGaussJordanService
        GaussJordan sistema = new GaussJordan();
        sistema.setN(3);
        double[][] matrizCompleta = new double[5][5];
        double[] vectorCompleto = new double[5];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(matriz[i], 0, matrizCompleta[i], 0, 3);
        }
        System.arraycopy(vectorB, 0, vectorCompleto, 0, 3);
        sistema.setMatriz(matrizCompleta);
        sistema.setVectorB(vectorCompleto);

        GaussJordanSolucion solucionSistema = gaussJordanService.resolver(sistema);

        // 3: Los coeficientes son el vector solución
        double b0 = solucionSistema.getSolucion()[0];
        double b1 = solucionSistema.getSolucion()[1];
        double b2 = solucionSistema.getSolucion()[2];

        // 4: Calcula el coeficiente de determinación r²
        double yMedia = sumY / n;
        double ssTot = 0.0;
        double ssRes = 0.0;
        for (int i = 0; i < n; i++) {
            double yEstimado = b0 + b1 * x1[i] + b2 * x2[i];
            ssTot += Math.pow(y[i] - yMedia, 2);
            ssRes += Math.pow(y[i] - yEstimado, 2);
        }
        double r2 = (ssTot == 0.0) ? 1.0 : 1.0 - (ssRes / ssTot);

        // 5: Construye la ecuación final
        String ecuacion = "y = " + redondear(b0)
                + (b1 >= 0 ? " + " : " - ") + redondear(Math.abs(b1)) + "*x1"
                + (b2 >= 0 ? " + " : " - ") + redondear(Math.abs(b2)) + "*x2";

        // 6: Regresa la solución
        return RegresionLinealMultipleSolucion.builder()
                .b0(b0)
                .b1(b1)
                .b2(b2)
                .r2(r2)
                .ecuacion(ecuacion)
                .build();
    }

    private double redondear(double valor) {
        return Math.round(valor * 1_000_000.0) / 1_000_000.0;
    }
}
