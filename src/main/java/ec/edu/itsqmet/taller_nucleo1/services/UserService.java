package ec.edu.itsqmet.taller_nucleo1.services;

import ec.edu.itsqmet.taller_nucleo1.models.Role;
import ec.edu.itsqmet.taller_nucleo1.models.User;
import ec.edu.itsqmet.taller_nucleo1.repository.RoleRepository;
import ec.edu.itsqmet.taller_nucleo1.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder; // 👈 interfaz genérica

    // Constructor Injection (recomendado)
    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Guarda un usuario con rol por defecto "ROLE_USER"
     */
    public User save(User user) {
        // Encriptar contraseña
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Verificar si existe el rol USER
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_USER");
                    return roleRepository.save(newRole);
                });

        // Asignar rol al usuario
        user.getRoles().add(userRole);

        return userRepository.save(user);
    }

    /**
     * Guarda un usuario con un rol específico
     */
    public User saveWithRole(User user, String roleName) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Role role = roleRepository.findByName(roleName)
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName(roleName);
                    return roleRepository.save(newRole);
                });

        user.getRoles().add(role);

        return userRepository.save(user);
    }

    /**
     * Busca un usuario por username
     */
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}
