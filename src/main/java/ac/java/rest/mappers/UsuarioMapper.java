package ac.java.rest.mappers;

import ac.java.rest.dtos.*;
import ac.java.rest.entities.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario createToEntity(UsuarioCreateDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());
        usuario.setPass(dto.getPass());

        return usuario;
    }

    public UsuarioResponseDTO toResponseDTO(Usuario usuario) {

        UsuarioResponseDTO dto = new UsuarioResponseDTO();

        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());
        dto.setEmail(usuario.getEmail());

        return dto;
    }

    public void updateEntity(UsuarioUpdateDTO dto, Usuario usuario) {

        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());
    }
}