package com.carrental.models;

/**
 * Vehículo SUV - Categoría media
 */
public class SUVVehicle extends Vehicle {
    
    public SUVVehicle(String id, String brand, String model, int year, String color, String licensePlate) {
        super(id, brand, model, year, color, licensePlate);
        setBasePrice(55.0); // $55 por día
        setImageUrl("/images/suv.jpg");
    }
    
    @Override
    public String getCategory() {
        return "SUV";
    }
    
    @Override
    public double getDailyRate() {
        return 55.0;
    }
    
    @Override
    public String getFeatures() {
        return "Aire acondicionado, Sistema de sonido premium, 4x4, " +
               "Sensor de estacionamiento, Cámara trasera, Control de crucero, " +
               "Bluetooth, Transmisión automática";
    }
    
    @Override
    public int getPassengerCapacity() {
        return 7;
    }
    
    @Override
    public String getInsuranceLevel() {
        return "STANDARD";
    }
    
    public boolean hasAllWheelDrive() {
        return true;
    }
    
    public int getCargoCapacity() {
        return 500; // litros
    }
}
