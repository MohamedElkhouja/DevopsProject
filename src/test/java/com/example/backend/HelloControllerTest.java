package com.example.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloControllerTest {
    @Test
    void helloReturnsMessage() {
        assertEquals("backend-app is running", new HelloController(null).hello());
    }
}
