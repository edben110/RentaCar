package com.carrental.patterns.template;

import com.carrental.models.Vehicle;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * PATRÓN TEMPLATE METHOD
 * Define el esqueleto del algoritmo de renta en un método (template),
 * delegando algunos pasos a las subclases
 */
public abstract class RentalProcess {
    
    protected Vehicle vehicle;
    protected String customerId;
    protected String customerName;
    protected LocalDate startDate;
    protected LocalDate endDate;
    protected int rentalDays;
    protected double totalCost;
    protected Map<String, Object> rentalDetails;
    
    /**
     * TEMPLATE METHOD - Define el algoritmo completo
     * Este método NO debe ser sobrescrito por las subclases
     */
    public final Map<String, Object> processRental(Vehicle vehicle, String customerId, 
                                                    String customerName, LocalDate startDate, 
                                                    LocalDate endDate) {
        this.vehicle = vehicle;
        this.customerId = customerId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentalDays = (int) (endDate.toEpochDay() - startDate.toEpochDay());
        this.rentalDetails = new HashMap<>();
        
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        INICIANDO PROCESO DE RENTA - " + vehicle.getCategory() + "         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Paso 1: Verificar disponibilidad (común)
        if (!checkAvailability()) {
            rentalDetails.put("success", false);
            rentalDetails.put("message", "Vehículo no disponible");
            return rentalDetails;
        }
        
        // Paso 2: Verificar cliente (específico por categoría)
        if (!verifyCustomer()) {
            rentalDetails.put("success", false);
            rentalDetails.put("message", "Cliente no cumple requisitos");
            return rentalDetails;
        }
        
        // Paso 3: Inspeccionar vehículo (específico por categoría)
        if (!inspectVehicle()) {
            rentalDetails.put("success", false);
            rentalDetails.put("message", "Vehículo no pasó la inspección");
            return rentalDetails;
        }
        
        // Paso 4: Calcular costos (específico por categoría)
        calculateCosts();
        
        // Paso 5: Generar contrato (específico por categoría)
        generateContract();
        
        // Paso 6: Procesar pago (común con hook)
        if (!processPayment()) {
            rentalDetails.put("success", false);
            rentalDetails.put("message", "Pago rechazado");
            return rentalDetails;
        }
        
        // Paso 7: Entregar vehículo (común)
        deliverVehicle();
        
        // Paso 8: Hook opcional para servicios adicionales
        addAdditionalServices();
        
        // Paso 9: Finalizar y generar resumen
        finalizeProcess();
        
        rentalDetails.put("success", true);
        rentalDetails.put("message", "Renta procesada exitosamente");
        
        return rentalDetails;
    }
    
    // ============================================
    // MÉTODOS COMUNES (implementados aquí)
    // ============================================
    
    private boolean checkAvailability() {
        System.out.println("→ PASO 1: Verificando disponibilidad del vehículo...");
        
        if (vehicle.getState() == null || !vehicle.getState().canBeRented()) {
            System.out.println("  ✗ Vehículo no disponible (Estado: " + 
                             (vehicle.getState() != null ? vehicle.getState().getStateName() : "UNKNOWN") + ")");
            return false;
        }
        
        System.out.println("  ✓ Vehículo disponible: " + vehicle);
        return true;
    }
    
    private boolean processPayment() {
        System.out.println("→ PASO 6: Procesando pago...");
        System.out.println("  $ Monto total: $" + totalCost);
        
        // Simular procesamiento de pago
        boolean paymentSuccess = true; // En producción, aquí iría la integración con pasarela de pago
        
        if (paymentSuccess) {
            System.out.println("  ✓ Pago aprobado");
            rentalDetails.put("paymentStatus", "APPROVED");
            rentalDetails.put("totalCost", totalCost);
            return true;
        } else {
            System.out.println("  ✗ Pago rechazado");
            return false;
        }
    }
    
    private void deliverVehicle() {
        System.out.println("→ PASO 7: Entregando vehículo...");
        
        // Cambiar estado del vehículo a RENTADO
        vehicle.getState().rent(vehicle);
        
        System.out.println("  ✓ Vehículo entregado al cliente");
        System.out.println("  📍 Ubicación de entrega: " + vehicle.getCurrentLocation());
        
        rentalDetails.put("vehicleId", vehicle.getId());
        rentalDetails.put("licensePlate", vehicle.getLicensePlate());
        rentalDetails.put("deliveryLocation", vehicle.getCurrentLocation());
    }
    
    private void finalizeProcess() {
        System.out.println("\n→ PASO 9: Finalizando proceso...");
        
        rentalDetails.put("customerId", customerId);
        rentalDetails.put("customerName", customerName);
        rentalDetails.put("startDate", startDate.toString());
        rentalDetails.put("endDate", endDate.toString());
        rentalDetails.put("rentalDays", rentalDays);
        rentalDetails.put("vehicleCategory", vehicle.getCategory());
        
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           ✓ RENTA COMPLETADA EXITOSAMENTE                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("Cliente: " + customerName);
        System.out.println("Vehículo: " + vehicle);
        System.out.println("Período: " + startDate + " hasta " + endDate + " (" + rentalDays + " días)");
        System.out.println("Total: $" + totalCost);
        System.out.println("════════════════════════════════════════════════════════════\n");
    }
    
    // ============================================
    // MÉTODOS ABSTRACTOS (deben ser implementados por subclases)
    // ============================================
    
    /**
     * Verifica que el cliente cumple los requisitos para rentar este tipo de vehículo
     */
    protected abstract boolean verifyCustomer();
    
    /**
     * Realiza inspección específica según el tipo de vehículo
     */
    protected abstract boolean inspectVehicle();
    
    /**
     * Calcula costos específicos según el tipo de vehículo
     */
    protected abstract void calculateCosts();
    
    /**
     * Genera contrato específico según el tipo de vehículo
     */
    protected abstract void generateContract();
    
    // ============================================
    // HOOK METHOD (opcional, con implementación por defecto)
    // ============================================
    
    /**
     * Hook para agregar servicios adicionales
     * Las subclases pueden sobrescribirlo si lo necesitan
     */
    protected void addAdditionalServices() {
        System.out.println("→ PASO 8: Servicios adicionales...");
        System.out.println("  (Sin servicios adicionales)");
    }
}
