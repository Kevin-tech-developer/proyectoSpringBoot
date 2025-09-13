package com.devsenior.aerolinea.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.devsenior.aerolinea.model.Reserva;

@Repository
public class ReservaRepository {
    private final Map<Long, Reserva> reservas = new HashMap<>();
    private long idCounter = 1;

    public List<Reserva> findAll(){
        return new ArrayList<>(reservas.values());
    }

    public Reserva findById(Long id){
        return reservas.get(id);
    }

    public Reserva save(Reserva reserva){
        Reserva nuevareserva = new Reserva(idCounter++, reserva.getPasajero(), reserva.getVuelo(), reserva.getAsiento());
        reservas.put(nuevareserva.getId(), nuevareserva);
        return nuevareserva;
    }

    public void deleteById(Long id){
        reservas.remove(id);
    }

}
