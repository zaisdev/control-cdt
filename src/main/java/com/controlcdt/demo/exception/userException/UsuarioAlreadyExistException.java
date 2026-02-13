package com.controlcdt.demo.exception.userException;

public class UsuarioAlreadyExistException extends RuntimeException {

    public UsuarioAlreadyExistException (String id) {

        super("Usuario ya existe en la base de datos idUser: " + id);
    }
}
