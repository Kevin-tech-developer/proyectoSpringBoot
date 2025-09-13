package com.devsenior.aerolinea.exceptions;

public class PasajeroNotFoundException extends RuntimeException {
    public PasajeroNotFoundException(String mensaje){
        super(mensaje);
    }
}
