package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.derivacion.Derivacion;
import itses.edu.mx.marg.metodosnumericos.dto.derivacion.DerivacionRespuesta;

// Interfaz exclusiva de Diferenciación Numérica (no se comparte con otros métodos)
public interface IDerivacionService {
    List<DerivacionRespuesta> resolver(Derivacion request);
}
