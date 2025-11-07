package com.carrental.patterns.state;

import com.carrental.models.Vehicle;

/**
 * Estado: Vehículo en Limpieza
 */
public class CleaningState implements VehicleState {
    
    @Override
    public boolean rent(Vehicle vehicle) {
        System.out.println("✗ El vehículo está en proceso de limpieza, no puede ser rentado");
        return false;
    }
    
    @Override
    public boolean returnVehicle(Vehicle vehicle) {
        System.out.println("✗ El vehículo no está rentado, está en limpieza");
        return false;
    }
    
    @Override
    public boolean sendToMaintenance(Vehicle vehicle) {
        System.out.println("✓ Interrumpiendo limpieza y enviando a mantenimiento: " + vehicle.getLicensePlate());
        vehicle.setState(new MaintenanceState());
        return true;
    }
    
    @Override
    public boolean sendToCleaning(Vehicle vehicle) {
        System.out.println("✗ El vehículo ya está en limpieza");
        return false;
    }
    
    @Override
    public boolean complete(Vehicle vehicle) {
        System.out.println("✓ Limpieza completada para: " + vehicle.getLicensePlate());
        System.out.println("  → El vehículo ahora está DISPONIBLE para renta");
        vehicle.setState(new AvailableState());
        return true;
    }
    
    @Override
    public String getStateName() {
        return "CLEANING";
    }
    
    @Override
    public boolean canBeRented() {
        return false;
    }
}
