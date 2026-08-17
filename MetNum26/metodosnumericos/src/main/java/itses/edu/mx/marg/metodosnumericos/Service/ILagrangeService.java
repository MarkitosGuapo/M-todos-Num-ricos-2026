package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.ajuste.Lagrange;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.LagrangeSolucion;

// Interfaz exclusiva de Lagrange (no se comparte con otros métodos)
public interface ILagrangeService {
    LagrangeSolucion resolver(Lagrange request);
}
