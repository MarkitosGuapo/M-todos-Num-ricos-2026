package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussiana;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussianaSolucion;

// Interfaz exclusiva del método de Eliminación Gaussiana (no se comparte con otros métodos)
public interface IEliminacionGaussianaService {
    EliminacionGaussianaSolucion resolver(EliminacionGaussiana request);
}
