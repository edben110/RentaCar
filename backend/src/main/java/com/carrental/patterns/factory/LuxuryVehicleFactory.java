package com.carrental.patterns.factory;

import com.carrental.models.Vehicle;
import com.carrental.models.LuxuryVehicle;

/**
 * Factory concreta para crear vehículos de lujo
 */
public class LuxuryVehicleFactory extends VehicleFactory {
    
    @Override
    public Vehicle createVehicle(String id, String brand, String model, 
                                int year, String color, String licensePlate) {
        return new LuxuryVehicle(id, brand, model, year, color, licensePlate);
    }
    
    @Override
    public String getFactoryName() {
        return "Luxury Vehicle Factory";
    }
}
