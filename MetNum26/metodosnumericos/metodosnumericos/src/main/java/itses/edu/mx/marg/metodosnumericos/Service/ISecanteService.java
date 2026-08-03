package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.raices.Secante;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteRespuesta;

// Interfaz exclusiva del método de la Secante (no se comparte con otros métodos)
public interface ISecanteService {
    List<SecanteRespuesta> resolver(Secante request);
}
