package itses.edu.mx.marg.metodosnumericos.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        log.info("Accediendo a la pantalla de bienvenida (Home)");
        model.addAttribute("mensaje", "Bienvenido a la plataforma de Métodos Numéricos");
        return "home/index";
    }
}