package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistemaRespuesta;

// Interfaz exclusiva de Newton-Raphson para sistemas 2x2 (no se comparte con el Newton-Raphson de Raíces)
public interface INewtonRaphsonSistemaService {
    List<NewtonRaphsonSistemaRespuesta> resolver(NewtonRaphsonSistema request);
}
