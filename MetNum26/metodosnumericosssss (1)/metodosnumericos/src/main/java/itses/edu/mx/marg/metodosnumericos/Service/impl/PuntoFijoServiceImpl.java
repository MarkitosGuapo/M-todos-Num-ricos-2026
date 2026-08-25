package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IPuntoFijoService;
import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijo;
import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijoRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PuntoFijoServiceImpl implements IPuntoFijoService {

    @Override
    public List<PuntoFijoRespuesta> resolver(PuntoFijo request) {

        String gx = request.getGx();
        if (gx == null || gx.isBlank()) {
            throw new IllegalArgumentException("Error: la función g(x) no puede estar vacía.");
        }

        List<PuntoFijoRespuesta> iteraciones = new ArrayList<>();

        double xi = request.getX0();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double xiSiguiente;
        double error = 100.0;
        int i = 1;

        // 0: Ciclo repetitivo por cada iteración, inicia con xi = x0
        while (i <= maxIteraciones) {

            // 1: Evalúa mediante Symja g(x) en el punto xi y almacénalo en g(xi)
            double gxi = evaluarFuncion(gx, xi);

            // 2: Calcula xi+1 = g(xi)
            xiSiguiente = gxi;

            // 3: Calcula el error relativo (100 en la primera iteración)
            if (i > 1) {
                error = Math.abs((xiSiguiente - xi) / xiSiguiente) * 100.0;
            }

            // 4: Almacena la iteración
            iteraciones.add(PuntoFijoRespuesta.builder()
                    .iteracion(i)
                    .xi(xi)
                    .gxi(gxi)
                    .xiSiguiente(xiSiguiente)
                    .er(error)
                    .build());

            // 5: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xi = xiSiguiente;
            i++;
        }

        // 6: Regresa el arreglo de resultados
        return iteraciones;
    }

    private double evaluarFuncion(String funcion, double x) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            String expresion = funcion.replace("x", "(" + x + ")");
            return util.evalf(expresion);
        } catch (Exception e) {
            log.error("Error al evaluar la función g(x): {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función g(x).");
        }
    }
}
