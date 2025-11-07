package com.carrental.patterns.state;

import com.carrental.models.Vehicle;

/**
 * Estado: Vehículo Rentado
 */
public class RentedState implements VehicleState {
    
    @Override
    public boolean rent(Vehicle vehicle) {
        System.out.println("✗ El vehículo ya está rentado: " + vehicle.getLicensePlate());
        return false;
    }
    
    @Override
    public boolean returnVehicle(Vehicle vehicle) {
        System.out.println("✓ Devolviendo vehículo: " + vehicle.getLicensePlate());
        System.out.println("  → El vehículo será enviado a limpieza automáticamente");
        vehicle.setState(new CleaningState());
        return true;
    }
    
    @Override
    public boolean sendToMaintenance(Vehicle vehicle) {
        System.out.println("✗ No se puede enviar a mantenimiento mientras está rentado");
        return false;
    }
    
    @Override
    public boolean sendToCleaning(Vehicle vehicle) {
        System.out.println("✗ No se puede enviar a limpieza mientras está rentado");
        return false;
    }
    
    @Override
    public boolean complete(Vehicle vehicle) {
        System.out.println("✗ Primero debe devolver el vehículo");
        return false;
    }
    
    @Override
    public String getStateName() {
        return "RENTED";
    }
    
    @Override
    public boolean canBeRented() {
        return false;
    }
}
