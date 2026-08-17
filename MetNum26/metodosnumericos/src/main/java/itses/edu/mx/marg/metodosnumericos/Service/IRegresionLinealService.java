package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLineal;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealSolucion;

// Interfaz exclusiva de Regresión Lineal (no se comparte con otros métodos)
public interface IRegresionLinealService {
    RegresionLinealSolucion resolver(RegresionLineal request);
}
