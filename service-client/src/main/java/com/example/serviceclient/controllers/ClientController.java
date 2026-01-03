package com.example.serviceclient.controllers;

import com.example.serviceclient.clients.CarFeignClient;
import com.example.serviceclient.models.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CarFeignClient feignClient;

    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping("/{id}/car/rest")
    public Car getCarRest(@PathVariable Long id) {
        return restTemplate.getForObject("http://service-voiture/api/cars/byClient/" + id, Car.class);
    }

    @GetMapping("/{id}/car/feign")
    public Car getCarFeign(@PathVariable Long id) {
        return feignClient.getCarByClient(id);
    }

    @GetMapping("/{id}/car/webclient")
    public Car getCarWebClient(@PathVariable Long id) {
        return webClientBuilder.build()
                .get()
                .uri("http://service-voiture/api/cars/byClient/" + id)
                .retrieve()
                .bodyToMono(Car.class)
                .block(); // Synchrone pour le TP
    }
}
