package com.example.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.jdbc.core.JdbcTemplate;

class HelloControllerTest {
    @Test
    void helloReturnsMessage() {
        assertEquals("backend-app is running", new HelloController(null).hello());
    }

    @Test
    void databaseReturnsVersion() {
        JdbcTemplate jdbc = Mockito.mock(JdbcTemplate.class);
        Mockito.when(jdbc.queryForObject("SELECT VERSION()", String.class)).thenReturn("8.4");
        assertEquals("MySQL version: 8.4", new HelloController(jdbc).database());
    }
}
