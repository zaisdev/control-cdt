package com.controlcdt.demo.controller;

import com.controlcdt.demo.dto.usuario.UsuarioCreateDTO;
import com.controlcdt.demo.dto.usuario.UsuarioPatchDTO;
import com.controlcdt.demo.dto.usuario.UsuarioResponseDTO;
import com.controlcdt.demo.dto.usuario.UsuarioUpdateDTO;
import com.controlcdt.demo.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController (UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> guardar (@RequestBody UsuarioCreateDTO usuarioCreateDTO) {
        UsuarioResponseDTO usuarioCreado = usuarioService.crearUsuario(usuarioCreateDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(usuarioCreado.id())
                .toUri();

        return ResponseEntity.created(location)
                .body(usuarioCreado);
    }
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> obtenerTodos () {
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorId (@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> modificarUsuario(
            @PathVariable Long id,
            @RequestBody UsuarioUpdateDTO usuarioUpdateDTO)
    {
        return ResponseEntity.ok(usuarioService.actualizar(id, usuarioUpdateDTO));
    }

}
