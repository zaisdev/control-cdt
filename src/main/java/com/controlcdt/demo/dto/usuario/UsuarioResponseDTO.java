package com.controlcdt.demo.dto.usuario;

public record UsuarioResponseDTO(
        Long id,
        String nombre,
        String identificacion,
        String email
) { }
