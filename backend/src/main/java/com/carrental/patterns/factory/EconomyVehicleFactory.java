package com.carrental.patterns.factory;

import com.carrental.models.Vehicle;
import com.carrental.models.EconomyVehicle;

/**
 * Factory concreta para crear vehículos económicos
 */
public class EconomyVehicleFactory extends VehicleFactory {
    
    @Override
    public Vehicle createVehicle(String id, String brand, String model, 
                                int year, String color, String licensePlate) {
        return new EconomyVehicle(id, brand, model, year, color, licensePlate);
    }
    
    @Override
    public String getFactoryName() {
        return "Economy Vehicle Factory";
    }
}
