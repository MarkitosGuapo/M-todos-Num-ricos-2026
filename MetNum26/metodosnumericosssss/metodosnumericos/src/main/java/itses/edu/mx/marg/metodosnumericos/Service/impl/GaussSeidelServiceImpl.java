package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IGaussSeidelService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidel;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidelRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GaussSeidelServiceImpl implements IGaussSeidelService {

    @Override
    public List<GaussSeidelRespuesta> resolver(GaussSeidel request) {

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
        double[] x = Arrays.copyOf(request.getVectorX0(), n);

        List<GaussSeidelRespuesta> iteraciones = new ArrayList<>();
        double error = 100.0;
        int iter = 1;

        while (iter <= maxIteraciones) {

            double[] xAnterior = Arrays.copyOf(x, n);
            double maxError = 0.0;

            // 1 y 2: Calcula y actualiza inmediatamente cada variable dentro del mismo ciclo
            for (int i = 0; i < n; i++) {
                double suma = 0.0;
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma += a[i][j] * x[j];
                    }
                }
                double nuevoValor = (b[i] - suma) / a[i][i];

                if (iter > 1) {
                    double errorVar = Math.abs((nuevoValor - xAnterior[i]) / nuevoValor) * 100.0;
                    maxError = Math.max(maxError, errorVar);
                }

                x[i] = nuevoValor;
            }

            // 3: Calcula el error relativo de la iteración
            if (iter > 1) {
                error = maxError;
            }

            // 4: Almacena la iteración
            iteraciones.add(GaussSeidelRespuesta.builder()
                    .iteracion(iter)
                    .valores(Arrays.copyOf(x, n))
                    .er(error)
                    .build());

            // 5: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            iter++;
        }

        // 6: Regresa el arreglo de iteraciones
        return iteraciones;
    }
}
