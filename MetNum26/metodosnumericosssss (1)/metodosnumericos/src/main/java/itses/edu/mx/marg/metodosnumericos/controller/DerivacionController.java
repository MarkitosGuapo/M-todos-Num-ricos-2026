package itses.edu.mx.marg.metodosnumericos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import itses.edu.mx.marg.metodosnumericos.Service.IDerivacionService;
import itses.edu.mx.marg.metodosnumericos.dto.derivacion.Derivacion;
import itses.edu.mx.marg.metodosnumericos.dto.derivacion.DerivacionRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/derivacion")
public class DerivacionController {

    @Autowired
    private IDerivacionService derivacionService;

    // 41.2 Dirección a la vista principal de Derivación
    @GetMapping
    public String index() {
        log.info("Accediendo al menú principal de Derivación");
        return "views/derivacion/index";
    }

    @GetMapping("/calcular")
    public String calcular(Model model) {
        log.info("Accediendo al formulario de Diferenciación Numérica");
        Derivacion nuevo = new Derivacion();
        nuevo.setH(0.1);
        model.addAttribute("derivacionReq", nuevo);
        return "views/derivacion/form";
    }

    @PostMapping("/calcular")
    public String algoritmoDerivacion(@ModelAttribute("derivacionReq") Derivacion request, Model model) {
        log.info("Ejecutando Diferenciación Numérica para fx = {}, x = {}, h = {}",
                request.getFx(), request.getX(), request.getH());
        try {
            List<DerivacionRespuesta> resultados = derivacionService.resolver(request);
            model.addAttribute("resultados", resultados);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("derivacionReq", request);
        return "views/derivacion/solucion";
    }
}
