package org.chiira;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class LongestStringTest {

    @BeforeEach
    void setUp() {
        System.out.println("setUp");
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDown");

    }

    @BeforeAll
    static void beforeAll() {
        System.out.println("beforeAll");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("afterAll");
    }

    @Test
    void name() {
        // given
        String[] strings = {"hello", "world", "java"};
        // when

        // then
    }

    @Test
    void findLongestString() {
    }

    @Test
    void willNotFindWhenInputIsEmpty() {
    }
}