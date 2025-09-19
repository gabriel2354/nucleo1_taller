package ec.edu.itsqmet.taller_nucleo1.controllers;

import ec.edu.itsqmet.taller_nucleo1.models.User;
import ec.edu.itsqmet.taller_nucleo1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping("/register")
    public String getFormRegister(@ModelAttribute User user, Authentication authentication){
        if(authentication != null && authentication.isAuthenticated()) {
            return "redirect:/";
        }
        return "register"; // apunta directo a templates/register.html
    }

    @PostMapping("/register")
    public RedirectView registerUser(@ModelAttribute User user){
        try {
            this.service.save(user);
            return new RedirectView("/login"); // redirige al login después del registro
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return new RedirectView("/register?duplicate"); // mensaje si ya existe
        }
    }
}
