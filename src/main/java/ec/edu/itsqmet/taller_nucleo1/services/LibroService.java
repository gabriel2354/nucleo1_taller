package ec.edu.itsqmet.taller_nucleo1.services;

import ec.edu.itsqmet.taller_nucleo1.models.Libro;
import ec.edu.itsqmet.taller_nucleo1.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepo;

    public LibroService(LibroRepository libroRepo) {
        this.libroRepo = libroRepo;
    }

    // Listar todos los libros
    public List<Libro> listar() {
        return libroRepo.findAll();
    }

    // Guardar o actualizar un libro
    public Libro guardar(Libro libro) {
        return libroRepo.save(libro);
    }

    // Buscar por ID
    public Libro buscarPorId(Long id) {
        return libroRepo.findById(id).orElseThrow(() ->
                new RuntimeException("Libro no encontrado con id: " + id));
    }

    // Eliminar
    public void eliminar(Long id) {
        libroRepo.deleteById(id);
    }
}
