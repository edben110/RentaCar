package com.carrental.services;

import com.carrental.models.Vehicle;
import com.carrental.patterns.factory.*;
import com.carrental.patterns.state.*;
import com.carrental.patterns.template.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Servicio principal que integra todos los patrones de diseño
 */
public class VehicleRentalService {
    
    private Map<String, Vehicle> vehicleInventory;
    private Map<String, VehicleFactory> factories;
    
    public VehicleRentalService() {
        this.vehicleInventory = new HashMap<>();
        this.factories = new HashMap<>();
        
        // Registrar factories
        factories.put("ECONOMY", new EconomyVehicleFactory());
        factories.put("SUV", new SUVVehicleFactory());
        factories.put("LUXURY", new LuxuryVehicleFactory());
        
        initializeInventory();
    }
    
    /**
     * Inicializa el inventario con vehículos de ejemplo
     */
    private void initializeInventory() {
        // Crear vehículos usando Factory Method
        Vehicle eco1 = factories.get("ECONOMY").orderVehicle(
            "V001", "Toyota", "Corolla", 2023, "Blanco", "ABC-123", "Sucursal Centro"
        );
        eco1.setState(new AvailableState());
        eco1.setImageUrl("https://hablamosautos.com/wp-content/uploads/2024/06/10-scaled.jpg");
        
        Vehicle eco2 = factories.get("ECONOMY").orderVehicle(
            "V002", "Honda", "Civic", 2023, "Gris", "DEF-456", "Sucursal Norte"
        );
        eco2.setState(new AvailableState());
        eco2.setImageUrl("https://hips.hearstapps.com/hmg-prod/images/2025-honda-civic-sedan-sport-107-66720dcd46181.jpg");
        
        Vehicle suv1 = factories.get("SUV").orderVehicle(
            "V003", "Jeep", "Grand Cherokee", 2024, "Negro", "GHI-789", "Sucursal Centro"
        );
        suv1.setState(new AvailableState());
        suv1.setImageUrl("https://www.motortrend.com/files/6732789e4324410008f8c9f2/1-2025-jeep-grand-cherokee-front-view.jpg");
        
        Vehicle suv2 = factories.get("SUV").orderVehicle(
            "V004", "Toyota", "Highlander", 2024, "Azul", "JKL-012", "Sucursal Sur"
        );
        suv2.setState(new MaintenanceState());
        suv2.setImageUrl("https://www.motortrend.com/files/6732789e4324410008f8c9f2/1-2025-jeep-grand-cherokee-front-view.jpg");
        
        Vehicle lux1 = factories.get("LUXURY").orderVehicle(
            "V005", "Mercedes-Benz", "S-Class", 2024, "Plata", "MNO-345", "Sucursal VIP"
        );
        lux1.setState(new AvailableState());
        lux1.setImageUrl("https://th.bing.com/th/id/R.9a4e916f23c2b2826eb6678469d01023?rik=VDy7BsqtAVEYEw&pid=ImgRaw&r=0");
        
        Vehicle lux2 = factories.get("LUXURY").orderVehicle(
            "V006", "BMW", "7 Series", 2024, "Negro", "PQR-678", "Sucursal VIP"
        );
        lux2.setState(new AvailableState());
        lux2.setImageUrl("https://amazingcarsanddrives.com/wp-content/uploads/2024/04/BMW-7-Series-2.jpg");
        
        // Agregar al inventario
        vehicleInventory.put(eco1.getId(), eco1);
        vehicleInventory.put(eco2.getId(), eco2);
        vehicleInventory.put(suv1.getId(), suv1);
        vehicleInventory.put(suv2.getId(), suv2);
        vehicleInventory.put(lux1.getId(), lux1);
        vehicleInventory.put(lux2.getId(), lux2);
        
        System.out.println("\n✓ Inventario inicializado con " + vehicleInventory.size() + " vehículos\n");
    }
    
    /**
     * Obtiene todos los vehículos disponibles
     */
    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> available = new ArrayList<>();
        for (Vehicle vehicle : vehicleInventory.values()) {
            if (vehicle.getState() != null && vehicle.getState().canBeRented()) {
                available.add(vehicle);
            }
        }
        return available;
    }
    
    /**
     * Obtiene vehículos por categoría
     */
    public List<Vehicle> getVehiclesByCategory(String category) {
        List<Vehicle> filtered = new ArrayList<>();
        for (Vehicle vehicle : vehicleInventory.values()) {
            if (vehicle.getCategory().equals(category)) {
                filtered.add(vehicle);
            }
        }
        return filtered;
    }
    
    /**
     * Obtiene un vehículo por ID
     */
    public Vehicle getVehicleById(String vehicleId) {
        return vehicleInventory.get(vehicleId);
    }
    
    /**
     * Renta un vehículo usando el Template Method Pattern
     */
    public Map<String, Object> rentVehicle(String vehicleId, String customerId, 
                                           String customerName, LocalDate startDate, 
                                           LocalDate endDate) {
        Vehicle vehicle = vehicleInventory.get(vehicleId);
        
        if (vehicle == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Vehículo no encontrado");
            return error;
        }
        
        // Seleccionar el proceso de renta según la categoría del vehículo
        RentalProcess process = null;
        
        switch (vehicle.getCategory()) {
            case "ECONOMY":
                process = new EconomyRentalProcess();
                break;
            case "SUV":
                process = new SUVRentalProcess();
                break;
            case "LUXURY":
                process = new LuxuryRentalProcess();
                break;
            default:
                Map<String, Object> error = new HashMap<>();
                error.put("success", false);
                error.put("message", "Categoría de vehículo no soportada");
                return error;
        }
        
        // Ejecutar el proceso de renta (Template Method)
        return process.processRental(vehicle, customerId, customerName, startDate, endDate);
    }
    
    /**
     * Devuelve un vehículo
     */
    public boolean returnVehicle(String vehicleId) {
        Vehicle vehicle = vehicleInventory.get(vehicleId);
        if (vehicle == null) {
            return false;
        }
        return vehicle.getState().returnVehicle(vehicle);
    }
    
    /**
     * Envía un vehículo a mantenimiento
     */
    public boolean sendToMaintenance(String vehicleId) {
        Vehicle vehicle = vehicleInventory.get(vehicleId);
        if (vehicle == null) {
            return false;
        }
        return vehicle.getState().sendToMaintenance(vehicle);
    }
    
    /**
     * Completa el proceso actual del vehículo
     */
    public boolean completeProcess(String vehicleId) {
        Vehicle vehicle = vehicleInventory.get(vehicleId);
        if (vehicle == null) {
            return false;
        }
        return vehicle.getState().complete(vehicle);
    }
    
    /**
     * Muestra el estado actual de todos los vehículos
     */
    public void displayInventoryStatus() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              ESTADO ACTUAL DEL INVENTARIO                     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");
        
        for (Vehicle vehicle : vehicleInventory.values()) {
            String state = vehicle.getState() != null ? vehicle.getState().getStateName() : "UNKNOWN";
            System.out.printf("%-10s | %-30s | Estado: %-12s | $%.2f/día%n",
                vehicle.getId(),
                vehicle.toString(),
                state,
                vehicle.getDailyRate()
            );
        }
        System.out.println();
    }
}
