package org.example.todolist.service;

import jakarta.validation.Valid;
import org.example.todolist.dto.UsuarioDTO;
import org.example.todolist.entities.Usuario;
import org.example.todolist.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public UsuarioDTO criarUsuario(UsuarioDTO dto) {
        Usuario user = new Usuario(dto);
        usuarioRepository.save(user);
        UsuarioDTO udto = new UsuarioDTO(user);
        return udto;
    }
}