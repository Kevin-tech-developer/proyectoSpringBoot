package com.devsenior.aerolinea.exceptions;

public class VueloNotFoundException extends RuntimeException{
    public VueloNotFoundException(String mensaje){
        super(mensaje);
    }
}
