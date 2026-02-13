package com.controlcdt.demo.service;

import com.controlcdt.demo.dto.usuario.UsuarioCreateDTO;
import com.controlcdt.demo.dto.usuario.UsuarioResponseDTO;
import com.controlcdt.demo.dto.usuario.UsuarioUpdateDTO;
import com.controlcdt.demo.entities.UsuarioEntity;
import com.controlcdt.demo.exception.userException.UsuarioAlreadyExistException;
import com.controlcdt.demo.exception.userException.UsuarioNotFoundException;
import com.controlcdt.demo.mappers.usuario.MapperUsuario;
import com.controlcdt.demo.repository.IUsuarioPersistence;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Transactional
@Service
public class UsuarioService {

    private final IUsuarioPersistence usuarioPersistence;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(IUsuarioPersistence usuarioPersistence, PasswordEncoder passwordEncoder)
    {
        this.usuarioPersistence = usuarioPersistence;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO crearUsuario (UsuarioCreateDTO usuario) {

        if(usuarioPersistence.findByIdentificacion(usuario.identificacion()).isPresent()) {
            throw new UsuarioAlreadyExistException(usuario.identificacion());
        }

        UsuarioEntity usuarioEntity = MapperUsuario.toEntity(usuario);

        String claveHas = passwordEncoder.encode(usuario.clave());

        usuarioEntity.guardarClaveHash(claveHas);

         return MapperUsuario.toDto(usuarioPersistence.save(usuarioEntity));
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> obtenerTodos () {
        return usuarioPersistence.findAll()
                .stream()
                .map(MapperUsuario::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO obtenerPorId (Long id) {
        UsuarioEntity usuario = usuarioPersistence.findById(id).
                orElseThrow(() -> new UsuarioNotFoundException(id));

        return MapperUsuario.toDto(usuario);
    }

    public UsuarioResponseDTO actualizar (Long id, UsuarioUpdateDTO usuarioUpdateDTO) {
        UsuarioEntity usuarioExistente = usuarioPersistence.findById(id)
                .orElseThrow(() ->
                    new UsuarioNotFoundException(id)
                );
        MapperUsuario.update(usuarioUpdateDTO, usuarioExistente);
        return MapperUsuario.toDto(usuarioExistente);
    }

    public void eliminarUsuario (Long id) {
        if(!usuarioPersistence.existsById(id)){
            throw new UsuarioNotFoundException(id);
        }
        usuarioPersistence.deleteById(id);
    }
}
