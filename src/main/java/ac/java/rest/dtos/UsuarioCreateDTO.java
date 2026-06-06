package ac.java.rest.dtos;

import lombok.Data;

@Data
public class UsuarioCreateDTO {

    private String username;

    private String email;

    private String pass;
}