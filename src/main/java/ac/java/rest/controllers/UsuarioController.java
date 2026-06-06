package ac.java.rest.controllers;

import ac.java.rest.dtos.*;
import ac.java.rest.services.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {

        this.usuarioService = usuarioService;
    }

    @PostMapping
    public UsuarioResponseDTO crearUsuario(@RequestBody UsuarioCreateDTO dto) {

        return usuarioService.crearUsuario(dto);
    }

    @GetMapping
    public List<UsuarioResponseDTO> obtenerUsuarios() {

        return usuarioService.obtenerUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO obtenerUsuario(@PathVariable Long id) {

        return usuarioService.obtenerUsuario(id);
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO actualizarUsuario(@PathVariable Long id, @RequestBody UsuarioUpdateDTO dto) {

        return usuarioService.actualizarUsuario(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable Long id) {

        usuarioService.eliminarUsuario(id);
    }
}