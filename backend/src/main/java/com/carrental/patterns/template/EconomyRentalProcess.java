package com.carrental.patterns.template;

import com.carrental.models.EconomyVehicle;

/**
 * Proceso de renta para vehículos económicos
 */
public class EconomyRentalProcess extends RentalProcess {
    
    @Override
    protected boolean verifyCustomer() {
        System.out.println("→ PASO 2: Verificando requisitos del cliente (ECONOMY)...");
        System.out.println("  - Licencia de conducir: ✓");
        System.out.println("  - Edad mínima 21 años: ✓");
        System.out.println("  - Tarjeta de crédito: ✓");
        System.out.println("  ✓ Cliente verificado para vehículo económico");
        return true;
    }
    
    @Override
    protected boolean inspectVehicle() {
        System.out.println("→ PASO 3: Inspeccionando vehículo (ECONOMY)...");
        
        EconomyVehicle economyVehicle = (EconomyVehicle) vehicle;
        
        System.out.println("  Checklist básico:");
        System.out.println("  - Nivel de combustible: ✓ Lleno");
        System.out.println("  - Llantas en buen estado: ✓");
        System.out.println("  - Luces funcionando: ✓");
        System.out.println("  - Documentos al día: ✓");
        System.out.println("  - Eficiencia de combustible: " + economyVehicle.getFuelEfficiency());
        System.out.println("  ✓ Inspección básica completada");
        
        rentalDetails.put("fuelLevel", "Full");
        rentalDetails.put("inspectionPassed", true);
        
        return true;
    }
    
    @Override
    protected void calculateCosts() {
        System.out.println("→ PASO 4: Calculando costos (ECONOMY)...");
        
        double dailyRate = vehicle.getDailyRate();
        double baseCost = dailyRate * rentalDays;
        double insuranceCost = 5.0 * rentalDays; // Seguro básico $5/día
        double taxes = baseCost * 0.10; // 10% impuestos
        
        totalCost = baseCost + insuranceCost + taxes;
        
        System.out.println("  - Tarifa diaria: $" + dailyRate);
        System.out.println("  - Días de renta: " + rentalDays);
        System.out.println("  - Subtotal: $" + baseCost);
        System.out.println("  - Seguro básico: $" + insuranceCost);
        System.out.println("  - Impuestos (10%): $" + taxes);
        System.out.println("  ✓ TOTAL: $" + totalCost);
        
        rentalDetails.put("dailyRate", dailyRate);
        rentalDetails.put("insuranceCost", insuranceCost);
        rentalDetails.put("taxes", taxes);
    }
    
    @Override
    protected void generateContract() {
        System.out.println("→ PASO 5: Generando contrato (ECONOMY)...");
        System.out.println("  - Tipo de contrato: Estándar");
        System.out.println("  - Cobertura: Seguro básico");
        System.out.println("  - Kilometraje: Ilimitado");
        System.out.println("  - Conductor adicional: No incluido");
        System.out.println("  ✓ Contrato generado");
        
        rentalDetails.put("contractType", "STANDARD");
        rentalDetails.put("mileageLimit", "UNLIMITED");
        rentalDetails.put("additionalDriver", false);
    }
}
