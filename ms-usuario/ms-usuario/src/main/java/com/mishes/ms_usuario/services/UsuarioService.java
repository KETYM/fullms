package com.mishes.ms_usuario.services;
import com.mishes.ms_usuario.dto.UsuarioDTO;
import com.mishes.ms_usuario.model.Usuario;
import com.mishes.ms_usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario guardar(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        // Pasamos los datos del DTO al Modelo
        usuario.setRutUser(dto.getRutUser());
        usuario.setNombreUser(dto.getNombreUser());
        usuario.setApellidoUser(dto.getApellidoUser());
        usuario.setFechaContrato(dto.getFechaContrato());
        usuario.setSalario(dto.getSalario());

        return usuarioRepository.save(usuario);
    }
}