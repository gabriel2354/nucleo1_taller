package ec.edu.itsqmet.taller_nucleo1.repository;

import ec.edu.itsqmet.taller_nucleo1.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {

    // Buscar rol por nombre exacto
    Optional<Role> findByName(String name);

    // Buscar roles que contengan cierta palabra (ejemplo: "ADMIN")
    List<Role> findByNameContainingIgnoreCase(String name);

    // Verificar si un rol existe
    boolean existsByName(String name);
}
