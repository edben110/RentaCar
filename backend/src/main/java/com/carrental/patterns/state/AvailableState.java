package com.carrental.patterns.state;

import com.carrental.models.Vehicle;

/**
 * Estado: Vehículo Disponible
 */
public class AvailableState implements VehicleState {
    
    @Override
    public boolean rent(Vehicle vehicle) {
        System.out.println("✓ Rentando vehículo: " + vehicle.getLicensePlate());
        vehicle.setState(new RentedState());
        return true;
    }
    
    @Override
    public boolean returnVehicle(Vehicle vehicle) {
        System.out.println("✗ El vehículo ya está disponible, no puede ser devuelto");
        return false;
    }
    
    @Override
    public boolean sendToMaintenance(Vehicle vehicle) {
        System.out.println("✓ Enviando vehículo a mantenimiento: " + vehicle.getLicensePlate());
        vehicle.setState(new MaintenanceState());
        return true;
    }
    
    @Override
    public boolean sendToCleaning(Vehicle vehicle) {
        System.out.println("✓ Enviando vehículo a limpieza: " + vehicle.getLicensePlate());
        vehicle.setState(new CleaningState());
        return true;
    }
    
    @Override
    public boolean complete(Vehicle vehicle) {
        System.out.println("✗ El vehículo ya está disponible");
        return false;
    }
    
    @Override
    public String getStateName() {
        return "AVAILABLE";
    }
    
    @Override
    public boolean canBeRented() {
        return true;
    }
}
