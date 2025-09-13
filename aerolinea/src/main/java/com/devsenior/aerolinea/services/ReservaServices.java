package com.devsenior.aerolinea.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.devsenior.aerolinea.exceptions.PasajeroNotFoundException;
import com.devsenior.aerolinea.exceptions.ReservaNotFoundException;
import com.devsenior.aerolinea.exceptions.VueloNoDisponibleExceptiom;
import com.devsenior.aerolinea.model.Pasajero;
import com.devsenior.aerolinea.model.Reserva;
import com.devsenior.aerolinea.model.Vuelo;
import com.devsenior.aerolinea.repository.PasajeroRepository;
import com.devsenior.aerolinea.repository.ReservaRepository;

@Service
public class ReservaServices {
    private final ReservaRepository repositoryReserva;
    private final PasajeroRepository repositoryPasajero;
    private final VueloServiceImpl serviceVuelo;

    public ReservaServices(ReservaRepository repository, PasajeroRepository repository2, VueloServiceImpl service){
        this.repositoryReserva = repository;
        this.repositoryPasajero = repository2;
        this.serviceVuelo = service;
    }

    //obtener todas las resevas
    public List<Reserva> getReservas(){
        return repositoryReserva.findAll();
    }

    //obtener reserva
    public Reserva getReservaById(Long id)throws ReservaNotFoundException{
        return Optional.ofNullable(repositoryReserva.findById(id))
            .orElseThrow(()-> new ReservaNotFoundException("la reserva no fue encontrada"));
    }

    public Reserva crearReserva(Long vueloId, Long PasajeroId)throws VueloNoDisponibleExceptiom, PasajeroNotFoundException{
        
        Vuelo vuelo = serviceVuelo.getVueloById(vueloId);
        serviceVuelo.reducirAsientosDisponibles(vueloId);
        Pasajero pasajero = repositoryPasajero.findPasajeroById(PasajeroId);
        int asientoAsignado = vuelo.getAsientosDisponibles()+1;
        
        Reserva reserva = new Reserva(pasajero, vuelo, asientoAsignado);
        return repositoryReserva.save(reserva);
    }

    public void cancelarReserva(Long idReserva)throws ReservaNotFoundException{
        Reserva reserva = getReservaById(idReserva);
        serviceVuelo.aumentarAsientosDisponibles(reserva.getVuelo().getId());
        repositoryReserva.deleteById(idReserva);
    }



}
