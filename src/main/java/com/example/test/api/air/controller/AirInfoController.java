package com.example.test.api.air.controller;

import com.example.test.api.air.service.AirInfoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/air")
public class AirInfoController {
    private final AirInfoService airInfoService;
    public AirInfoController(AirInfoService airInfoService) {
        this.airInfoService = airInfoService;
    }
    @GetMapping("/weather")
    public ResponseEntity<Object> getApiWeather() {
        Map<String, Object> result = airInfoService.getWeatherInfo();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/gate")
    public ResponseEntity<Object> getApiGate() {
        Map<String, Object> result = airInfoService.getGateInfo();
        return ResponseEntity.ok(result);
    }
}
