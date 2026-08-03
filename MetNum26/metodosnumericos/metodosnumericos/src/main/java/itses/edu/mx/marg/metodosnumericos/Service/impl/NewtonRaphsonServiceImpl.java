package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.matheclipse.core.interfaces.IExpr;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.INewtonRaphsonService;
import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphson;
import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphsonRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NewtonRaphsonServiceImpl implements INewtonRaphsonService {

    @Override
    public List<NewtonRaphsonRespuesta> resolver(NewtonRaphson request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }

        // 0: Obtiene la derivada simbólica f'(x) de fx mediante Symja (D[fx, x])
        String fxPrima = derivar(fx);

        List<NewtonRaphsonRespuesta> iteraciones = new ArrayList<>();

        double xi = request.getX0();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double xiSiguiente;
        double error = 100.0;
        int i = 1;

        while (i <= maxIteraciones) {

            // 1: Evalúa f(x) y f'(x) en el punto xi
            double fxi = evaluarFuncion(fx, xi);
            double fxiPrima = evaluarFuncion(fxPrima, xi);

            // 2: Valida que f'(xi) sea distinto de cero
            if (fxiPrima == 0.0) {
                throw new IllegalArgumentException(
                        "Error: la derivada se anuló en xi = " + xi + ". No es posible continuar.");
            }

            // 3: Calcula xi+1 = xi - f(xi) / f'(xi)
            xiSiguiente = xi - (fxi / fxiPrima);

            // 4: Calcula el error relativo (100 en la primera iteración)
            if (i > 1) {
                error = Math.abs((xiSiguiente - xi) / xiSiguiente) * 100.0;
            }

            // 5: Almacena la iteración
            iteraciones.add(NewtonRaphsonRespuesta.builder()
                    .iteracion(i)
                    .xi(xi)
                    .fxi(fxi)
                    .fxiPrima(fxiPrima)
                    .xiSiguiente(xiSiguiente)
                    .er(error)
                    .build());

            // 6: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xi = xiSiguiente;
            i++;
        }

        // 7: Regresa el arreglo de resultados
        return iteraciones;
    }

    private String derivar(String funcion) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            IExpr derivada = util.eval("D(" + funcion + ", x)");
            return derivada.toString();
        } catch (Exception e) {
            log.error("Error al derivar la función f(x): {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función f(x).");
        }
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
