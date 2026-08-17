package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.ISecanteModificadaService;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificada;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificadaRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SecanteModificadaServiceImpl implements ISecanteModificadaService {

    @Override
    public List<SecanteModificadaRespuesta> resolver(SecanteModificada request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        if (request.getDelta() == 0.0) {
            throw new IllegalArgumentException("Error: el factor de perturbación (Delta) no puede ser cero.");
        }

        List<SecanteModificadaRespuesta> iteraciones = new ArrayList<>();

        double xi = request.getX0();
        double delta = request.getDelta();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double xiSiguiente;
        double error = 100.0;
        int i = 1;

        // 0: Ciclo repetitivo por cada iteración, inicia con xi = x0
        while (i <= maxIteraciones) {

            // 1: Evalúa f(x) en xi
            double fxi = evaluarFuncion(fx, xi);

            // 2: Calcula el punto perturbado
            double xiPerturbado = xi + delta * xi;

            // 3: Evalúa f(x) en el punto perturbado
            double fxiPerturbado = evaluarFuncion(fx, xiPerturbado);

            if (fxiPerturbado == fxi) {
                throw new IllegalArgumentException(
                        "Error: F(Xi perturbado) y F(Xi) son iguales, no es posible continuar.");
            }

            // 4: Calcula xi+1 = xi - (delta * xi * F(xi)) / (F(xi perturbado) - F(xi))
            xiSiguiente = xi - (delta * xi * fxi) / (fxiPerturbado - fxi);

            // 5: Calcula el error relativo (100 en la primera iteración)
            if (i > 1) {
                error = Math.abs((xiSiguiente - xi) / xiSiguiente) * 100.0;
            }

            // 6: Almacena la iteración
            iteraciones.add(SecanteModificadaRespuesta.builder()
                    .iteracion(i)
                    .xi(xi)
                    .fxi(fxi)
                    .xiPerturbado(xiPerturbado)
                    .fxiPerturbado(fxiPerturbado)
                    .xiSiguiente(xiSiguiente)
                    .er(error)
                    .build());

            // 7: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xi = xiSiguiente;
            i++;
        }

        // 8: Regresa el arreglo de resultados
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
