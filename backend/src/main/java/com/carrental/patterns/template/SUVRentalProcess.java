package com.carrental.patterns.template;

import com.carrental.models.SUVVehicle;

/**
 * Proceso de renta para vehículos SUV
 */
public class SUVRentalProcess extends RentalProcess {
    
    @Override
    protected boolean verifyCustomer() {
        System.out.println("→ PASO 2: Verificando requisitos del cliente (SUV)...");
        System.out.println("  - Licencia de conducir vigente: ✓");
        System.out.println("  - Edad mínima 23 años: ✓");
        System.out.println("  - Experiencia de conducción (2+ años): ✓");
        System.out.println("  - Tarjeta de crédito: ✓");
        System.out.println("  - Depósito de garantía: $200");
        System.out.println("  ✓ Cliente verificado para SUV");
        
        rentalDetails.put("securityDeposit", 200.0);
        return true;
    }
    
    @Override
    protected boolean inspectVehicle() {
        System.out.println("→ PASO 3: Inspeccionando vehículo (SUV)...");
        
        SUVVehicle suvVehicle = (SUVVehicle) vehicle;
        
        System.out.println("  Checklist avanzado:");
        System.out.println("  - Nivel de combustible: ✓ Lleno");
        System.out.println("  - Llantas y suspensión: ✓");
        System.out.println("  - Sistema 4x4: ✓ " + (suvVehicle.hasAllWheelDrive() ? "Funcional" : "N/A"));
        System.out.println("  - Sensores de estacionamiento: ✓");
        System.out.println("  - Cámara trasera: ✓");
        System.out.println("  - Luces y señalizaciones: ✓");
        System.out.println("  - Capacidad de carga: " + suvVehicle.getCargoCapacity() + "L");
        System.out.println("  - Documentos y seguro: ✓");
        System.out.println("  ✓ Inspección avanzada completada");
        
        rentalDetails.put("has4x4", suvVehicle.hasAllWheelDrive());
        rentalDetails.put("cargoCapacity", suvVehicle.getCargoCapacity());
        rentalDetails.put("inspectionPassed", true);
        
        return true;
    }
    
    @Override
    protected void calculateCosts() {
        System.out.println("→ PASO 4: Calculando costos (SUV)...");
        
        double dailyRate = vehicle.getDailyRate();
        double baseCost = dailyRate * rentalDays;
        double insuranceCost = 15.0 * rentalDays; // Seguro completo $15/día
        double gpsRental = 8.0 * rentalDays; // GPS incluido
        double taxes = baseCost * 0.12; // 12% impuestos
        
        // Descuento por renta prolongada
        double discount = 0;
        if (rentalDays >= 7) {
            discount = baseCost * 0.10; // 10% descuento
            System.out.println("  🎉 Descuento aplicado (7+ días): 10%");
        }
        
        totalCost = baseCost + insuranceCost + gpsRental + taxes - discount;
        
        System.out.println("  - Tarifa diaria: $" + dailyRate);
        System.out.println("  - Días de renta: " + rentalDays);
        System.out.println("  - Subtotal: $" + baseCost);
        System.out.println("  - Seguro completo: $" + insuranceCost);
        System.out.println("  - Sistema GPS: $" + gpsRental);
        System.out.println("  - Impuestos (12%): $" + taxes);
        if (discount > 0) {
            System.out.println("  - Descuento: -$" + discount);
        }
        System.out.println("  ✓ TOTAL: $" + totalCost);
        
        rentalDetails.put("dailyRate", dailyRate);
        rentalDetails.put("insuranceCost", insuranceCost);
        rentalDetails.put("gpsRental", gpsRental);
        rentalDetails.put("taxes", taxes);
        rentalDetails.put("discount", discount);
    }
    
    @Override
    protected void generateContract() {
        System.out.println("→ PASO 5: Generando contrato (SUV)...");
        System.out.println("  - Tipo de contrato: Premium");
        System.out.println("  - Cobertura: Seguro completo + Asistencia en carretera");
        System.out.println("  - Kilometraje: Ilimitado");
        System.out.println("  - Conductor adicional: 1 incluido");
        System.out.println("  - GPS: Incluido");
        System.out.println("  ✓ Contrato premium generado");
        
        rentalDetails.put("contractType", "PREMIUM");
        rentalDetails.put("mileageLimit", "UNLIMITED");
        rentalDetails.put("additionalDriver", true);
        rentalDetails.put("gpsIncluded", true);
        rentalDetails.put("roadsideAssistance", true);
    }
    
    @Override
    protected void addAdditionalServices() {
        System.out.println("→ PASO 8: Servicios adicionales (SUV)...");
        System.out.println("  ✓ Kit de emergencia incluido");
        System.out.println("  ✓ Silla para niños disponible (sin costo)");
        System.out.println("  ✓ Portaequipajes de techo disponible");
        
        rentalDetails.put("emergencyKit", true);
        rentalDetails.put("childSeatAvailable", true);
        rentalDetails.put("roofRackAvailable", true);
    }
}
