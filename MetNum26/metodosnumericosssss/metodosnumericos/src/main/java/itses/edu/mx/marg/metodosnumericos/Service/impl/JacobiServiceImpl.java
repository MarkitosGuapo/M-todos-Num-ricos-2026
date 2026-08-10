package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IJacobiService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Jacobi;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.JacobiRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class JacobiServiceImpl implements IJacobiService {

    @Override
    public List<JacobiRespuesta> resolver(Jacobi request) {

        int n = request.getN();
        if (n < 2 || n > 4) {
            throw new IllegalArgumentException("Error: el tamaño del sistema debe ser entre 2 y 4.");
        }

        double[][] a = request.getMatriz();
        double[] b = request.getVectorB();
        for (int i = 0; i < n; i++) {
            if (a[i][i] == 0.0) {
                throw new IllegalArgumentException(
                        "Error: el elemento de la diagonal a[" + (i + 1) + "][" + (i + 1) + "] no puede ser cero.");
            }
        }

        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        // 0: Inicializa el vector de valores actuales con vectorX0
        double[] xActual = Arrays.copyOf(request.getVectorX0(), n);

        List<JacobiRespuesta> iteraciones = new ArrayList<>();
        double error = 100.0;
        int iter = 1;

        while (iter <= maxIteraciones) {

            double[] xNuevo = new double[n];

            // 1: Calcula el nuevo valor de cada variable usando siempre xActual
            for (int i = 0; i < n; i++) {
                double suma = 0.0;
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma += a[i][j] * xActual[j];
                    }
                }
                xNuevo[i] = (b[i] - suma) / a[i][i];
            }

            // 2: Calcula el error relativo como el máximo entre todas las variables
            if (iter > 1) {
                double maxError = 0.0;
                for (int i = 0; i < n; i++) {
                    double errorVar = Math.abs((xNuevo[i] - xActual[i]) / xNuevo[i]) * 100.0;
                    maxError = Math.max(maxError, errorVar);
                }
                error = maxError;
            }

            // 3: Almacena la iteración
            iteraciones.add(JacobiRespuesta.builder()
                    .iteracion(iter)
                    .valores(Arrays.copyOf(xNuevo, n))
                    .er(error)
                    .build());

            // 4: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xActual = xNuevo;
            iter++;
        }

        // 5: Regresa el arreglo de iteraciones
        return iteraciones;
    }
}
