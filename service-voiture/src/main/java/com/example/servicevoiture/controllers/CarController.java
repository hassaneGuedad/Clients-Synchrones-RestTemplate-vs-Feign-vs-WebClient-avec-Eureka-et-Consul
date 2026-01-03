package com.example.servicevoiture.controllers;

import com.example.servicevoiture.entities.Car;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private static final Map<Long, Car> cars = new HashMap<>();

    static {
        cars.put(1L, new Car(1L, "Toyota", "Yaris", 1L));
        cars.put(2L, new Car(2L, "Dacia", "Logan", 2L));
        cars.put(3L, new Car(3L, "Peugeot", "208", 1L));
    }

    @GetMapping("/byClient/{clientId}")
    public Car getCarByClient(@PathVariable Long clientId) throws InterruptedException {
        // Simuler un temps de traitement
        Thread.sleep(20);
        return cars.values().stream()
                .filter(car -> car.getClientId().equals(clientId))
                .findFirst()
                .orElse(null);
    }
}
