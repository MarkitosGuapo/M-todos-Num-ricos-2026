package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ISecanteService;
import itses.edu.mx.marg.metodosnumericos.dto.raices.Secante;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SecanteServiceImpl implements ISecanteService {

    @Override
    public List<SecanteRespuesta> resolver(Secante request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        if (request.getX0() == request.getX1()) {
            throw new IllegalArgumentException("Error: X0 y X1 deben ser diferentes.");
        }

        List<SecanteRespuesta> iteraciones = new ArrayList<>();

        double x0 = request.getX0();
        double x1 = request.getX1();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double x2;
        double error = 100.0;
        int i = 1;

        // 0: Ciclo repetitivo por cada iteración
        while (i <= maxIteraciones) {

            // 1: Evalúa f(x) en x0 y x1
            double fx0 = evaluarFuncion(fx, x0);
            double fx1 = evaluarFuncion(fx, x1);

            if (fx0 == fx1) {
                throw new IllegalArgumentException(
                        "Error: F(X0) y F(X1) son iguales, no es posible continuar.");
            }

            // 2: Calcula x2 = x1 - F(x1) * (x0 - x1) / (F(x0) - F(x1))
            x2 = x1 - (fx1 * (x0 - x1)) / (fx0 - fx1);

            // 3: Evalúa f(x) en x2
            double fx2 = evaluarFuncion(fx, x2);

            // 4: Calcula el error relativo (100 en la primera iteración)
            if (i > 1) {
                error = Math.abs((x2 - x1) / x2) * 100.0;
            }

            // 5: Almacena la iteración
            iteraciones.add(SecanteRespuesta.builder()
                    .iteracion(i)
                    .x0(x0)
                    .x1(x1)
                    .x2(x2)
                    .fx0(fx0)
                    .fx1(fx1)
                    .fx2(fx2)
                    .er(error)
                    .build());

            // 6: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            x0 = x1;
            x1 = x2;
            i++;
        }

        // 7: Regresa el arreglo de resultados
        return iteraciones;
    }

    private double evaluarFuncion(String funcion, double x) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            String expresion = funcion.replace("x", "(" + x + ")");
            return util.evalf(expresion);
        } catch (Exception e) {
            log.error("Error al evaluar la función: {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función.");
        }
    }
}
