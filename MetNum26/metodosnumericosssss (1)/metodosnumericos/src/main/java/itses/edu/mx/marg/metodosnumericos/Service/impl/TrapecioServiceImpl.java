package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ITrapecioService;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Trapecio;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.TrapecioRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.TrapecioSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TrapecioServiceImpl implements ITrapecioService {

    @Override
    public TrapecioSolucion resolver(Trapecio request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        int n = request.getN();
        if (n < 1) {
            throw new IllegalArgumentException("Error: el número de subintervalos (n) debe ser mayor a 0.");
        }
        double a = request.getA();
        double b = request.getB();
        if (a == b) {
            throw new IllegalArgumentException("Error: los límites a y b deben ser diferentes.");
        }

        // 0: Calcula h
        double h = (b - a) / n;

        // 1: Calcula los puntos xi y f(xi)
        List<TrapecioRespuesta> puntos = new ArrayList<>();
        double[] fValores = new double[n + 1];
        for (int i = 0; i <= n; i++) {
            double xi = a + i * h;
            double fxi = evaluarFuncion(fx, xi);
            fValores[i] = fxi;
            puntos.add(TrapecioRespuesta.builder()
                    .i(i)
                    .xi(xi)
                    .fxi(fxi)
                    .build());
        }

        // 2: Aplica la fórmula del trapecio compuesto
        double sumaInterna = 0.0;
        for (int i = 1; i < n; i++) {
            sumaInterna += fValores[i];
        }
        double integral = (h / 2.0) * (fValores[0] + 2 * sumaInterna + fValores[n]);

        // 3: Regresa la solución
        return TrapecioSolucion.builder()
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
