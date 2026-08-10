package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.matheclipse.core.interfaces.IExpr;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.INewtonRaphsonSistemaService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistemaRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NewtonRaphsonSistemaServiceImpl implements INewtonRaphsonSistemaService {

    @Override
    public List<NewtonRaphsonSistemaRespuesta> resolver(NewtonRaphsonSistema request) {

        String f1 = request.getF1();
        String f2 = request.getF2();
        if (f1 == null || f1.isBlank() || f2 == null || f2.isBlank()) {
            throw new IllegalArgumentException("Error: las funciones f1(x,y) y f2(x,y) no pueden estar vacías.");
        }

        // 0: Obtiene simbólicamente, mediante Symja, las 4 derivadas parciales de la Jacobiana
        String j11 = derivar(f1, "x");
        String j12 = derivar(f1, "y");
        String j21 = derivar(f2, "x");
        String j22 = derivar(f2, "y");

        List<NewtonRaphsonSistemaRespuesta> iteraciones = new ArrayList<>();

        double xi = request.getX0();
        double yi = request.getY0();
        double erRequerido = request.getEr();
        int maxIteraciones = request.getMaximoIteraciones();

        double error = 100.0;
        int i = 1;

        while (i <= maxIteraciones) {

            // 1: Evalúa f1, f2 y las 4 derivadas parciales en el punto (xi, yi)
            double f1i = evaluarFuncion(f1, xi, yi);
            double f2i = evaluarFuncion(f2, xi, yi);
            double j11i = evaluarFuncion(j11, xi, yi);
            double j12i = evaluarFuncion(j12, xi, yi);
            double j21i = evaluarFuncion(j21, xi, yi);
            double j22i = evaluarFuncion(j22, xi, yi);

            // 2: Calcula el determinante de la Jacobiana y valida que no sea cero
            double detJ = j11i * j22i - j12i * j21i;
            if (detJ == 0.0) {
                throw new IllegalArgumentException(
                        "Error: la matriz Jacobiana no es invertible en (x,y) = (" + xi + ", " + yi + ").");
            }

            // 3: Resuelve J * [dx, dy] = [-f1i, -f2i] mediante la regla de Cramer
            double negF1 = -f1i;
            double negF2 = -f2i;
            double dx = (negF1 * j22i - negF2 * j12i) / detJ;
            double dy = (j11i * negF2 - j21i * negF1) / detJ;

            // 4: Calcula xi+1 = xi + dx, yi+1 = yi + dy
            double xiSiguiente = xi + dx;
            double yiSiguiente = yi + dy;

            // 5: Calcula el error relativo como el máximo entre las dos variables
            if (i > 1) {
                double errorX = Math.abs(dx / xiSiguiente) * 100.0;
                double errorY = Math.abs(dy / yiSiguiente) * 100.0;
                error = Math.max(errorX, errorY);
            }

            // 6: Almacena la iteración
            iteraciones.add(NewtonRaphsonSistemaRespuesta.builder()
                    .iteracion(i)
                    .xi(xi)
                    .yi(yi)
                    .f1i(f1i)
                    .f2i(f2i)
                    .xiSiguiente(xiSiguiente)
                    .yiSiguiente(yiSiguiente)
                    .er(error)
                    .build());

            // 7: Evalúa criterio de convergencia
            if (error < erRequerido) {
                break;
            }

            xi = xiSiguiente;
            yi = yiSiguiente;
            i++;
        }

        // 8: Regresa el arreglo de resultados
        return iteraciones;
    }

    private String derivar(String funcion, String variable) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            IExpr derivada = util.eval("D(" + funcion + ", " + variable + ")");
            return derivada.toString();
        } catch (Exception e) {
            log.error("Error al derivar la función respecto de {}: {}", variable, e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función f(x, y).");
        }
    }

    private double evaluarFuncion(String funcion, double x, double y) {
        try {
            ExprEvaluator util = new ExprEvaluator();
            String expresion = funcion.replace("x", "(" + x + ")").replace("y", "(" + y + ")");
            return util.evalf(expresion);
        } catch (Exception e) {
            log.error("Error al evaluar la función: {}", e.getMessage());
            throw new IllegalArgumentException("Error en la sintaxis de la función f(x, y).");
        }
    }
}
