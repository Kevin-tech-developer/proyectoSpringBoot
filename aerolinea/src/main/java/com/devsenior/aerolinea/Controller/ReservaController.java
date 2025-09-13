package com.devsenior.aerolinea.Controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.aerolinea.model.Reserva;
import com.devsenior.aerolinea.services.ReservaServices;

@RestController
@RequestMapping("/reservas")
public class ReservaController {
    private final ReservaServices services;

    public ReservaController(ReservaServices services){
        this.services = services;
    }

    @PostMapping
    public Reserva crearReserva(@RequestBody Reserva reserva){
        return services.crearReserva(reserva.getVuelo().getId(), reserva.getPasajero().getId());
    }

    @GetMapping
    public List<Reserva> getReservas(){
        return services.getReservas();
    }

    @GetMapping("/{id}")
    public Reserva getReservaById(@PathVariable Long id){
        return services.getReservaById(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarReserva(@PathVariable Long id){
        services.cancelarReserva(id);
    }


}
