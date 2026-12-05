package com.visiotech.minibancogradle.domain.exception;

import java.util.UUID;

public class CuentaNoEncontradaException extends RuntimeException{

    public CuentaNoEncontradaException(UUID id){
        super("No existe la cuenta :" + id);
    }
}
