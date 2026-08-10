package itses.edu.mx.marg.metodosnumericos.Service;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordan;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanSolucion;

// Interfaz exclusiva del método de Gauss-Jordan (no se comparte con otros métodos)
public interface IGaussJordanService {
    GaussJordanSolucion resolver(GaussJordan request);
}
