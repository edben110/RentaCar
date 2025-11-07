package com.carrental.models;

/**
 * Vehículo Económico - Categoría básica
 */
public class EconomyVehicle extends Vehicle {
    
    public EconomyVehicle(String id, String brand, String model, int year, String color, String licensePlate) {
        super(id, brand, model, year, color, licensePlate);
        setBasePrice(25.0); // $25 por día
        setImageUrl("/images/economy.jpg");
    }
    
    @Override
    public String getCategory() {
        return "ECONOMY";
    }
    
    @Override
    public double getDailyRate() {
        return 25.0;
    }
    
    @Override
    public String getFeatures() {
        return "Aire acondicionado, Radio AM/FM, 4 puertas, Transmisión manual";
    }
    
    @Override
    public int getPassengerCapacity() {
        return 4;
    }
    
    @Override
    public String getInsuranceLevel() {
        return "BASIC";
    }
    
    public String getFuelEfficiency() {
        return "40 MPG ciudad / 50 MPG carretera";
    }
}
