package itses.edu.mx.marg.metodosnumericos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import itses.edu.mx.marg.metodosnumericos.Service.IDeterminanteService;
import itses.edu.mx.marg.metodosnumericos.Service.IEliminacionGaussianaService;
import itses.edu.mx.marg.metodosnumericos.Service.IGaussJordanService;
import itses.edu.mx.marg.metodosnumericos.Service.IGaussSeidelService;
import itses.edu.mx.marg.metodosnumericos.Service.IJacobiService;
import itses.edu.mx.marg.metodosnumericos.Service.INewtonRaphsonSistemaService;
import itses.edu.mx.marg.metodosnumericos.Service.IPuntoFijoSistemaService;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Determinante;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.DeterminanteRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussiana;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.EliminacionGaussianaSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordan;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussJordanSolucion;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidel;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.GaussSeidelRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.Jacobi;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.JacobiRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.NewtonRaphsonSistemaRespuesta;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistema;
import itses.edu.mx.marg.metodosnumericos.dto.sistemas.PuntoFijoSistemaRespuesta;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/sistemas")
public class SistemasController {

    @Autowired
    private IDeterminanteService determinanteService;
    @Autowired
    private IEliminacionGaussianaService eliminacionGaussianaService;
    @Autowired
    private IGaussJordanService gaussJordanService;
    @Autowired
    private IJacobiService jacobiService;
    @Autowired
    private IGaussSeidelService gaussSeidelService;
    @Autowired
    private IPuntoFijoSistemaService puntoFijoSistemaService;
    @Autowired
    private INewtonRaphsonSistemaService newtonRaphsonSistemaService;

    // 15.2 Dirección a la vista principal de Sistemas de Ecuaciones
    @GetMapping
    public String index() {
        log.info("Accediendo al menú principal de Sistemas de Ecuaciones");
        return "views/sistemas/index";
    }

    // --- Determinantes ---
    @GetMapping("/determinante")
    public String determinante(Model model) {
        log.info("Accediendo al formulario de Determinantes");
        Determinante nuevo = new Determinante();
        nuevo.setN(3);
        model.addAttribute("determinanteReq", nuevo);
        return "views/sistemas/determinante/form";
    }

    @PostMapping("/determinante")
    public String algoritmoDeterminante(@ModelAttribute("determinanteReq") Determinante request, Model model) {
        log.info("Ejecutando cálculo de Determinante para n = {}", request.getN());
        try {
            List<DeterminanteRespuesta> resultados = determinanteService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                model.addAttribute("determinanteFinal", resultados.get(resultados.size() - 1).getDeterminanteParcial());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("determinanteReq", request);
        return "views/sistemas/determinante/solucion";
    }

    // --- Eliminación Gaussiana ---
    @GetMapping("/gauss")
    public String gauss(Model model) {
        log.info("Accediendo al formulario de Eliminación Gaussiana");
        EliminacionGaussiana nuevo = new EliminacionGaussiana();
        nuevo.setN(3);
        model.addAttribute("gaussReq", nuevo);
        return "views/sistemas/gauss/form";
    }

    @PostMapping("/gauss")
    public String algoritmoGauss(@ModelAttribute("gaussReq") EliminacionGaussiana request, Model model) {
        log.info("Ejecutando cálculo de Eliminación Gaussiana para n = {}", request.getN());
        try {
            EliminacionGaussianaSolucion solucion = eliminacionGaussianaService.resolver(request);
            model.addAttribute("pasos", solucion.getPasos());
            model.addAttribute("solucion", solucion.getSolucion());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("gaussReq", request);
        return "views/sistemas/gauss/solucion";
    }

    // --- Gauss-Jordan ---
    @GetMapping("/gauss-jordan")
    public String gaussJordan(Model model) {
        log.info("Accediendo al formulario de Gauss-Jordan");
        GaussJordan nuevo = new GaussJordan();
        nuevo.setN(3);
        model.addAttribute("gaussJordanReq", nuevo);
        return "views/sistemas/gaussjordan/form";
    }

    @PostMapping("/gauss-jordan")
    public String algoritmoGaussJordan(@ModelAttribute("gaussJordanReq") GaussJordan request, Model model) {
        log.info("Ejecutando cálculo de Gauss-Jordan para n = {}", request.getN());
        try {
            GaussJordanSolucion solucion = gaussJordanService.resolver(request);
            model.addAttribute("pasos", solucion.getPasos());
            model.addAttribute("solucion", solucion.getSolucion());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("gaussJordanReq", request);
        return "views/sistemas/gaussjordan/solucion";
    }

    // --- Jacobi ---
    @GetMapping("/jacobi")
    public String jacobi(Model model) {
        log.info("Accediendo al formulario de Jacobi");
        Jacobi nuevo = new Jacobi();
        nuevo.setN(3);
        model.addAttribute("jacobiReq", nuevo);
        return "views/sistemas/jacobi/form";
    }

    @PostMapping("/jacobi")
    public String algoritmoJacobi(@ModelAttribute("jacobiReq") Jacobi request, Model model) {
        log.info("Ejecutando cálculo de Jacobi para n = {}, er = {}, maxIteraciones = {}",
                request.getN(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<JacobiRespuesta> resultados = jacobiService.resolver(request);
            model.addAttribute("resultados", resultados);
            model.addAttribute("n", request.getN());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("jacobiReq", request);
        return "views/sistemas/jacobi/solucion";
    }

    // --- Gauss-Seidel ---
    @GetMapping("/gauss-seidel")
    public String gaussSeidel(Model model) {
        log.info("Accediendo al formulario de Gauss-Seidel");
        GaussSeidel nuevo = new GaussSeidel();
        nuevo.setN(3);
        model.addAttribute("gaussSeidelReq", nuevo);
        return "views/sistemas/gaussseidel/form";
    }

    @PostMapping("/gauss-seidel")
    public String algoritmoGaussSeidel(@ModelAttribute("gaussSeidelReq") GaussSeidel request, Model model) {
        log.info("Ejecutando cálculo de Gauss-Seidel para n = {}, er = {}, maxIteraciones = {}",
                request.getN(), request.getEr(), request.getMaximoIteraciones());
        try {
            List<GaussSeidelRespuesta> resultados = gaussSeidelService.resolver(request);
            model.addAttribute("resultados", resultados);
            model.addAttribute("n", request.getN());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("gaussSeidelReq", request);
        return "views/sistemas/gaussseidel/solucion";
    }

    // --- Punto Fijo (sistema 2x2 no lineal) ---
    @GetMapping("/punto-fijo")
    public String puntoFijo(Model model) {
        log.info("Accediendo al formulario de Punto Fijo (sistemas)");
        model.addAttribute("puntoFijoSistemaReq", new PuntoFijoSistema());
        return "views/sistemas/puntofijo/form";
    }

    @PostMapping("/punto-fijo")
    public String algoritmoPuntoFijo(@ModelAttribute("puntoFijoSistemaReq") PuntoFijoSistema request, Model model) {
        log.info("Ejecutando cálculo de Punto Fijo (sistemas) para g1 = {}, g2 = {}, x0 = {}, y0 = {}",
                request.getG1(), request.getG2(), request.getX0(), request.getY0());
        try {
            List<PuntoFijoSistemaRespuesta> resultados = puntoFijoSistemaService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                PuntoFijoSistemaRespuesta ultima = resultados.get(resultados.size() - 1);
                model.addAttribute("xFinal", ultima.getXiSiguiente());
                model.addAttribute("yFinal", ultima.getYiSiguiente());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("puntoFijoSistemaReq", request);
        return "views/sistemas/puntofijo/solucion";
    }

    // --- Newton-Raphson (sistema 2x2 no lineal) ---
    @GetMapping("/newton-raphson")
    public String newtonRaphson(Model model) {
        log.info("Accediendo al formulario de Newton-Raphson (sistemas)");
        model.addAttribute("newtonRaphsonSistemaReq", new NewtonRaphsonSistema());
        return "views/sistemas/newtonraphson/form";
    }

    @PostMapping("/newton-raphson")
    public String algoritmoNewtonRaphson(@ModelAttribute("newtonRaphsonSistemaReq") NewtonRaphsonSistema request, Model model) {
        log.info("Ejecutando cálculo de Newton-Raphson (sistemas) para f1 = {}, f2 = {}, x0 = {}, y0 = {}",
                request.getF1(), request.getF2(), request.getX0(), request.getY0());
        try {
            List<NewtonRaphsonSistemaRespuesta> resultados = newtonRaphsonSistemaService.resolver(request);
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty()) {
                NewtonRaphsonSistemaRespuesta ultima = resultados.get(resultados.size() - 1);
                model.addAttribute("xFinal", ultima.getXiSiguiente());
                model.addAttribute("yFinal", ultima.getYiSiguiente());
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsj", e.getMessage());
        }
        model.addAttribute("newtonRaphsonSistemaReq", request);
        return "views/sistemas/newtonraphson/solucion";
    }
}
