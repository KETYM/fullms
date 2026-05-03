package com.mishes.ms_usuario.repository;
import com.mishes.ms_usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
//JPA hace el crud automatico
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Añadimos un método extra para buscar por RUT, que será muy útil
    Optional<Usuario> findByRutUser(String rutUser);
}