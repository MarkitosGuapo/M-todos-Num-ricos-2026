package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.integracion.Trapecio;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.TrapecioSolucion;

// Interfaz exclusiva del Método del Trapecio (no se comparte con otros métodos)
public interface ITrapecioService {
    TrapecioSolucion resolver(Trapecio request);
}
