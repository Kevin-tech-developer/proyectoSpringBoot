package com.devsenior.aerolinea.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.devsenior.aerolinea.exceptions.PasajeroNotFoundException;
import com.devsenior.aerolinea.model.Pasajero;

@Repository
public class PasajeroRepository {
    private final Map<Long, Pasajero> pasajeros = new HashMap<>();

    public List<Pasajero> findAllPasajeros(){
        return new ArrayList<>(pasajeros.values());
    }

    public Pasajero findPasajeroById(Long id){
        return Optional.ofNullable(pasajeros.get(id))
            .orElseThrow(()-> new PasajeroNotFoundException("pasajero no encontrado"));
            
    }

    public void SavePasajero(Pasajero pasajero){
        pasajeros.put(pasajero.getId(), pasajero);
    }
}
