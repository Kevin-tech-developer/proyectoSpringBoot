package com.devsenior.aerolinea.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.aerolinea.exceptions.VueloNotFoundException;
import com.devsenior.aerolinea.model.Vuelo;
import com.devsenior.aerolinea.services.VueloServiceImpl;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {
    private final VueloServiceImpl vueloService;

    public VueloController(VueloServiceImpl vueloServiceImpl){
        this.vueloService = vueloServiceImpl;
    }
    //ResponseEntity: para manejar mejor las peticiones y salidas http
    //HttpStatus: clase para poner el codigo de estado segun la accion o respuesta
    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> ObtenerVuelo(@PathVariable long id){
        try {
            Vuelo vuelo = vueloService.getVueloById(id);
            return ResponseEntity.ok(vuelo);
        } catch (VueloNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<Vuelo> crearVuelo(@RequestBody Vuelo vuelo){
        Vuelo nuevoVuelo = vueloService.crearVuelo(vuelo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVuelo);
    }

    @GetMapping
    public ResponseEntity<List<Vuelo>> listarVuelos(){
        return ResponseEntity.ok(vueloService.getVuelos());
    }

    //todo: implementar eliminar vuelo



}
