package com.example.test.test;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestLifeCycle {

    @BeforeAll // 가장 먼저 딱 1회 실행
    static void setup() {
        System.out.println("SETUP...");
    }

    @BeforeEach
    void init() {
        System.out.println("init...");
    }

    @Test
    @Order(2)
    void testA() {
        System.out.println("A...");
    }

    @Test
    @Order(1)
    void testB() {
        System.out.println("B...");
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDown...");
    }

    @AfterAll // 가장 마지막 딱 1회 실행
    static void done() {
        System.out.println("DONE...");
    }

}
