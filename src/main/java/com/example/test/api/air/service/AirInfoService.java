package com.example.test.api.air.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class AirInfoService {

    private static final String BASE_URL = "https://vapi.land.naver.com/R114/e5f5a8a4-3608-451a-93fd-05c5e4265e68";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    // 생성자를 사용하지 않고 직접 인스턴스화
    public AirInfoService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    public List<String> processHoldAtclList(String targetApi) {
        List<String> results = new ArrayList<>();

        // API URL 생성
        String holdAtclUrl = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .pathSegment("1.0",targetApi, "holdAtclList")
                .toUriString();

        ResponseEntity<String> response;
        try {
            response = restTemplate.getForEntity(holdAtclUrl, String.class);
        } catch (Exception e) {
            log.error("API 호출 실패: {}", holdAtclUrl, e);
            throw new RuntimeException("API 호출 실패", e);
        }

        if (response.getBody() == null) {
            log.error("응답 본문이 비어 있습니다.");
            throw new RuntimeException("응답 본문이 비어 있습니다.");
        }

        try {
            // JSON 파싱 (Null 방지)
            JsonNode rootNode = objectMapper.readTree(response.getBody());
            JsonNode resultNode = rootNode.path("result");

            if (!resultNode.isArray()) {
                log.warn("결과 노드가 배열이 아닙니다: {}", resultNode);
                return results;
            }

            // 결과 리스트 생성
            for (JsonNode codeNode : resultNode) {
                String r114Code = codeNode.asText();
//                log.info("resetTrsmStats 호출 - 물건코드: {}, API URL: {}", r114Code);
                boolean success = resetTrsmStats(targetApi, r114Code);
                results.add("물건코드: " + r114Code + ", 상태: " + (success ? "성공" : "실패"));
            }
        } catch (Exception e) {
            log.error("JSON 파싱 중 오류 발생", e);
            throw new RuntimeException("JSON 파싱 중 오류 발생", e);
        }

        return results;
    }

    private boolean resetTrsmStats(String targetApi, String r114Code) {
        String resetUrl = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .pathSegment(r114Code, "1.0", targetApi, "resetTrsmStats")
                .toUriString();

        log.info("resetTrsmStats 호출 - 물건코드: {}, API URL: {}", resetUrl, r114Code );

        try {
            restTemplate.getForEntity(resetUrl, String.class);
            log.info("물건코드 {}: resetTrsmStats API 호출 성공", r114Code);
            return true;
        } catch (Exception e) {
            log.error("물건코드 {}: resetTrsmStats API 호출 실패: {}", r114Code, e.getMessage());
            return false;
        }
    }

}