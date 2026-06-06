package ac.java.rest.services;

import ac.java.rest.dtos.*;
import ac.java.rest.entities.Usuario;
import ac.java.rest.exceptions.UsuarioNotFoundException;
import ac.java.rest.mappers.UsuarioMapper;
import ac.java.rest.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            UsuarioMapper usuarioMapper
    ) {

        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    public UsuarioResponseDTO crearUsuario(UsuarioCreateDTO dto) {

        Usuario usuario = usuarioMapper.createToEntity(dto);

        Usuario guardado = usuarioRepository.save(usuario);

        return usuarioMapper.toResponseDTO(guardado);
    }

    public List<UsuarioResponseDTO> obtenerUsuarios() {

        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toResponseDTO)
                .toList();
    }

    public UsuarioResponseDTO obtenerUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));

        return usuarioMapper.toResponseDTO(usuario);
    }

    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioUpdateDTO dto) {

        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));

        usuarioMapper.updateEntity(dto, usuario);

        Usuario actualizado = usuarioRepository.save(usuario);

        return usuarioMapper.toResponseDTO(actualizado);
    }

    public void eliminarUsuario(Long id) {

        if (!usuarioRepository.existsById(id)) {
            throw new UsuarioNotFoundException(id);
        }

        usuarioRepository.deleteById(id);
    }
}