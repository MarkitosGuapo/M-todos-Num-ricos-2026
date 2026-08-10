package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IEliminacionGaussianaService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussiana;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussianaRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussianaSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EliminacionGaussianaServiceImpl implements IEliminacionGaussianaService {

    @Override
    public EliminacionGaussianaSolucion resolver(EliminacionGaussiana request) {

        int n = request.getN();
        if (n < 2 || n > 4) {
            throw new IllegalArgumentException("Error: el tamaño del sistema debe ser entre 2 y 4.");
        }

        // 0: Construye la matriz aumentada [A|b] de tamaño n x (n+1)
        double[][] aum = construirAumentada(request.getMatriz(), request.getVectorB(), n);

        List<EliminacionGaussianaRespuesta> pasos = new ArrayList<>();
        int numeroPaso = 1;

        // 1: Recorre cada columna pivote k
        for (int k = 0; k < n - 1; k++) {

            if (aum[k][k] == 0.0) {
                int filaSwap = -1;
                for (int i = k + 1; i < n; i++) {
                    if (aum[i][k] != 0.0) {
                        filaSwap = i;
                        break;
                    }
                }
                if (filaSwap == -1) {
                    throw new IllegalArgumentException(
                            "Error: el sistema no tiene solución única (pivote nulo sin fila válida para intercambiar).");
                }
                double[] temp = aum[k];
                aum[k] = aum[filaSwap];
                aum[filaSwap] = temp;

                pasos.add(EliminacionGaussianaRespuesta.builder()
                        .paso(numeroPaso++)
                        .descripcion("Intercambio: F" + (k + 1) + " <-> F" + (filaSwap + 1))
                        .matrizResultante(formatearMatriz(aum, n))
                        .build());
            }

            // 2 y 3: Para cada fila debajo del pivote, elimina la columna k
            for (int i = k + 1; i < n; i++) {
                double factor = aum[i][k] / aum[k][k];
                if (factor == 0.0) {
                    continue;
                }
                for (int col = k; col <= n; col++) {
                    aum[i][col] = aum[i][col] - factor * aum[k][col];
                }

                // 4: Almacena el paso con su descripción y matriz resultante
                pasos.add(EliminacionGaussianaRespuesta.builder()
                        .paso(numeroPaso++)
                        .descripcion("F" + (i + 1) + " = F" + (i + 1) + " - (" + redondear(factor) + ")*F" + (k + 1))
                        .matrizResultante(formatearMatriz(aum, n))
                        .build());
            }
        }

        // 6: Sustitución hacia atrás
        double[] solucion = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double suma = 0.0;
            for (int j = i + 1; j < n; j++) {
                suma += aum[i][j] * solucion[j];
            }
            if (aum[i][i] == 0.0) {
                throw new IllegalArgumentException("Error: el sistema no tiene solución única.");
            }
            solucion[i] = (aum[i][n] - suma) / aum[i][i];
        }

        // 7: Regresa la lista de pasos y la solución
        return EliminacionGaussianaSolucion.builder()
                .pasos(pasos)
                .solucion(solucion)
                .build();
    }

    private double[][] construirAumentada(double[][] matriz, double[] vectorB, int n) {
        double[][] aum = new double[n][n + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                aum[i][j] = matriz[i][j];
            }
            aum[i][n] = vectorB[i];
        }
        return aum;
    }

    private String formatearMatriz(double[][] aum, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("[ ");
            for (int j = 0; j <= n; j++) {
                sb.append(redondear(aum[i][j])).append(" ");
            }
            sb.append("]");
            if (i < n - 1) {
                sb.append("  ");
            }
        }
        return sb.toString();
    }

    private double redondear(double valor) {
        return Math.round(valor * 1_000_000.0) / 1_000_000.0;
    }
}
