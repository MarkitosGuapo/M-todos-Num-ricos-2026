package itses.edu.mx.marg.metodosnumericos.Service;

import java.util.List;

import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijo;
import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijoRespuesta;

// Interfaz exclusiva del método de Iteración de Punto Fijo (no se comparte con otros métodos)
public interface IPuntoFijoService {
    List<PuntoFijoRespuesta> resolver(PuntoFijo request);
}
