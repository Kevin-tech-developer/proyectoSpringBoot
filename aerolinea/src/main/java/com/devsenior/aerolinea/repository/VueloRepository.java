package com.devsenior.aerolinea.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.devsenior.aerolinea.model.Vuelo;

@Repository
public class VueloRepository {
    private final Map<Long, Vuelo> vuelos =  new HashMap<>();

    public List<Vuelo> findAll(){
        return new ArrayList<>(vuelos.values());
    }

    public Vuelo findById(Long id){
        return vuelos.get(id); 
    }

    public Vuelo save(Vuelo vuelo){
        vuelos.put(vuelo.getId(), vuelo);
        return vuelo;
    }

    public void deleteById(Long id){
        vuelos.remove(id);
    }


}
