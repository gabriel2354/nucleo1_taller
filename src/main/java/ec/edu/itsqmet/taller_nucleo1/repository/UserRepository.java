package ec.edu.itsqmet.taller_nucleo1.repository;

import ec.edu.itsqmet.taller_nucleo1.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Buscar usuario por username (login)
    Optional<User> findByUsername(String username);

    // Buscar usuario por email (útil en registro/login alternativo)
    Optional<User> findByEmail(String email);

    // Verificar si existe un usuario con username
    boolean existsByUsername(String username);

    // Verificar si existe un usuario con email
    boolean existsByEmail(String email);
}
