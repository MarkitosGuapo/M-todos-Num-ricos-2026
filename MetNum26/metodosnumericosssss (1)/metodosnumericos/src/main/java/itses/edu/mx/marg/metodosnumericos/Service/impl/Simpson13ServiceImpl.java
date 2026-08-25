package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ISimpson13Service;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13Respuesta;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13Solucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Simpson13ServiceImpl implements ISimpson13Service {

    @Override
    public Simpson13Solucion resolver(Simpson13 request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        int n = request.getN();
        if (n < 2 || n % 2 != 0) {
            throw new IllegalArgumentException("Error: el número de subintervalos (n) debe ser par y mayor o igual a 2.");
        }
        double a = request.getA();
        double b = request.getB();
        if (a == b) {
            throw new IllegalArgumentException("Error: los límites a y b deben ser diferentes.");
        }

        // 0: Calcula h
        double h = (b - a) / n;

        // 1: Calcula los puntos xi y f(xi)
        List<Simpson13Respuesta> puntos = new ArrayList<>();
        double[] fValores = new double[n + 1];
        for (int i = 0; i <= n; i++) {
            double xi = a + i * h;
            double fxi = evaluarFuncion(fx, xi);
            fValores[i] = fxi;
            puntos.add(Simpson13Respuesta.builder()
                    .i(i)
                    .xi(xi)
                    .fxi(fxi)
                    .build());
        }

        // 2: Aplica la fórmula de Simpson 1/3 compuesta
        double sumaImpares = 0.0;
        double sumaPares = 0.0;
        for (int i = 1; i < n; i++) {
            if (i % 2 != 0) {
                sumaImpares += fValores[i];
            } else {
                sumaPares += fValores[i];
            }
        }
        double integral = (h / 3.0) * (fValores[0] + 4 * sumaImpares + 2 * sumaPares + fValores[n]);

        // 3: Regresa la solución
        return Simpson13Solucion.builder()
                .puntos(puntos)
                .h(h)
                .integral(integral)
                .build();
    }

    private double evaluarFuncion(String funcion, double x) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            String expresion = funcion.replace("x", "(" + x + ")");
            return util.evalf(expresion);
        } catch (Exception e) {
            log.error("Error al evaluar la función: {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función f(x).");
        }
    }
}
