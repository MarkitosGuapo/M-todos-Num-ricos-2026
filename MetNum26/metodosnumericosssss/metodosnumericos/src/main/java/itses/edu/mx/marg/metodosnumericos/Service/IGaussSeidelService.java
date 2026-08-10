package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidel;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidelRespuesta;

// Interfaz exclusiva del método de Gauss-Seidel (no se comparte con otros métodos)
public interface IGaussSeidelService {
    List<GaussSeidelRespuesta> resolver(GaussSeidel request);
}
