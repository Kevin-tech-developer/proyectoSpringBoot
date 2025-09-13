package com.devsenior.aerolinea.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.devsenior.aerolinea.exceptions.VueloNoDisponibleExceptiom;
import com.devsenior.aerolinea.exceptions.VueloNotFoundException;
import com.devsenior.aerolinea.model.Vuelo;
import com.devsenior.aerolinea.repository.VueloRepository;

@Service
public class VueloServiceImpl {
    private final VueloRepository repository;

    public VueloServiceImpl(VueloRepository repository){
        this.repository = repository;
    }

    public List<Vuelo> getVuelos(){
        return repository.findAll();
    }

    public Vuelo crearVuelo(Vuelo vuelo){
        return repository.save(vuelo);
    }

    public void eliminarVuelo(Long id){
        Vuelo vuelo = repository.findById(id);
        if(vuelo == null) throw new VueloNotFoundException("no se encontro el vuelo con id: "+id);
        repository.deleteById(id);
    }

    public Vuelo getVueloById(Long id){
        return Optional.ofNullable(repository.findById(id))
            .orElseThrow(()-> new VueloNotFoundException("no se encontro el vuelo con el id: "+id));
    }

    public void reducirAsientosDisponibles(Long id){
        Vuelo vuelo = repository.findById(id);
        if(vuelo.getAsientosDisponibles()<=0){
            throw new VueloNoDisponibleExceptiom("no hay asientos para restar en el vuelo con el id: "+id);
        }
        vuelo.setAsientosDisponibles(vuelo.getAsientosDisponibles()-1);
    }

    public void aumentarAsientosDisponibles(Long id){
        Vuelo vuelo = repository.findById(id);
        vuelo.setAsientosDisponibles(vuelo.getAsientosDisponibles()+1);
    }






}
