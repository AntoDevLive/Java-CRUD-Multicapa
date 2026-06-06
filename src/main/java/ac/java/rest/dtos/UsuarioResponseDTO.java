package ac.java.rest.dtos;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

    private Long id;

    private String username;

    private String email;
}