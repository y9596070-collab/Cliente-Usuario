package org.proyecto.usuarios.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
public class HomeController {

    // Ruta principal
    @GetMapping
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("aplicacion", "Sistema de Gestión de Usuarios");
        response.put("version", "1.0");

        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("GET /api/usuarios", "Listar todos los usuarios");
        endpoints.put("GET /api/usuarios/{id}", "Obtener usuario por ID");
        endpoints.put("GET /api/usuarios/buscar?email=", "Buscar por email");
        endpoints.put("POST /api/usuarios", "Crear nuevo usuario");
        endpoints.put("PUT /api/usuarios/{id}", "Actualizar usuario");
        endpoints.put("DELETE /api/usuarios/{id}", "Eliminar usuario");

        response.put("endpoints", endpoints);
        return response;
    }

    //
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", LocalDateTime.now());
        health.put("servicio", "usuarios-api");
        return health;
    }
}