package itses.edu.mx.marg.metodosnumericos.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IGaussJordanService;
import itses.edu.mx.marg.metodosnumericos.Service.IRegresionPolinomialService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomial;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomialSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordan;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RegresionPolinomialServiceImpl implements IRegresionPolinomialService {

    @Autowired
    private IGaussJordanService gaussJordanService;

    @Override
    public RegresionPolinomialSolucion resolver(RegresionPolinomial request) {

        int n = request.getN();
        int grado = request.getGrado();

        if (grado < 1 || grado > 4) {
            throw new IllegalArgumentException("Error: el grado debe ser entre 1 y 4.");
        }
        if (n < 2 || n > 10) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser entre 2 y 10.");
        }
        if (n <= grado) {
            throw new IllegalArgumentException("Error: la cantidad de puntos debe ser mayor al grado del polinomio.");
        }

        double[] x = request.getVectorX();
        double[] y = request.getVectorY();

        // 0: Calcula las sumatorias de potencias de x (S0..S2g) y las sumatorias Tk = sum(x^k * y)
        int tamSistema = grado + 1;
        double[] sumasX = new double[2 * grado + 1];
        double[] sumasXY = new double[tamSistema];

        for (int k = 0; k < sumasX.length; k++) {
            double suma = 0.0;
            for (int i = 0; i < n; i++) {
                suma += Math.pow(x[i], k);
            }
            sumasX[k] = suma;
        }
        for (int k = 0; k < tamSistema; k++) {
            double suma = 0.0;
            for (int i = 0; i < n; i++) {
                suma += Math.pow(x[i], k) * y[i];
            }
            sumasXY[k] = suma;
        }

        // 1: Construye el sistema de ecuaciones normales (tamSistema x tamSistema)
        double[][] matriz = new double[tamSistema][tamSistema];
        double[] vectorB = new double[tamSistema];
        for (int r = 0; r < tamSistema; r++) {
            for (int c = 0; c < tamSistema; c++) {
                matriz[r][c] = sumasX[r + c];
            }
            vectorB[r] = sumasXY[r];
        }

        // 2: Resuelve el sistema reutilizando IGaussJordanService
        GaussJordan sistema = new GaussJordan();
        sistema.setN(tamSistema);
        double[][] matrizCompleta = new double[5][5];
        double[] vectorCompleto = new double[5];
        for (int i = 0; i < tamSistema; i++) {
            System.arraycopy(matriz[i], 0, matrizCompleta[i], 0, tamSistema);
        }
        System.arraycopy(vectorB, 0, vectorCompleto, 0, tamSistema);
        sistema.setMatriz(matrizCompleta);
        sistema.setVectorB(vectorCompleto);

        GaussJordanSolucion solucionSistema = gaussJordanService.resolver(sistema);

        // 3: Los coeficientes son el vector solución (a0..a(grado))
        double[] coeficientes = new double[tamSistema];
        System.arraycopy(solucionSistema.getSolucion(), 0, coeficientes, 0, tamSistema);

        // 4: Calcula el coeficiente de determinación r²
        double yMedia = sumasX[0] == 0 ? 0 : (calcularSumaY(y, n) / n);
        double ssTot = 0.0;
        double ssRes = 0.0;
        for (int i = 0; i < n; i++) {
            double yEstimado = evaluarPolinomio(coeficientes, x[i]);
            ssTot += Math.pow(y[i] - yMedia, 2);
            ssRes += Math.pow(y[i] - yEstimado, 2);
        }
        double r2 = (ssTot == 0.0) ? 1.0 : 1.0 - (ssRes / ssTot);

        // 5: Construye la ecuación final
        String ecuacion = construirEcuacion(coeficientes);

        // 6: Regresa la solución
        return RegresionPolinomialSolucion.builder()
                .coeficientes(coeficientes)
                .r2(r2)
                .ecuacion(ecuacion)
                .build();
    }

    private double calcularSumaY(double[] y, int n) {
        double suma = 0.0;
        for (int i = 0; i < n; i++) {
            suma += y[i];
        }
        return suma;
    }

    private double evaluarPolinomio(double[] coeficientes, double x) {
        double resultado = 0.0;
        for (int k = 0; k < coeficientes.length; k++) {
            resultado += coeficientes[k] * Math.pow(x, k);
        }
        return resultado;
    }

    private String construirEcuacion(double[] coeficientes) {
        StringBuilder sb = new StringBuilder("y = ").append(redondear(coeficientes[0]));
        for (int k = 1; k < coeficientes.length; k++) {
            sb.append(coeficientes[k] >= 0 ? " + " : " - ")
              .append(redondear(Math.abs(coeficientes[k])))
              .append("*x^").append(k);
        }
        return sb.toString();
    }

    private double redondear(double valor) {
        return Math.round(valor * 1_000_000.0) / 1_000_000.0;
    }
}
