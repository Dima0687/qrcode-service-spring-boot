package de.eisner.qrcodeservicespringboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for health check monitoring.
 * Provides an endpoint to verify if the service is up and running.
 */
@RestController
@RequestMapping("/api/health")
public class HealthController {

    /**
     * Handles health check requests.
     *
     * @return a {@link ResponseEntity} with HTTP 200 OK status.
     */
    @GetMapping
    public ResponseEntity<?> getHealth() {
        return ResponseEntity.ok().build();
    }
}
