package com.isela.springcloud.msvc_autos.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import reactor.core.publisher.Flux;

import com.isela.springcloud.msvc_autos.models.Auto;



@RestController
public class AutoController {

    @GetMapping("/autos")
    @CircuitBreaker(name = "autosBreaker", fallbackMethod = "fallbackAutos")
    public Flux<Auto> listarAutos() {
        //  Simulamos una falla 
        throw new RuntimeException("Servicio no disponible temporalmente");
        
        /* 
        // 
        List<Auto> autos = Arrays.asList(
            new Auto(1L, "ABC-123", "Toyota", "Corolla", "ENG-001", 5),
            new Auto(2L, "XYZ-987", "Honda", "Civic", "ENG-002", 5),
            new Auto(3L, "LMN-456", "Ford", "Ranger", "ENG-003", 4)
        );
        return Flux.fromIterable(autos);
        */
    }

    //  Fallback reactivo 
    public Flux<Auto> fallbackAutos(Throwable t) {
        Auto fallbackAuto = new Auto(0L, "N/A", "Servicio no disponible temporalmente", "N/A", "N/A", 0);
        return Flux.just(fallbackAuto);
    }
}
