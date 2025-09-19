package ec.edu.itsqmet.taller_nucleo1.repository;

import ec.edu.itsqmet.taller_nucleo1.models.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {}
