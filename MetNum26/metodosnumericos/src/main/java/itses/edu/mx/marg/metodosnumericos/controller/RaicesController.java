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
import itses.edu.mx.marg.metodosnumericos.Service.BiseccionService;

@Slf4j
@Controller
@RequestMapping("/raices")
public class RaicesController {
	// BUG FIX: Agregué inyección de dependencia faltante para BiseccionService
	@Autowired
	private BiseccionService biseccionService;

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
    public String reglaFalsa() {
        log.info("Accediendo a Método de la Regla Falsa");
        return "views/raices/empty";
    }

    // 2.4 Controladores para métodos abiertos
    @GetMapping("/punto-fijo")
    public String puntoFijo() {
        log.info("Accediendo a Método de Iteración de Punto Fijo");
        return "views/raices/empty";
    }

    @GetMapping("/newton-raphson")
    public String newtonRaphson() {
        log.info("Accediendo a Método de Newton Raphson");
        return "views/raices/empty";
    }

    @GetMapping("/secante")
    public String secante() {
        log.info("Accediendo a Método de la Secante");
        return "views/raices/empty";
    }

    @GetMapping("/secante-modificada")
    public String secanteModificada() {
        log.info("Accediendo a Método de la Secante Modificada");
        return "views/raices/empty";
    }

} 
    

