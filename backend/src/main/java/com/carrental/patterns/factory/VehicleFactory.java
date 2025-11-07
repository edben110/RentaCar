package com.carrental.patterns.factory;

import com.carrental.models.Vehicle;

/**
 * PATRÓN FACTORY METHOD
 * Factory abstracta para crear vehículos
 */
public abstract class VehicleFactory {
    
    /**
     * Método Factory - Define la interfaz para crear objetos
     * Las subclases deciden qué clase instanciar
     */
    public abstract Vehicle createVehicle(String id, String brand, String model, 
                                         int year, String color, String licensePlate);
    
    /**
     * Método de plantilla que usa el Factory Method
     * Este método orquesta la creación y configuración inicial del vehículo
     */
    public Vehicle orderVehicle(String id, String brand, String model, 
                               int year, String color, String licensePlate, String location) {
        
        // 1. Crear el vehículo usando el Factory Method (delega a subclases)
        Vehicle vehicle = createVehicle(id, brand, model, year, color, licensePlate);
        
        // 2. Configuración común para todos los vehículos
        vehicle.setCurrentLocation(location);
        vehicle.setMileage(0);
        
        // 3. Inicializar estado (será configurado por el State pattern)
        System.out.println("✓ Vehículo creado: " + vehicle.toString());
        System.out.println("  - Tarifa diaria: $" + vehicle.getDailyRate());
        System.out.println("  - Capacidad: " + vehicle.getPassengerCapacity() + " pasajeros");
        System.out.println("  - Seguro: " + vehicle.getInsuranceLevel());
        
        return vehicle;
    }
    
    /**
     * Método auxiliar para obtener el nombre de la categoría
     */
    public abstract String getFactoryName();
}
