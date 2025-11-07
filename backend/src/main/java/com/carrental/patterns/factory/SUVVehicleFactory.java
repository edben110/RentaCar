package com.carrental.patterns.factory;

import com.carrental.models.Vehicle;
import com.carrental.models.SUVVehicle;

/**
 * Factory concreta para crear vehículos SUV
 */
public class SUVVehicleFactory extends VehicleFactory {
    
    @Override
    public Vehicle createVehicle(String id, String brand, String model, 
                                int year, String color, String licensePlate) {
        return new SUVVehicle(id, brand, model, year, color, licensePlate);
    }
    
    @Override
    public String getFactoryName() {
        return "SUV Vehicle Factory";
    }
}
