package com.controlcdt.demo.dto.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioUpdateDTO(
       @NotBlank String nombre,
       @NotBlank String email
) { }
