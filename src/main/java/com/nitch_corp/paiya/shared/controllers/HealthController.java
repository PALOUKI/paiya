package com.nitch_corp.paiya.shared.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur pour les endpoints de santé et keep-alive
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Health", description = "Endpoints de santé et monitoring")
public class HealthController {

    @GetMapping("/ping")
    @Operation(
        summary = "Ping simple pour keep-alive",
        description = "Endpoint utilisé par le service keep-alive pour maintenir le serveur actif sur Render"
    )
    @ApiResponse(responseCode = "200", description = "Serveur actif")
    public ResponseEntity<Map<String, Object>> ping() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        response.put("message", "Titan Backend is alive! 🚀");
        response.put("service", "keep-alive-ping");
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status")
    @Operation(
        summary = "Status détaillé du serveur",
        description = "Informations détaillées sur l'état du serveur"
    )
    @ApiResponse(responseCode = "200", description = "Status du serveur")
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "Titan Backend");
        response.put("version", "1.0.0");
        response.put("status", "RUNNING");
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        response.put("uptime", "Server is running");
        response.put("database", "Supabase PostgreSQL");
        response.put("platform", "Render");
        response.put("keepAlive", "Active");
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    @Operation(
        summary = "Page d'accueil de l'API",
        description = "Point d'entrée principal de l'API Titan Backend"
    )
    @ApiResponse(responseCode = "200", description = "Message de bienvenue")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "🎯 Bienvenue sur l'API Titan Backend!");
        response.put("version", "1.0.0");
        response.put("documentation", "/swagger-ui.html");
        response.put("health", "/actuator/health");
        response.put("ping", "/api/ping");
        response.put("status", "/api/status");
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        return ResponseEntity.ok(response);
    }
}
