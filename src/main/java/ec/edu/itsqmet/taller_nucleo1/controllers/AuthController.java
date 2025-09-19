package ec.edu.itsqmet.taller_nucleo1.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String getFormAuth() {
        return "auth/login"; // apunta a templates/auth/login.html
    }


    @GetMapping("/")
    public String home() {
        return "redirect:/libros"; // redirige a la lista de libros
    }


    @GetMapping("/logout")
    public String logout(HttpServletRequest request) throws ServletException {
        request.logout();
        return "redirect:/login?logout";
    }
}
