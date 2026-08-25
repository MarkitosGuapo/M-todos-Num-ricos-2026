package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultipleSolucion;

// Interfaz exclusiva de Regresión Lineal Múltiple (no se comparte con otros métodos)
public interface IRegresionLinealMultipleService {
    RegresionLinealMultipleSolucion resolver(RegresionLinealMultiple request);
}
