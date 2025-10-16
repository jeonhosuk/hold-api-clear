package com.example.test.api.air.controller;

import com.example.test.api.air.service.AirInfoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class AirInfoController {
    private final AirInfoService airInfoService;

    public AirInfoController(AirInfoService airInfoService) {
        this.airInfoService = airInfoService;
    }

    @GetMapping("naver/{targetApi}")
    public ResponseEntity<List<String>> processHoldAtclList(@PathVariable String targetApi) {
        List<String> results = airInfoService.processHoldAtclList(targetApi);
        return ResponseEntity.ok(results);
    }
}
