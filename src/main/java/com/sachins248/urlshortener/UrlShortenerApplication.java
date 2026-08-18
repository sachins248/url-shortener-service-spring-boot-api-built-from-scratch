package com.sachins248.urlshortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the URL shortener service.
 *
 * Boots a Spring context that wires together the REST controller,
 * service layer, JPA repository, and Flyway migrations against a
 * PostgreSQL database.
 */
@SpringBootApplication
public class UrlShortenerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrlShortenerApplication.class, args);
    }
}
