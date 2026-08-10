package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Jacobi;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.JacobiRespuesta;

// Interfaz exclusiva del método de Jacobi (no se comparte con otros métodos)
public interface IJacobiService {
    List<JacobiRespuesta> resolver(Jacobi request);
}
