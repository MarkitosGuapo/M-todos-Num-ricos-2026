package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38Solucion;

// Interfaz exclusiva de Simpson 3/8 (no se comparte con otros métodos)
public interface ISimpson38Service {
    Simpson38Solucion resolver(Simpson38 request);
}
