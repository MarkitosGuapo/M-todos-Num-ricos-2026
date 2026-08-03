package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphson;
import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphsonRespuesta;

// Interfaz exclusiva del método de Newton-Raphson (no se comparte con otros métodos)
public interface INewtonRaphsonService {
    List<NewtonRaphsonRespuesta> resolver(NewtonRaphson request);
}
