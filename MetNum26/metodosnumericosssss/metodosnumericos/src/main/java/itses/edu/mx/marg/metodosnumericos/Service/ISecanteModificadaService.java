package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificada;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificadaRespuesta;

// Interfaz exclusiva del método de la Secante Modificada (no se comparte con otros métodos)
public interface ISecanteModificadaService {
    List<SecanteModificadaRespuesta> resolver(SecanteModificada request);
}
