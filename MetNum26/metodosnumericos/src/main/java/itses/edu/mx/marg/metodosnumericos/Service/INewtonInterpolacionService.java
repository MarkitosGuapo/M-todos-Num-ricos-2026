package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacionSolucion;

// Interfaz exclusiva de Diferencias Divididas de Newton (no se comparte con otros métodos)
public interface INewtonInterpolacionService {
    NewtonInterpolacionSolucion resolver(NewtonInterpolacion request);
}
