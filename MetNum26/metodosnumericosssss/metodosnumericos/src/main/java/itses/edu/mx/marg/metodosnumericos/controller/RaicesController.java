package itses.edu.mx.marg.metodosnumericos.controller;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
// BUG FIX: Agregué importación faltante de Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import itses.edu.mx.marg.metodosnumericos.dto.raices.Biseccion;
import itses.edu.mx.marg.metodosnumericos.dto.raices.BiseccionRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.raices.ReglaFalsa;
import itses.edu.mx.marg.metodosnumericos.dto.raices.ReglaFalsaRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijo;
import itses.edu.mx.marg.metodosnumericos.dto.raices.PuntoFijoRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphson;
import itses.edu.mx.marg.metodosnumericos.dto.raices.NewtonRaphsonRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.raices.Secante;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificada;
import itses.edu.mx.marg.metodosnumericos.dto.raices.SecanteModificadaRespuesta;
import itses.edu.mx.marg.metodosnumericos.Service.BiseccionService;
import itses.edu.mx.marg.metodosnumericos.Service.ReglaFalsaService;
import itses.edu.mx.marg.metodosnumericos.Service.IPuntoFijoService;
import itses.edu.mx.marg.metodosnumericos.Service.INewtonRaphsonService;
import itses.edu.mx.marg.metodosnumericos.Service.ISecanteService;
import itses.edu.mx.marg.metodosnumericos.Service.ISecanteModificadaService;


@Slf4j
@Controller
@RequestMapping("/raices")
public class RaicesController {
    // BUG FIX: Agregué inyección de dependencia faltante para BiseccionService
    @Autowired
    private BiseccionService biseccionService;
    @Autowired
    private ReglaFalsaService reglaFalsaService;
    @Autowired
    private IPuntoFijoService puntoFijoService;
    @Autowired
    private INewtonRaphsonService newtonRaphsonService;
    @Autowired
    private ISecanteService secanteService;
    @Autowired
    private ISecanteModificadaService secanteModificadaService;

    // 2.3 Dirección a la vista principal de raíces
    @GetMapping
    public String index() {
        log.info("Accediendo al menú principal de Raíces de Ecuaciones");
        return "views/raices/index";
    }

    // 2.4 Controladores para métodos cerrados
    // Muestra el formulario vacío
    @GetMapping("/biseccion")
    public String biseccionGet(Model model) {
        log.info("Accediendo al formulario del Método de Bisección");
        model.addAttribute("biseccion", new Biseccion());
        return "views/raices/biseccion";
    }

    // Procesa el cálculo y retorna los resultados
    @PostMapping("/biseccion")
    public String biseccionPost(@ModelAttribute Biseccion biseccion, Model model) {
        log.info("Ejecutando cálculo de Bisección para f(x) = {}", biseccion.getFuncion());
        try {
            List<BiseccionRespuesta> resultados = biseccionService.calcular(biseccion);
            model.addAttribute("resultados", resultados);
            model.addAttribute("raizFinal", resultados.get(resultados.size() - 1).getXr());
        } catch (IllegalArgumentException e) {
            // Captura el error si no hay cambio de signo
            model.addAttribute("errorMsj", e.getMessage());
        }

        // Retornamos el objeto para que el formulario conserve los datos tecleados
        model.addAttribute("biseccion", biseccion);
        return "views/raices/biseccion";
    }

    @GetMapping("/regla-falsa")
public String reglaFalsa(Model model) {

    log.info("Accediendo al formulario del Método de Regla Falsa");

    model.addAttribute("reglaFalsaReq", new ReglaFalsa());

    return "views/raices/reglafalsa/form";
}

@PostMapping("/regla-falsa")
public String algoritmoReglaFalsa(
        @ModelAttribute("reglaFalsaReq") ReglaFalsa request,
        Model model) {

    log.info("Ejecutando cálculo de Regla Falsa para f(x) = {}", request.getFx());

    try {

        List<ReglaFalsaRespuesta> resultados =
                    reglaFalsaService.reglaFalsa(request);
        if (!resultados.isEmpty()) {

            model.addAttribute(
                    "raizFinal",
                    resultados.get(resultados.size() - 1).getXr());

        }

    } catch (IllegalArgumentException e) {

        model.addAttribute("errorMsj", e.getMessage());

    }

    model.addAttribute("reglaFalsaReq", request);

    return "views/raices/reglafalsa/solucion";
}

    // 2.4 Controladores para métodos abiertos

    // --- Punto Fijo ---
    @GetMapping("/punto-fijo")
    public String puntoFijo(Model model) {
        log.info("Accediendo al formulario del Método de Iteración de Punto Fijo");
        model.addAttribute("puntoFijoReq", new PuntoFijo());
        return "views/raices/puntofijo/form";
    }

    @PostMapping("/punto-fijo")
    public String algoritmoPuntoFijo(@ModelAttribute("puntoFijoReq") PuntoFijo request, Model model) {
        log.info("Ejecutando cálculo de Punto Fijo para g(x) = {}, x0 = {}, er = {}, maxIteraciones = {}",
                request.getGx(), request.getX0(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<PuntoFijoRespuesta> resultados = puntoFijoService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                model.addAttribute("raizFinal", resultados.get(resultados.size() - 1).getXiSiguiente());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("puntoFijoReq", request);
        return "views/raices/puntofijo/solucion";
    }

    // --- Newton-Raphson ---
    @GetMapping("/newton-raphson")
    public String newtonRaphson(Model model) {
        log.info("Accediendo al formulario del Método de Newton Raphson");
        model.addAttribute("newtonRaphsonReq", new NewtonRaphson());
        return "views/raices/newtonraphson/form";
    }

    @PostMapping("/newton-raphson")
    public String algoritmoNewtonRaphson(@ModelAttribute("newtonRaphsonReq") NewtonRaphson request, Model model) {
        log.info("Ejecutando cálculo de Newton-Raphson para f(x) = {}, x0 = {}, er = {}, maxIteraciones = {}",
                request.getFx(), request.getX0(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<NewtonRaphsonRespuesta> resultados = newtonRaphsonService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                model.addAttribute("raizFinal", resultados.get(resultados.size() - 1).getXiSiguiente());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("newtonRaphsonReq", request);
        return "views/raices/newtonraphson/solucion";
    }

    // --- Secante ---
    @GetMapping("/secante")
    public String secante(Model model) {
        log.info("Accediendo al formulario del Método de la Secante");
        model.addAttribute("secanteReq", new Secante());
        return "views/raices/secante/form";
    }

    @PostMapping("/secante")
    public String algoritmoSecante(@ModelAttribute("secanteReq") Secante request, Model model) {
        log.info("Ejecutando cálculo de Secante para f(x) = {}, x0 = {}, x1 = {}, er = {}, maxIteraciones = {}",
                request.getFx(), request.getX0(), request.getX1(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<SecanteRespuesta> resultados = secanteService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                model.addAttribute("raizFinal", resultados.get(resultados.size() - 1).getX2());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("secanteReq", request);
        return "views/raices/secante/solucion";
    }

    // --- Secante Modificada ---
    @GetMapping("/secante-modificada")
    public String secanteModificada(Model model) {
        log.info("Accediendo al formulario del Método de la Secante Modificada");
        SecanteModificada nuevo = new SecanteModificada();
        nuevo.setDelta(0.01); // valor sugerido por defecto
        model.addAttribute("secanteModificadaReq", nuevo);
        return "views/raices/secantemodificada/form";
    }

    @PostMapping("/secante-modificada")
    public String algoritmoSecanteModificada(@ModelAttribute("secanteModificadaReq") SecanteModificada request, Model model) {
        log.info("Ejecutando cálculo de Secante Modificada para f(x) = {}, x0 = {}, delta = {}, er = {}, maxIteraciones = {}",
                request.getFx(), request.getX0(), request.getDelta(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<SecanteModificadaRespuesta> resultados = secanteModificadaService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                model.addAttribute("raizFinal", resultados.get(resultados.size() - 1).getXiSiguiente());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("secanteModificadaReq", request);
        return "views/raices/secantemodificada/solucion";
    }

}
