package com.controlcdt.demo.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioCreateDTO(
        @NotBlank String nombre,
        @NotBlank String identificacion,
        @Email String email,

        @NotBlank
        @Size(min = 8)
        String clave


) { }
