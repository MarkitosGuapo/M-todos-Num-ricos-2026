package itses.edu.mx.marg.metodosnumericos.Service;

// BUG FIX: Corregí las importaciones - cambiaron de mx.edu.itses a itses.edu.mx.marg
import itses.edu.mx.marg.metodosnumericos.dto.raices.Biseccion;
import itses.edu.mx.marg.metodosnumericos.dto.raices.BiseccionRespuesta;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BiseccionService {

    public List<BiseccionRespuesta> calcular(Biseccion form) {
        List<BiseccionRespuesta> iteraciones = new ArrayList<>();
        double xi = form.getXi();
        double xu = form.getXu();
        double tol = form.getTolerancia();
        int maxIter = form.getMaxIteraciones();
        
        double xr = 0;
        double xrAnterior;
        double error = 100.0;
        int i = 1;

        // Validar Teorema de Bolzano (cambio de signo)
        if (evaluarFuncion(form.getFuncion(), xi) * evaluarFuncion(form.getFuncion(), xu) > 0) {
            throw new IllegalArgumentException("Error: No existe un cambio de signo en el intervalo [" + xi + ", " + xu + "]. Verifica tus límites.");
        }

        while (error > tol && i <= maxIter) {
            xrAnterior = xr;
            xr = (xi + xu) / 2.0; // Fórmula de bisección
            
            double fxi = evaluarFuncion(form.getFuncion(), xi);
            double fxr = evaluarFuncion(form.getFuncion(), xr);
            double multiplicacion = fxi * fxr;

            // Calcular el error relativo porcentual a partir de la iteración 2
            if (i > 1) {
                error = Math.abs((xr - xrAnterior) / xr) * 100.0;
            }

            // Guardar el registro de esta iteración
            iteraciones.add(new BiseccionRespuesta(i, xi, xu, xr, fxi, fxr, multiplicacion, error));

            // Evaluar subintervalos
            if (multiplicacion < 0) {
                xu = xr; // La raíz está en la mitad inferior
            } else if (multiplicacion > 0) {
                xi = xr; // La raíz está en la mitad superior
            } else {
                error = 0; // Se encontró la raíz exacta
                break; 
            }
            i++;
        }
        return iteraciones;
    }

    // Método auxiliar privado para evaluar el String matemático
    private double evaluarFuncion(String funcion, double x) {
        Expression e = new ExpressionBuilder(funcion)
                .variables("x")
                .build()
                .setVariable("x", x);
        return e.evaluate();
    }
}