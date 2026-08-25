package itses.edu.mx.marg.metodosnumericos.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import itses.edu.mx.marg.metodosnumericos.Service.IIntegracionMultipleService;
import itses.edu.mx.marg.metodosnumericos.Service.ISimpson13Service;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultipleRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultipleSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13Solucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class IntegracionMultipleServiceImpl implements IIntegracionMultipleService {

    @Autowired
    private ISimpson13Service simpson13Service;

    @Override
    public IntegracionMultipleSolucion resolver(IntegracionMultiple request) {

        String fxy = request.getFxy();
        if (fxy == null || fxy.isBlank()) {
            throw new IllegalArgumentException("Error: la función f(x, y) no puede estar vacía.");
        }
        int nx = request.getNx();
        int ny = request.getNy();
        if (nx < 2 || nx % 2 != 0) {
            throw new IllegalArgumentException("Error: nx debe ser par y mayor o igual a 2.");
        }
        if (ny < 2 || ny % 2 != 0) {
            throw new IllegalArgumentException("Error: ny debe ser par y mayor o igual a 2.");
        }
        double ax = request.getAx();
        double bx = request.getBx();
        double ay = request.getAy();
        double by = request.getBy();
        if (ax == bx) {
            throw new IllegalArgumentException("Error: los límites ax y bx deben ser diferentes.");
        }
        if (ay == by) {
            throw new IllegalArgumentException("Error: los límites ay y by deben ser diferentes.");
        }

        // 0: Calcula hy
        double hy = (by - ay) / ny;

        List<IntegracionMultipleRespuesta> pasos = new ArrayList<>();
        double[] gValores = new double[ny + 1];

        for (int j = 0; j <= ny; j++) {

            // 1: Calcula yj
            double yj = ay + j * hy;

            // 2: Sustituye y = yj en f(x,y) y resuelve la integral en x reutilizando ISimpson13Service
            String fxConYFija = sustituirY(fxy, yj);
            Simpson13 subSistema = new Simpson13();
            subSistema.setFx(fxConYFija);
            subSistema.setA(ax);
            subSistema.setB(bx);
            subSistema.setN(nx);

            Simpson13Solucion solucionX = simpson13Service.resolver(subSistema);
            double gYj = solucionX.getIntegral();
            gValores[j] = gYj;

            // 3: Almacena el paso
            pasos.add(IntegracionMultipleRespuesta.builder()
                    .j(j)
                    .yj(yj)
                    .integralParcialX(gYj)
                    .build());
        }

        // 4: Aplica Simpson 1/3 compuesta directamente sobre los valores g(yj) respecto de y
        double sumaImpares = 0.0;
        double sumaPares = 0.0;
        for (int j = 1; j < ny; j++) {
            if (j % 2 != 0) {
                sumaImpares += gValores[j];
            } else {
                sumaPares += gValores[j];
            }
        }
        double integralFinal = (hy / 3.0) * (gValores[0] + 4 * sumaImpares + 2 * sumaPares + gValores[ny]);

        // 5: Regresa la solución
        return IntegracionMultipleSolucion.builder()
                .pasos(pasos)
                .integralFinal(integralFinal)
                .build();
    }

    private String sustituirY(String fxy, double y) {
        return fxy.replace("y", "(" + y + ")");
    }
}
