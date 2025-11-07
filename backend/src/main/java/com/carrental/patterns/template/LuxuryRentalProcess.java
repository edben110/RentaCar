package com.carrental.patterns.template;

import com.carrental.models.LuxuryVehicle;

/**
 * Proceso de renta para vehículos de lujo
 */
public class LuxuryRentalProcess extends RentalProcess {
    
    @Override
    protected boolean verifyCustomer() {
        System.out.println("→ PASO 2: Verificando requisitos del cliente (LUXURY)...");
        System.out.println("  - Licencia de conducir internacional: ✓");
        System.out.println("  - Edad mínima 25 años: ✓");
        System.out.println("  - Experiencia de conducción (5+ años): ✓");
        System.out.println("  - Tarjeta de crédito premium: ✓");
        System.out.println("  - Verificación de crédito: ✓ Aprobada");
        System.out.println("  - Depósito de garantía: $500");
        System.out.println("  ✓ Cliente VIP verificado para vehículo de lujo");
        
        rentalDetails.put("vipStatus", true);
        rentalDetails.put("securityDeposit", 500.0);
        return true;
    }
    
    @Override
    protected boolean inspectVehicle() {
        System.out.println("→ PASO 3: Inspeccionando vehículo (LUXURY)...");
        
        LuxuryVehicle luxuryVehicle = (LuxuryVehicle) vehicle;
        
        System.out.println("  Checklist Premium VIP:");
        System.out.println("  - Nivel de combustible: ✓ Lleno (Premium)");
        System.out.println("  - Estado de llantas premium: ✓");
        System.out.println("  - Sistema de sonido Bose: ✓ Funcional");
        System.out.println("  - Asientos de cuero: ✓ Impecables");
        System.out.println("  - Techo panorámico: ✓");
        System.out.println("  - Sistema de navegación: ✓");
        System.out.println("  - Cámara 360°: ✓");
        System.out.println("  - Sistema de masaje: ✓");
        System.out.println("  - WiFi a bordo: ✓");
        System.out.println("  - Amenidades VIP: " + luxuryVehicle.getVIPAmenities());
        System.out.println("  - Limpieza detallada: ✓ Certificada");
        System.out.println("  - Servicio de chofer: " + (luxuryVehicle.hasChauffeurService() ? "Disponible" : "N/A"));
        System.out.println("  ✓ Inspección premium completada");
        
        rentalDetails.put("chauffeurService", luxuryVehicle.hasChauffeurService());
        rentalDetails.put("vipAmenities", luxuryVehicle.getVIPAmenities());
        rentalDetails.put("premiumInspection", true);
        
        return true;
    }
    
    @Override
    protected void calculateCosts() {
        System.out.println("→ PASO 4: Calculando costos (LUXURY)...");
        
        double dailyRate = vehicle.getDailyRate();
        double baseCost = dailyRate * rentalDays;
        double premiumInsurance = 35.0 * rentalDays; // Seguro premium $35/día
        double conciergeService = 25.0 * rentalDays; // Servicio de conserjería
        double taxes = baseCost * 0.15; // 15% impuestos
        
        // Beneficios VIP
        double discount = 0;
        if (rentalDays >= 5) {
            discount = baseCost * 0.15; // 15% descuento VIP
            System.out.println("  🌟 Descuento VIP aplicado (5+ días): 15%");
        }
        
        // Servicios premium incluidos (sin cargo adicional)
        System.out.println("  🎁 Servicios premium incluidos sin cargo:");
        System.out.println("     - Limpieza premium del vehículo");
        System.out.println("     - Entrega y recogida en ubicación preferida");
        System.out.println("     - Servicio de chofer (4 horas/día)");
        System.out.println("     - Champagne de bienvenida");
        
        totalCost = baseCost + premiumInsurance + conciergeService + taxes - discount;
        
        System.out.println("  - Tarifa diaria: $" + dailyRate);
        System.out.println("  - Días de renta: " + rentalDays);
        System.out.println("  - Subtotal: $" + baseCost);
        System.out.println("  - Seguro premium: $" + premiumInsurance);
        System.out.println("  - Servicio de conserjería: $" + conciergeService);
        System.out.println("  - Impuestos (15%): $" + taxes);
        if (discount > 0) {
            System.out.println("  - Descuento VIP: -$" + discount);
        }
        System.out.println("  ✓ TOTAL VIP: $" + totalCost);
        
        rentalDetails.put("dailyRate", dailyRate);
        rentalDetails.put("premiumInsurance", premiumInsurance);
        rentalDetails.put("conciergeService", conciergeService);
        rentalDetails.put("taxes", taxes);
        rentalDetails.put("discount", discount);
    }
    
    @Override
    protected void generateContract() {
        System.out.println("→ PASO 5: Generando contrato (LUXURY)...");
        System.out.println("  - Tipo de contrato: VIP Platinum");
        System.out.println("  - Cobertura: Seguro todo riesgo + Asistencia 24/7");
        System.out.println("  - Kilometraje: Ilimitado");
        System.out.println("  - Conductores adicionales: 2 incluidos");
        System.out.println("  - Servicio de conserjería: 24/7");
        System.out.println("  - Reemplazo inmediato en caso de falla");
        System.out.println("  ✓ Contrato VIP Platinum generado");
        
        rentalDetails.put("contractType", "VIP_PLATINUM");
        rentalDetails.put("mileageLimit", "UNLIMITED");
        rentalDetails.put("additionalDrivers", 2);
        rentalDetails.put("concierge24x7", true);
        rentalDetails.put("instantReplacement", true);
    }
    
    @Override
    protected void addAdditionalServices() {
        System.out.println("→ PASO 8: Servicios adicionales VIP (LUXURY)...");
        System.out.println("  ✓ Servicio de chofer profesional (4h/día incluidas)");
        System.out.println("  ✓ Entrega y recogida en aeropuerto sin cargo");
        System.out.println("  ✓ Lavado premium antes de cada uso");
        System.out.println("  ✓ Asistencia prioritaria 24/7");
        System.out.println("  ✓ Acceso a lounge VIP de la compañía");
        System.out.println("  ✓ Champagne y amenidades de cortesía");
        System.out.println("  ✓ Upgrade gratuito según disponibilidad");
        
        rentalDetails.put("chauffeurHours", 4);
        rentalDetails.put("airportPickup", true);
        rentalDetails.put("premiumWash", true);
        rentalDetails.put("priority24x7", true);
        rentalDetails.put("vipLoungeAccess", true);
        rentalDetails.put("welcomeAmenities", true);
        rentalDetails.put("freeUpgrade", "Subject to availability");
    }
}
