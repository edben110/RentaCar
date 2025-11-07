package com.carrental;

import com.carrental.models.Vehicle;
import com.carrental.services.VehicleRentalService;
import com.carrental.controllers.VehicleController;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Aplicación de demostración que integra los 3 patrones de diseño:
 * 1. FACTORY METHOD - Creación de diferentes tipos de vehículos
 * 2. STATE - Gestión de estados del vehículo
 * 3. TEMPLATE METHOD - Proceso de renta estandarizado
 */
public class CarRentalApplication {
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                  ║");
        System.out.println("║          🚗 SISTEMA DE RENTA DE VEHÍCULOS 🚗                    ║");
        System.out.println("║                                                                  ║");
        System.out.println("║      Demostración de Patrones de Diseño en Java                 ║");
        System.out.println("║                                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝\n");
        
        VehicleRentalService rentalService = new VehicleRentalService();
        
        // Iniciar servidor REST
        VehicleController controller = new VehicleController(rentalService);
        try {
            controller.startServer();
            
            System.out.println("Presiona ENTER para ver las demostraciones de los patrones de diseño...");
            System.out.println("O mantén el servidor corriendo para usar el frontend React.\n");
            
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            
            if (!input.isEmpty()) {
                // ============================================
                // DEMOSTRACIÓN 1: Factory Method Pattern
                // ============================================
                demonstrateFactoryPattern(rentalService);
                
                // ============================================
                // DEMOSTRACIÓN 2: State Pattern
                // ============================================
                demonstrateStatePattern(rentalService);
                
                // ============================================
                // DEMOSTRACIÓN 3: Template Method Pattern
                // ============================================
                demonstrateTemplateMethodPattern(rentalService);
                
                // ============================================
                // DEMOSTRACIÓN 4: Integración completa
                // ============================================
                demonstrateFullIntegration(rentalService);
                
                System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
                System.out.println("║                 ✓ DEMOSTRACIÓN COMPLETADA                        ║");
                System.out.println("╚══════════════════════════════════════════════════════════════════╝\n");
            }
            
            // Mantener el servidor corriendo
            System.out.println("\nServidor corriendo... Presiona Ctrl+C para detener.\n");
            Thread.currentThread().join();
            
        } catch (Exception e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Demuestra el patrón Factory Method
     */
    private static void demonstrateFactoryPattern(VehicleRentalService service) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN 1: FACTORY METHOD PATTERN");
        System.out.println("=".repeat(70));
        System.out.println("El patrón Factory Method se usa para crear diferentes tipos de vehículos");
        System.out.println("sin especificar la clase exacta del objeto que será creado.\n");
        
        List<Vehicle> economyVehicles = service.getVehiclesByCategory("ECONOMY");
        List<Vehicle> suvVehicles = service.getVehiclesByCategory("SUV");
        List<Vehicle> luxuryVehicles = service.getVehiclesByCategory("LUXURY");
        
        System.out.println("📋 VEHÍCULOS ECONÓMICOS (" + economyVehicles.size() + "):");
        for (Vehicle v : economyVehicles) {
            System.out.println("  • " + v + " - $" + v.getDailyRate() + "/día");
            System.out.println("    Características: " + v.getFeatures());
        }
        
        System.out.println("\n📋 VEHÍCULOS SUV (" + suvVehicles.size() + "):");
        for (Vehicle v : suvVehicles) {
            System.out.println("  • " + v + " - $" + v.getDailyRate() + "/día");
            System.out.println("    Características: " + v.getFeatures());
        }
        
        System.out.println("\n📋 VEHÍCULOS DE LUJO (" + luxuryVehicles.size() + "):");
        for (Vehicle v : luxuryVehicles) {
            System.out.println("  • " + v + " - $" + v.getDailyRate() + "/día");
            System.out.println("    Características: " + v.getFeatures());
        }
        
        waitForUser();
    }
    
    /**
     * Demuestra el patrón State
     */
    private static void demonstrateStatePattern(VehicleRentalService service) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN 2: STATE PATTERN");
        System.out.println("=".repeat(70));
        System.out.println("El patrón State permite que un objeto altere su comportamiento cuando");
        System.out.println("su estado interno cambia. El vehículo puede estar: DISPONIBLE, RENTADO,");
        System.out.println("EN MANTENIMIENTO, o EN LIMPIEZA.\n");
        
        Vehicle testVehicle = service.getVehicleById("V001");
        
        System.out.println("🚗 Vehículo de prueba: " + testVehicle);
        System.out.println("Estado inicial: " + testVehicle.getState().getStateName() + "\n");
        
        // Intentar rentar
        System.out.println("1. Intentando rentar el vehículo...");
        testVehicle.getState().rent(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Intentar rentar de nuevo (debería fallar)
        System.out.println("2. Intentando rentar de nuevo (debería fallar)...");
        testVehicle.getState().rent(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Devolver el vehículo
        System.out.println("3. Devolviendo el vehículo...");
        testVehicle.getState().returnVehicle(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Completar limpieza
        System.out.println("4. Completando proceso de limpieza...");
        testVehicle.getState().complete(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Enviar a mantenimiento
        System.out.println("5. Enviando a mantenimiento...");
        testVehicle.getState().sendToMaintenance(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Completar mantenimiento
        System.out.println("6. Completando mantenimiento...");
        testVehicle.getState().complete(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        // Completar limpieza final
        System.out.println("7. Completando limpieza final...");
        testVehicle.getState().complete(testVehicle);
        System.out.println("   Estado actual: " + testVehicle.getState().getStateName() + "\n");
        
        waitForUser();
    }
    
    /**
     * Demuestra el patrón Template Method
     */
    private static void demonstrateTemplateMethodPattern(VehicleRentalService service) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN 3: TEMPLATE METHOD PATTERN");
        System.out.println("=".repeat(70));
        System.out.println("El patrón Template Method define el esqueleto de un algoritmo en una");
        System.out.println("operación, delegando algunos pasos a las subclases. Cada categoría de");
        System.out.println("vehículo tiene su propio proceso de renta personalizado.\n");
        
        LocalDate startDate = LocalDate.now().plusDays(1);
        LocalDate endDate = startDate.plusDays(3);
        
        // Proceso de renta ECONOMY
        System.out.println("\n" + "─".repeat(70));
        System.out.println("PROCESO 1: Renta de vehículo ECONÓMICO");
        System.out.println("─".repeat(70));
        Map<String, Object> economyRental = service.rentVehicle(
            "V002", "C001", "Juan Pérez", startDate, endDate
        );
        
        waitForUser();
        
        // Proceso de renta SUV
        System.out.println("\n" + "─".repeat(70));
        System.out.println("PROCESO 2: Renta de vehículo SUV");
        System.out.println("─".repeat(70));
        Map<String, Object> suvRental = service.rentVehicle(
            "V003", "C002", "María García", startDate, endDate.plusDays(5)
        );
        
        waitForUser();
        
        // Proceso de renta LUXURY
        System.out.println("\n" + "─".repeat(70));
        System.out.println("PROCESO 3: Renta de vehículo de LUJO");
        System.out.println("─".repeat(70));
        Map<String, Object> luxuryRental = service.rentVehicle(
            "V005", "C003", "Carlos Rodríguez", startDate, endDate.plusDays(10)
        );
        
        waitForUser();
    }
    
    /**
     * Demuestra la integración completa de todos los patrones
     */
    private static void demonstrateFullIntegration(VehicleRentalService service) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN 4: INTEGRACIÓN COMPLETA");
        System.out.println("=".repeat(70));
        System.out.println("Demostración del flujo completo integrando los 3 patrones:\n");
        
        // Mostrar inventario actual
        service.displayInventoryStatus();
        
        // Mostrar solo vehículos disponibles
        List<Vehicle> available = service.getAvailableVehicles();
        System.out.println("📍 Vehículos disponibles para renta: " + available.size());
        for (Vehicle v : available) {
            System.out.println("   • " + v + " (" + v.getState().getStateName() + ")");
        }
        
        System.out.println("\n✓ Sistema funcionando correctamente con todos los patrones integrados:");
        System.out.println("  1. Factory Method: Creación flexible de diferentes tipos de vehículos");
        System.out.println("  2. State: Gestión automática de estados del ciclo de vida");
        System.out.println("  3. Template Method: Procesos de renta estandarizados pero personalizables");
    }
    
    /**
     * Pausa para que el usuario pueda leer la salida
     */
    private static void waitForUser() {
        System.out.println("\n[Presione Enter para continuar...]");
        try {
            System.in.read();
        } catch (Exception e) {
            // Ignorar
        }
    }
}
