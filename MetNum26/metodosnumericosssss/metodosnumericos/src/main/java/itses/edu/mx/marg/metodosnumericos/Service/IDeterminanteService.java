package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Determinante;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.DeterminanteRespuesta;

// Interfaz exclusiva del método de Determinantes (no se comparte con otros métodos)
public interface IDeterminanteService {
    List<DeterminanteRespuesta> resolver(Determinante request);
}
