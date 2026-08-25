package itses.edu.mx.marg.metodosnumericos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import itses.edu.mx.marg.metodosnumericos.Service.IIntegracionMultipleService;
import itses.edu.mx.marg.metodosnumericos.Service.ISimpson13Service;
import itses.edu.mx.marg.metodosnumericos.Service.ISimpson38Service;
import itses.edu.mx.marg.metodosnumericos.Service.ITrapecioService;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.IntegracionMultipleSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson13Solucion;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Simpson38Solucion;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.Trapecio;
import itses.edu.mx.marg.metodosnumericos.dto.integracion.TrapecioSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/integracion")
public class IntegracionController {

    @Autowired
    private ITrapecioService trapecioService;
    @Autowired
    private ISimpson13Service simpson13Service;
    @Autowired
    private ISimpson38Service simpson38Service;
    @Autowired
    private IIntegracionMultipleService integracionMultipleService;

    // 44.2 Dirección a la vista principal de Integración
    @GetMapping
    public String index() {
        log.info("Accediendo al menú principal de Integración");
        return "views/integracion/index";
    }

    // --- Trapecio ---
    @GetMapping("/trapecio")
    public String trapecio(Model model) {
        log.info("Accediendo al formulario del Método del Trapecio");
        Trapecio nuevo = new Trapecio();
        nuevo.setN(4);
        model.addAttribute("trapecioReq", nuevo);
        return "views/integracion/trapecio/form";
    }

    @PostMapping("/trapecio")
    public String algoritmoTrapecio(@ModelAttribute("trapecioReq") Trapecio request, Model model) {
        log.info("Ejecutando Trapecio para fx = {}, a = {}, b = {}, n = {}",
                request.getFx(), request.getA(), request.getB(), request.getN());
        try {
            TrapecioSolucion solucion = trapecioService.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("trapecioReq", request);
        return "views/integracion/trapecio/solucion";
    }

    // --- Simpson 1/3 ---
    @GetMapping("/simpson13")
    public String simpson13(Model model) {
        log.info("Accediendo al formulario de Simpson 1/3");
        Simpson13 nuevo = new Simpson13();
        nuevo.setN(4);
        model.addAttribute("simpson13Req", nuevo);
        return "views/integracion/simpson13/form";
    }

    @PostMapping("/simpson13")
    public String algoritmoSimpson13(@ModelAttribute("simpson13Req") Simpson13 request, Model model) {
        log.info("Ejecutando Simpson 1/3 para fx = {}, a = {}, b = {}, n = {}",
                request.getFx(), request.getA(), request.getB(), request.getN());
        try {
            Simpson13Solucion solucion = simpson13Service.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("simpson13Req", request);
        return "views/integracion/simpson13/solucion";
    }

    // --- Simpson 3/8 ---
    @GetMapping("/simpson38")
    public String simpson38(Model model) {
        log.info("Accediendo al formulario de Simpson 3/8");
        model.addAttribute("simpson38Req", new Simpson38());
        return "views/integracion/simpson38/form";
    }

    @PostMapping("/simpson38")
    public String algoritmoSimpson38(@ModelAttribute("simpson38Req") Simpson38 request, Model model) {
        log.info("Ejecutando Simpson 3/8 para fx = {}, a = {}, b = {}", request.getFx(), request.getA(), request.getB());
        try {
            Simpson38Solucion solucion = simpson38Service.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("simpson38Req", request);
        return "views/integracion/simpson38/solucion";
    }

    // --- Integración Múltiple (2 variables) ---
    @GetMapping("/multiple")
    public String multiple(Model model) {
        log.info("Accediendo al formulario de Integración Múltiple");
        IntegracionMultiple nuevo = new IntegracionMultiple();
        nuevo.setNx(4);
        nuevo.setNy(4);
        model.addAttribute("multipleReq", nuevo);
        return "views/integracion/multiple/form";
    }

    @PostMapping("/multiple")
    public String algoritmoMultiple(@ModelAttribute("multipleReq") IntegracionMultiple request, Model model) {
        log.info("Ejecutando Integración Múltiple para fxy = {}, nx = {}, ny = {}",
                request.getFxy(), request.getNx(), request.getNy());
        try {
            IntegracionMultipleSolucion solucion = integracionMultipleService.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("multipleReq", request);
        return "views/integracion/multiple/solucion";
    }
}
