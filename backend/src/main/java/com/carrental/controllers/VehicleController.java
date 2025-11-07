package com.carrental.controllers;

import com.carrental.models.Vehicle;
import com.carrental.services.VehicleRentalService;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.List;

/**
 * Controlador REST simple usando HttpServer nativo de Java
 */
public class VehicleController {
    private VehicleRentalService service;
    private HttpServer server;

    public VehicleController(VehicleRentalService service) {
        this.service = service;
    }

    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Endpoint para obtener vehículos disponibles
        server.createContext("/api/vehicles/available", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                // Agregar headers CORS
                exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
                exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                
                if ("OPTIONS".equals(exchange.getRequestMethod())) {
                    exchange.sendResponseHeaders(204, -1);
                    return;
                }
                
                if ("GET".equals(exchange.getRequestMethod())) {
                    List<Vehicle> vehicles = service.getAvailableVehicles();
                    String json = vehiclesToJson(vehicles);
                    
                    byte[] response = json.getBytes("UTF-8");
                    exchange.sendResponseHeaders(200, response.length);
                    OutputStream os = exchange.getResponseBody();
                    os.write(response);
                    os.close();
                } else {
                    exchange.sendResponseHeaders(405, -1);
                }
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("\n✓ Servidor REST iniciado en http://localhost:8080");
        System.out.println("✓ API disponible en: http://localhost:8080/api/vehicles/available\n");
    }

    public void stopServer() {
        if (server != null) {
            server.stop(0);
            System.out.println("\n✓ Servidor REST detenido");
        }
    }

    /**
     * Convierte una lista de vehículos a JSON manualmente
     */
    private String vehiclesToJson(List<Vehicle> vehicles) {
        StringBuilder json = new StringBuilder("[");
        
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            json.append("{");
            json.append("\"id\":\"").append(escapeJson(v.getId())).append("\",");
            json.append("\"brand\":\"").append(escapeJson(v.getBrand())).append("\",");
            json.append("\"model\":\"").append(escapeJson(v.getModel())).append("\",");
            json.append("\"year\":").append(v.getYear()).append(",");
            json.append("\"color\":\"").append(escapeJson(v.getColor())).append("\",");
            json.append("\"licensePlate\":\"").append(escapeJson(v.getLicensePlate())).append("\",");
            json.append("\"category\":\"").append(escapeJson(v.getCategory())).append("\",");
            json.append("\"dailyRate\":").append(v.getDailyRate()).append(",");
            json.append("\"passengerCapacity\":").append(v.getPassengerCapacity()).append(",");
            json.append("\"features\":\"").append(escapeJson(v.getFeatures())).append("\",");
            json.append("\"imageUrl\":\"").append(escapeJson(v.getImageUrl())).append("\",");
            json.append("\"state\":\"").append(v.getState() != null ? escapeJson(v.getState().getStateName()) : "UNKNOWN").append("\"");
            json.append("}");
            
            if (i < vehicles.size() - 1) {
                json.append(",");
            }
        }
        
        json.append("]");
        return json.toString();
    }

    /**
     * Escapa caracteres especiales en JSON
     */
    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
