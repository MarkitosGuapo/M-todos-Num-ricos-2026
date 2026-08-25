package itses.edu.mx.marg.metodosnumericos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import itses.edu.mx.marg.metodosnumericos.Service.ILagrangeService;
import itses.edu.mx.marg.metodosnumericos.Service.INewtonInterpolacionService;
import itses.edu.mx.marg.metodosnumericos.Service.IRegresionLinealMultipleService;
import itses.edu.mx.marg.metodosnumericos.Service.IRegresionLinealService;
import itses.edu.mx.marg.metodosnumericos.Service.IRegresionPolinomialService;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.Lagrange;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.LagrangeSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.NewtonInterpolacionSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLineal;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultiple;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealMultipleSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionLinealSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomial;
import itses.edu.mx.marg.metodosnumericos.dto.ajuste.RegresionPolinomialSolucion;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/ajuste")
public class AjusteCurvasController {

    @Autowired
    private INewtonInterpolacionService newtonInterpolacionService;
    @Autowired
    private ILagrangeService lagrangeService;
    @Autowired
    private IRegresionLinealService regresionLinealService;
    @Autowired
    private IRegresionPolinomialService regresionPolinomialService;
    @Autowired
    private IRegresionLinealMultipleService regresionLinealMultipleService;

    // 30.2 Dirección a la vista principal de Ajuste de Curvas
    @GetMapping
    public String index() {
        log.info("Accediendo al menú principal de Ajuste de Curvas");
        return "views/ajuste/index";
    }

    // --- Diferencias Divididas de Newton ---
    @GetMapping("/newton-interpolacion")
    public String newtonInterpolacion(Model model) {
        log.info("Accediendo al formulario de Diferencias Divididas de Newton");
        NewtonInterpolacion nuevo = new NewtonInterpolacion();
        nuevo.setN(3);
        model.addAttribute("newtonInterpolacionReq", nuevo);
        return "views/ajuste/newton/form";
    }

    @PostMapping("/newton-interpolacion")
    public String algoritmoNewtonInterpolacion(@ModelAttribute("newtonInterpolacionReq") NewtonInterpolacion request, Model model) {
        log.info("Ejecutando Diferencias Divididas de Newton para n = {}, xEvaluar = {}", request.getN(), request.getXEvaluar());
        try {
            NewtonInterpolacionSolucion solucion = newtonInterpolacionService.resolver(request);
            model.addAttribute("coeficientes", solucion.getCoeficientes());
            model.addAttribute("polinomio", solucion.getPolinomio());
            model.addAttribute("yEstimado", solucion.getYEstimado());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("newtonInterpolacionReq", request);
        return "views/ajuste/newton/solucion";
    }

    // --- Lagrange ---
    @GetMapping("/lagrange")
    public String lagrange(Model model) {
        log.info("Accediendo al formulario de Lagrange");
        Lagrange nuevo = new Lagrange();
        nuevo.setN(3);
        model.addAttribute("lagrangeReq", nuevo);
        return "views/ajuste/lagrange/form";
    }

    @PostMapping("/lagrange")
    public String algoritmoLagrange(@ModelAttribute("lagrangeReq") Lagrange request, Model model) {
        log.info("Ejecutando Lagrange para n = {}, xEvaluar = {}", request.getN(), request.getXEvaluar());
        try {
            LagrangeSolucion solucion = lagrangeService.resolver(request);
            model.addAttribute("terminos", solucion.getTerminos());
            model.addAttribute("yEstimado", solucion.getYEstimado());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("lagrangeReq", request);
        return "views/ajuste/lagrange/solucion";
    }

    // --- Regresión Lineal ---
    @GetMapping("/regresion-lineal")
    public String regresionLineal(Model model) {
        log.info("Accediendo al formulario de Regresión Lineal");
        RegresionLineal nuevo = new RegresionLineal();
        nuevo.setN(5);
        model.addAttribute("regresionLinealReq", nuevo);
        return "views/ajuste/regresionlineal/form";
    }

    @PostMapping("/regresion-lineal")
    public String algoritmoRegresionLineal(@ModelAttribute("regresionLinealReq") RegresionLineal request, Model model) {
        log.info("Ejecutando Regresión Lineal para n = {}", request.getN());
        try {
            RegresionLinealSolucion solucion = regresionLinealService.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("regresionLinealReq", request);
        return "views/ajuste/regresionlineal/solucion";
    }

    // --- Regresión Polinomial ---
    @GetMapping("/regresion-polinomial")
    public String regresionPolinomial(Model model) {
        log.info("Accediendo al formulario de Regresión Polinomial");
        RegresionPolinomial nuevo = new RegresionPolinomial();
        nuevo.setN(5);
        nuevo.setGrado(2);
        model.addAttribute("regresionPolinomialReq", nuevo);
        return "views/ajuste/regresionpolinomial/form";
    }

    @PostMapping("/regresion-polinomial")
    public String algoritmoRegresionPolinomial(@ModelAttribute("regresionPolinomialReq") RegresionPolinomial request, Model model) {
        log.info("Ejecutando Regresión Polinomial para n = {}, grado = {}", request.getN(), request.getGrado());
        try {
            RegresionPolinomialSolucion solucion = regresionPolinomialService.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("regresionPolinomialReq", request);
        return "views/ajuste/regresionpolinomial/solucion";
    }

    // --- Regresión Lineal Múltiple (2 variables) ---
    @GetMapping("/regresion-multiple")
    public String regresionMultiple(Model model) {
        log.info("Accediendo al formulario de Regresión Lineal Múltiple");
        RegresionLinealMultiple nuevo = new RegresionLinealMultiple();
        nuevo.setN(5);
        model.addAttribute("regresionMultipleReq", nuevo);
        return "views/ajuste/regresionmultiple/form";
    }

    @PostMapping("/regresion-multiple")
    public String algoritmoRegresionMultiple(@ModelAttribute("regresionMultipleReq") RegresionLinealMultiple request, Model model) {
        log.info("Ejecutando Regresión Lineal Múltiple para n = {}", request.getN());
        try {
            RegresionLinealMultipleSolucion solucion = regresionLinealMultipleService.resolver(request);
            model.addAttribute("solucion", solucion);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("regresionMultipleReq", request);
        return "views/ajuste/regresionmultiple/solucion";
    }
}
