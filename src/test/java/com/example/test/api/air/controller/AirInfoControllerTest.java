package com.example.test.api.air.controller;

import com.example.test.api.air.service.AirInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AirInfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoSpyBean
    private AirInfoService airInfoService;

    @Test
    void getApiWeather_BasicTest() throws Exception {
        mockMvc.perform(get("/api/air/weather"))
                .andDo(print())  // 응답 내용을 콘솔에 출력
                .andExpect(status().isOk());
    }

    @Test
    void getApiWeather_PrintResponse() throws Exception {
        String response = mockMvc.perform(get("/api/air/weather"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        System.out.println("응답 내용: " + response);
    }


}