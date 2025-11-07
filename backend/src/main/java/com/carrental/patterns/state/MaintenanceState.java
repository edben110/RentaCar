package com.carrental.patterns.state;

import com.carrental.models.Vehicle;

/**
 * Estado: Vehículo en Mantenimiento
 */
public class MaintenanceState implements VehicleState {
    
    @Override
    public boolean rent(Vehicle vehicle) {
        System.out.println("✗ El vehículo está en mantenimiento, no puede ser rentado");
        return false;
    }
    
    @Override
    public boolean returnVehicle(Vehicle vehicle) {
        System.out.println("✗ El vehículo no está rentado, está en mantenimiento");
        return false;
    }
    
    @Override
    public boolean sendToMaintenance(Vehicle vehicle) {
        System.out.println("✗ El vehículo ya está en mantenimiento");
        return false;
    }
    
    @Override
    public boolean sendToCleaning(Vehicle vehicle) {
        System.out.println("✗ No se puede limpiar mientras está en mantenimiento");
        return false;
    }
    
    @Override
    public boolean complete(Vehicle vehicle) {
        System.out.println("✓ Mantenimiento completado para: " + vehicle.getLicensePlate());
        System.out.println("  → El vehículo será enviado a limpieza antes de estar disponible");
        vehicle.setState(new CleaningState());
        return true;
    }
    
    @Override
    public String getStateName() {
        return "MAINTENANCE";
    }
    
    @Override
    public boolean canBeRented() {
        return false;
    }
}
