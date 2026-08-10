package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistemaRespuesta;

// Interfaz exclusiva de Punto Fijo para sistemas 2x2 (no se comparte con el Punto Fijo de Raíces)
public interface IPuntoFijoSistemaService {
    List<PuntoFijoSistemaRespuesta> resolver(PuntoFijoSistema request);
}
