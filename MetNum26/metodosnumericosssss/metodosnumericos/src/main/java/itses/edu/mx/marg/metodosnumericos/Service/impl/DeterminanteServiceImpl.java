package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IDeterminanteService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Determinante;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.DeterminanteRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DeterminanteServiceImpl implements IDeterminanteService {

    @Override
    public List<DeterminanteRespuesta> resolver(Determinante request) {

        int n = request.getN();
        if (n < 2 || n > 4) {
            throw new IllegalArgumentException("Error: el tamaño del sistema debe ser entre 2 y 4.");
        }

        double[][] matriz = extraerSubmatriz(request.getMatriz(), n);

        List<DeterminanteRespuesta> terminos = new ArrayList<>();
        double determinanteParcial = 0.0;

        // 1: Selecciona la fila 1 para la expansión
        for (int j = 0; j < n; j++) {

            // 2: Toma el elemento a1j
            double elemento = matriz[0][j];

            // 3: Construye el menor M1j eliminando la fila 1 y la columna j, y calcula su determinante
            double[][] menorMatriz = construirMenor(matriz, 0, j);
            double menor = calcularDeterminante(menorMatriz);

            // 4: Calcula el cofactor C1j = (-1)^(1+j) * M1j  (j en base 1: exponente = 1 + (j+1))
            double signo = Math.pow(-1, (1 + (j + 1)));
            double cofactor = signo * menor;

            // 5: Acumula determinanteParcial += a1j * C1j
            determinanteParcial += elemento * cofactor;

            // 6: Almacena el término
            terminos.add(DeterminanteRespuesta.builder()
                    .termino(j + 1)
                    .fila(1)
                    .columna(j + 1)
                    .elemento(elemento)
                    .menorComplementario(menor)
                    .cofactor(cofactor)
                    .determinanteParcial(determinanteParcial)
                    .build());
        }

        // 7: El último determinanteParcial almacenado es el determinante final
        return terminos;
    }

    // 0: Caso base: tamaño 1 -> el único elemento; tamaño 2 -> a11*a22 - a12*a21
    private double calcularDeterminante(double[][] m) {
        int tam = m.length;
        if (tam == 1) {
            return m[0][0];
        }
        if (tam == 2) {
            return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        }
        double det = 0.0;
        for (int j = 0; j < tam; j++) {
            double signo = Math.pow(-1, (1 + (j + 1)));
            double menor = calcularDeterminante(construirMenor(m, 0, j));
            det += m[0][j] * signo * menor;
        }
        return det;
    }

    private double[][] construirMenor(double[][] m, int filaExcluir, int columnaExcluir) {
        int tam = m.length;
        double[][] menor = new double[tam - 1][tam - 1];
        int fi = 0;
        for (int i = 0; i < tam; i++) {
            if (i == filaExcluir) {
                continue;
            }
            int fj = 0;
            for (int j = 0; j < tam; j++) {
                if (j == columnaExcluir) {
                    continue;
                }
                menor[fi][fj] = m[i][j];
                fj++;
            }
            fi++;
        }
        return menor;
    }

    private double[][] extraerSubmatriz(double[][] matrizCompleta, int n) {
        double[][] sub = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sub[i][j] = matrizCompleta[i][j];
            }
        }
        return sub;
    }
}
