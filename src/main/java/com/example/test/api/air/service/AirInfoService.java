package com.example.test.api.air.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class AirInfoService {
    @Value("${openapi.service.key}")
    private String serviceKey;

    @Value("${openapi.service.url}")
    private String baseUrl;
    public Map<String, Object> getWeatherInfo() {
        try {
            String apiUrl = baseUrl + "1360000/AirInfoService/getAirInfo";

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
            String formattedDateTime = now.format(formatter);

            URI uri = UriComponentsBuilder
                    .fromHttpUrl(apiUrl)
                    .queryParam("serviceKey", serviceKey)
                    .queryParam("numOfRows", "20")
                    .queryParam("pageNo", "1")
                    .queryParam("dataType", "JSON")
                    .queryParam("fctm", formattedDateTime)
                    .queryParam("icaoCode", "RKSI")
                    .build(true)
                    .toUri();

            //System.out.println("Final URL: " + uri.toString());

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<Map> response = restTemplate.getForEntity(uri, Map.class);

            return response.getBody();

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return errorResponse;
        }
    }


    public Map<String, Object> getGateInfo() {
        try {
            String apiUrl = baseUrl + "B551177/PassengerNoticeKR/getfPassengerNoticeIKR";

            URI uri = UriComponentsBuilder
                    .fromHttpUrl(apiUrl)
                    .queryParam("serviceKey", serviceKey)
                    .queryParam("selectdate", 0)
                    .queryParam("type", "json")
                    .build(true)
                    .toUri();

            System.out.println("Final URL: " + uri.toString());

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<Map> response = restTemplate.getForEntity(uri, Map.class);

            return response.getBody();
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return errorResponse;
        }
    }
}
