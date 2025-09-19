package ec.edu.itsqmet.taller_nucleo1.controllers;

import ec.edu.itsqmet.taller_nucleo1.models.Libro;
import ec.edu.itsqmet.taller_nucleo1.services.LibroService;
import ec.edu.itsqmet.taller_nucleo1.repository.CategoriaRepository;
import ec.edu.itsqmet.taller_nucleo1.repository.AutorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;
    private final CategoriaRepository categoriaRepo;
    private final AutorRepository autorRepo;

    public LibroController(LibroService libroService,
                           CategoriaRepository categoriaRepo,
                           AutorRepository autorRepo) {
        this.libroService = libroService;
        this.categoriaRepo = categoriaRepo;
        this.autorRepo = autorRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("libros", libroService.listar());
        return "libros/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("autores", autorRepo.findAll());
        return "libros/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute Libro libro) {
        // recuperar autor y categoría desde la BD
        libro.setAutor(autorRepo.findById(libro.getAutor().getId()).orElseThrow());
        libro.setCategoria(categoriaRepo.findById(libro.getCategoria().getId()).orElseThrow());

        libroService.guardar(libro);
        return "redirect:/libros";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("libro", libroService.buscarPorId(id));
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("autores", autorRepo.findAll());
        return "libros/form";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return "redirect:/libros";
    }
}
