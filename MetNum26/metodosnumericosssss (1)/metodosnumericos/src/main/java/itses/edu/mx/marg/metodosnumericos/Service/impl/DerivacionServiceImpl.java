package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IDerivacionService;
import itses.edu.mx.marg.metodosnumericos.dto.derivacion.Derivacion;
import itses.edu.mx.marg.metodosnumericos.dto.derivacion.DerivacionRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DerivacionServiceImpl implements IDerivacionService {

    @Override
    public List<DerivacionRespuesta> resolver(Derivacion request) {

        String fx = request.getFx();
        if (fx == null || fx.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x) no puede estar vacía.");
        }
        double h = request.getH();
        if (h <= 0) {
            throw new IllegalArgumentException("Error: el tamaño de paso (h) debe ser mayor a cero.");
        }

        double x = request.getX();

        // 0: Evalúa mediante Symja f(x) en los 5 puntos necesarios
        double fxMenos2h = evaluarFuncion(fx, x - 2 * h);
        double fxMenosh = evaluarFuncion(fx, x - h);
        double fx0 = evaluarFuncion(fx, x);
        double fxMash = evaluarFuncion(fx, x + h);
        double fxMas2h = evaluarFuncion(fx, x + 2 * h);

        List<DerivacionRespuesta> resultados = new ArrayList<>();

        // 1: Primera derivada (fórmula centrada)
        double d1 = (fxMash - fxMenosh) / (2 * h);
        resultados.add(DerivacionRespuesta.builder()
                .orden(1)
                .formula("f'(x) = (f(x+h) - f(x-h)) / (2h)")
                .valor(d1)
                .build());

        // 2: Segunda derivada
        double d2 = (fxMash - 2 * fx0 + fxMenosh) / (h * h);
        resultados.add(DerivacionRespuesta.builder()
                .orden(2)
                .formula("f''(x) = (f(x+h) - 2f(x) + f(x-h)) / h²")
                .valor(d2)
                .build());

        // 3: Tercera derivada
        double d3 = (fxMas2h - 2 * fxMash + 2 * fxMenosh - fxMenos2h) / (2 * Math.pow(h, 3));
        resultados.add(DerivacionRespuesta.builder()
                .orden(3)
                .formula("f'''(x) = (f(x+2h) - 2f(x+h) + 2f(x-h) - f(x-2h)) / (2h³)")
                .valor(d3)
                .build());

        // 4: Cuarta derivada
        double d4 = (fxMas2h - 4 * fxMash + 6 * fx0 - 4 * fxMenosh + fxMenos2h) / Math.pow(h, 4);
        resultados.add(DerivacionRespuesta.builder()
                .orden(4)
                .formula("f''''(x) = (f(x+2h) - 4f(x+h) + 6f(x) - 4f(x-h) + f(x-2h)) / h⁴")
                .valor(d4)
                .build());

        // 6: Regresa la lista con las 4 derivadas
        return resultados;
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
