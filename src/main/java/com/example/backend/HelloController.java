package com.example.backend;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final JdbcTemplate jdbc;

    public HelloController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/")
    public String hello() {
        return "backend-app is running";
    }

    @GetMapping("/db")
    public String database() {
        return "MySQL version: " + jdbc.queryForObject("SELECT VERSION()", String.class);
    }
}
