package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IGaussJordanService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordan;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GaussJordanServiceImpl implements IGaussJordanService {

    @Override
    public GaussJordanSolucion resolver(GaussJordan request) {

        int n = request.getN();
        // n=5 se permite únicamente para la reutilización interna desde Regresión Polinomial
        // (grado 4 => sistema 5x5); el formulario de Sistemas sigue limitado a n=2..4.
        if (n < 2 || n > 5) {
            throw new IllegalArgumentException("Error: el tamaño del sistema debe ser entre 2 y 5.");
        }

        // 0: Construye la matriz aumentada [A|b] de tamaño n x (n+1)
        double[][] aum = construirAumentada(request.getMatriz(), request.getVectorB(), n);

        List<GaussJordanRespuesta> pasos = new ArrayList<>();
        int numeroPaso = 1;

        for (int k = 0; k < n; k++) {

            // 1: Pivoteo parcial si el pivote es cero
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

                pasos.add(GaussJordanRespuesta.builder()
                        .paso(numeroPaso++)
                        .descripcion("Intercambio: F" + (k + 1) + " <-> F" + (filaSwap + 1))
                        .matrizResultante(formatearMatriz(aum, n))
                        .build());
            }

            // 2: Normaliza la fila pivote
            double pivote = aum[k][k];
            for (int col = 0; col <= n; col++) {
                aum[k][col] = aum[k][col] / pivote;
            }
            pasos.add(GaussJordanRespuesta.builder()
                    .paso(numeroPaso++)
                    .descripcion("F" + (k + 1) + " = F" + (k + 1) + " / (" + redondear(pivote) + ")")
                    .matrizResultante(formatearMatriz(aum, n))
                    .build());

            // 3: Elimina la columna k en todas las demás filas
            for (int i = 0; i < n; i++) {
                if (i == k) {
                    continue;
                }
                double factor = aum[i][k];
                if (factor == 0.0) {
                    continue;
                }
                for (int col = 0; col <= n; col++) {
                    aum[i][col] = aum[i][col] - factor * aum[k][col];
                }
                pasos.add(GaussJordanRespuesta.builder()
                        .paso(numeroPaso++)
                        .descripcion("F" + (i + 1) + " = F" + (i + 1) + " - (" + redondear(factor) + ")*F" + (k + 1))
                        .matrizResultante(formatearMatriz(aum, n))
                        .build());
            }
        }

        // 5: La solución queda directamente en la última columna
        double[] solucion = new double[n];
        for (int i = 0; i < n; i++) {
            solucion[i] = aum[i][n];
        }

        // 6: Regresa la lista de pasos y la solución
        return GaussJordanSolucion.builder()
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
