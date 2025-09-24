package com.kolaps.maniko_backend.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.springframework.stereotype.Service;

import com.kolaps.maniko_backend.LogWebSocketHandler;

@Service
public class ServerService {

    private Process minecraftProcess;
    private boolean running = false;

    private final LogWebSocketHandler logHandler;

    public ServerService(LogWebSocketHandler logHandler) {
        this.logHandler = logHandler;
    }

    public void startServer() {
        if (running) {
            throw new IllegalStateException("Server already running");
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("sleep", "30");
            pb.redirectErrorStream(true);
            minecraftProcess = pb.start();

            running = true;

            new Thread(() -> {
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(minecraftProcess.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        logHandler.broadcast("[MC] " + line);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    running = false;
                }
            }).start();

        } catch (IOException e) {
            throw new RuntimeException("Failed to start server", e);
        }
    }

    public void stopServer() {
        if (!running) {
            return;
        }
        minecraftProcess.destroy();
        running = false;
    }

    public String getStatus() {
        return running ? "online" : "offline";
    }
}
