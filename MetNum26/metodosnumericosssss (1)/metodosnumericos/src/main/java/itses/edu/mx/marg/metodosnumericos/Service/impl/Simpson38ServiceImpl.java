package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ISimpson38Service;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38Respuesta;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38Solucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Simpson38ServiceImpl implements ISimpson38Service {

    private static final int N = 3;

    @Override
    public Simpson38Solucion resolver(Simpson38 request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        double a = request.getA();
        double b = request.getB();
        if (a == b) {
            throw new IllegalArgumentException("Error: los límites a y b deben ser diferentes.");
        }

        // 0: Calcula h con n = 3 fijo
        double h = (b - a) / N;

        // 1: Calcula los puntos x0..x3 y f(x0)..f(x3)
        List<Simpson38Respuesta> puntos = new ArrayList<>();
        double[] fValores = new double[N + 1];
        for (int i = 0; i <= N; i++) {
            double xi = a + i * h;
            double fxi = evaluarFuncion(fx, xi);
            fValores[i] = fxi;
            puntos.add(Simpson38Respuesta.builder()
                    .i(i)
                    .xi(xi)
                    .fxi(fxi)
                    .build());
        }

        // 2: Aplica la fórmula de Simpson 3/8
        double integral = (3 * h / 8.0) * (fValores[0] + 3 * fValores[1] + 3 * fValores[2] + fValores[3]);

        // 3: Regresa la solución
        return Simpson38Solucion.builder()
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
