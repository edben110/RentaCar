package com.carrental.models;

/**
 * Vehículo de Lujo - Categoría premium
 */
public class LuxuryVehicle extends Vehicle {
    
    public LuxuryVehicle(String id, String brand, String model, int year, String color, String licensePlate) {
        super(id, brand, model, year, color, licensePlate);
        setBasePrice(120.0); // $120 por día
        setImageUrl("/images/luxury.jpg");
    }
    
    @Override
    public String getCategory() {
        return "LUXURY";
    }
    
    @Override
    public double getDailyRate() {
        return 120.0;
    }
    
    @Override
    public String getFeatures() {
        return "Sistema de sonido Bose, Asientos de cuero premium, " +
               "Techo panorámico, Sistema de navegación GPS, " +
               "Control de clima de 4 zonas, Cámara 360°, " +
               "Asientos con masaje y calefacción, " +
               "Sistema de asistencia de conducción, " +
               "Pantalla táctil 12 pulgadas, WiFi, Transmisión automática";
    }
    
    @Override
    public int getPassengerCapacity() {
        return 5;
    }
    
    @Override
    public String getInsuranceLevel() {
        return "PREMIUM";
    }
    
    public boolean hasChauffeurService() {
        return true;
    }
    
    public String getVIPAmenities() {
        return "Champagne de cortesía, Alfombras premium, Sistema de entretenimiento trasero";
    }
}
