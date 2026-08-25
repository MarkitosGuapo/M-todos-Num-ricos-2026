package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13Solucion;

// Interfaz exclusiva de Simpson 1/3 (no se comparte; reutilizada internamente por Integración Múltiple)
public interface ISimpson13Service {
    Simpson13Solucion resolver(Simpson13 request);
}
