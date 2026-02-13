package com.controlcdt.demo.mappers.usuario;

import com.controlcdt.demo.dto.usuario.UsuarioCreateDTO;
import com.controlcdt.demo.dto.usuario.UsuarioPatchDTO;
import com.controlcdt.demo.dto.usuario.UsuarioResponseDTO;
import com.controlcdt.demo.dto.usuario.UsuarioUpdateDTO;
import com.controlcdt.demo.entities.UsuarioEntity;

public class MapperUsuario {

    private MapperUsuario() {
    }

    public static UsuarioResponseDTO toDto (UsuarioEntity usuarioEntity) {

        return new UsuarioResponseDTO(
                usuarioEntity.getId(),
                usuarioEntity.getNombre(),
                usuarioEntity.getIdentificacion(),
                usuarioEntity.getEmail()
        );
    }

    public static UsuarioEntity toEntity (UsuarioCreateDTO usuarioCreateDTO) {

        return new UsuarioEntity(
                usuarioCreateDTO.nombre(),
                usuarioCreateDTO.identificacion(),
                usuarioCreateDTO.email()
        );
    }

    public static void update (UsuarioUpdateDTO usuarioUpdateDTO, UsuarioEntity usuarioEntity) {
            usuarioEntity.setNombre(usuarioUpdateDTO.nombre());
            usuarioEntity.setEmail(usuarioUpdateDTO.email());
        }

    public static void patchUser (
            UsuarioPatchDTO usuarioPatchDTO,
            UsuarioEntity usuarioEntity
    )
    {
        if (usuarioPatchDTO.nombre() != null) {
            usuarioEntity.setNombre(usuarioPatchDTO.nombre());
        }
        if (usuarioPatchDTO.email() != null) {
            usuarioEntity.setEmail(usuarioPatchDTO.email());
        }
    }
}
