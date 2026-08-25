package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomial;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomialSolucion;

// Interfaz exclusiva de Regresión Polinomial (no se comparte con otros métodos)
public interface IRegresionPolinomialService {
    RegresionPolinomialSolucion resolver(RegresionPolinomial request);
}
