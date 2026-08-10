package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IPuntoFijoSistemaService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistemaRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PuntoFijoSistemaServiceImpl implements IPuntoFijoSistemaService {

    @Override
    public List<PuntoFijoSistemaRespuesta> resolver(PuntoFijoSistema request) {

        String g1 = request.getG1();
        String g2 = request.getG2();
        if (g1 == null || g1.isBlank() || g2 == null || g2.isBlank()) {
            throw new IllegalArgumentException("Error: las funciones g1(x,y) y g2(x,y) no pueden estar vacías.");
        }

        List<PuntoFijoSistemaRespuesta> iteraciones = new ArrayList<>();

        double xi = request.getX0();
        double yi = request.getY0();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double error = 100.0;
        int i = 1;

        // 0: Ciclo repetitivo, inicia con xi = x0, yi = y0
        while (i <= maxIteraciones) {

            // 1 y 2: Evalúa g1(x,y) y g2(x,y) sustituyendo x = xi, y = yi
            double xiSiguiente = evaluarFuncion(g1, xi, yi);
            double yiSiguiente = evaluarFuncion(g2, xi, yi);

            // 3: Calcula el error relativo como el máximo entre las dos variables
            if (i > 1) {
                double errorX = Math.abs((xiSiguiente - xi) / xiSiguiente) * 100.0;
                double errorY = Math.abs((yiSiguiente - yi) / yiSiguiente) * 100.0;
                error = Math.max(errorX, errorY);
            }

            // 4: Almacena la iteración
            iteraciones.add(PuntoFijoSistemaRespuesta.builder()
                    .iteracion(i)
                    .xi(xi)
                    .yi(yi)
                    .xiSiguiente(xiSiguiente)
                    .yiSiguiente(yiSiguiente)
                    .er(error)
                    .build());

            // 5: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xi = xiSiguiente;
            yi = yiSiguiente;
            i++;
        }

        // 6: Regresa el arreglo de resultados
        return iteraciones;
    }

    private double evaluarFuncion(String funcion, double x, double y) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            String expresion = funcion.replace("x", "(" + x + ")").replace("y", "(" + y + ")");
            return util.evalf(expresion);
        } catch (Exception e) {
            log.error("Error al evaluar la función: {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función g(x, y).");
        }
    }
}
