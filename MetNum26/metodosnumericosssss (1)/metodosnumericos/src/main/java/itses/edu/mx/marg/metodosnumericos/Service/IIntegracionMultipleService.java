package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultipleSolucion;

// Interfaz exclusiva de Integración Múltiple (no se comparte con otros métodos)
public interface IIntegracionMultipleService {
    IntegracionMultipleSolucion resolver(IntegracionMultiple request);
}
