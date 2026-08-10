package itses.edu.mx.marg.metodosnumericos.Service;

import lombok.extern.slf4j.Slf4j;
import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.raices.ReglaFalsa;
import itses.edu.mx.marg.metodosnumericos.dto.raices.ReglaFalsaRespuesta;

@Slf4j
@Service
public class ReglaFalsaService  {

  
    public List<ReglaFalsaRespuesta> reglaFalsa(ReglaFalsa form) {

        List<ReglaFalsaRespuesta> iteraciones = new ArrayList<>();

        double xl = form.getXl();
        double xu = form.getXu();
        double erRequerido = form.getEr();
        int maxIteraciones = form.getMaximoIteraciones();
        String funcion = form.getFx();

        double xr = 0;
        double xrAnterior;
        double error = 100.0;
        int i = 1;

        double fxl = evaluarFuncion(funcion, xl);
        double fxu = evaluarFuncion(funcion, xu);

        // Validar Teorema de Bolzano (cambio de signo)
        if (fxl * fxu > 0) {
            throw new IllegalArgumentException(
                    "Error: No existe un cambio de signo en el intervalo ["
                            + xl + ", " + xu + "]. Verifica tus límites.");
        }

        while (error > erRequerido && i <= maxIteraciones) {

            xrAnterior = xr;

            fxl = evaluarFuncion(funcion, xl);
            fxu = evaluarFuncion(funcion, xu);

            // Fórmula de Regla Falsa
            xr = xu - ((fxu * (xl - xu)) / (fxl - fxu));

            double fxr = evaluarFuncion(funcion, xr);

            // Calcular error relativo porcentual
            if (i > 1) {
                error = Math.abs((xr - xrAnterior) / xr) * 100.0;
            }

            // Guardar iteración
            iteraciones.add(
                    ReglaFalsaRespuesta.builder()
                            .iteracion(i)
                            .xl(xl)
                            .xu(xu)
                            .xr(xr)
                            .fx(funcion)
                            .fxl(fxl)
                            .fxu(fxu)
                            .fxr(fxr)
                            .er(error)
                            .build());

            // Evaluar subintervalos
            if (fxl * fxr < 0) {
                xu = xr;
            } else if (fxl * fxr > 0) {
                xl = xr;
            } else {
                error = 0;
                break;
            }

            i++;
        }

        return iteraciones;
    }

    // Método auxiliar para evaluar la función
    private double evaluarFuncion(String funcion, double x) {

        try {

            ExprEvaluator util = new ExprEvaluator();

            String expresion =
                    funcion.replace("x", "(" + x + ")");

            return util.evalf(expresion);

        } catch (Exception e) {

            log.error("Error al evaluar la función: {}", e.getMessage());

            throw new IllegalArgumentException(
                    "Error en la sintaxis de la función.");

        }
    }
}