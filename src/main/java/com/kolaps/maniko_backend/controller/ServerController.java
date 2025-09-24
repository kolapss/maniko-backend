package com.kolaps.maniko_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kolaps.maniko_backend.service.ServerService;

@RestController
@RequestMapping("/server")
public class ServerController {

    private final ServerService serverService;

    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @PostMapping("/start")
    public ResponseEntity<String> startServer() {
        serverService.startServer();
        return ResponseEntity.ok("Server starting...");
    }

    @PostMapping("/stop")
    public ResponseEntity<String> stopServer() {
        serverService.stopServer();
        return ResponseEntity.ok("Server stopping...");
    }

    @GetMapping("/status")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok(serverService.getStatus());
    }
}
