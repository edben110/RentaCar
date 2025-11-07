# 📖 Ejemplos de Uso - Sistema de Renta de Vehículos

## 🎯 Índice
1. [Factory Method - Creación de Vehículos](#factory-method)
2. [State Pattern - Gestión de Estados](#state-pattern)
3. [Template Method - Proceso de Renta](#template-method)
4. [Casos de Uso Completos](#casos-de-uso-completos)

---

## 1. Factory Method - Creación de Vehículos

### Ejemplo 1: Crear un vehículo económico

```java
// Obtener la factory apropiada
VehicleFactory economyFactory = new EconomyVehicleFactory();

// Crear el vehículo
Vehicle economyCar = economyFactory.orderVehicle(
    "V001",              // ID
    "Toyota",            // Marca
    "Corolla",           // Modelo
    2023,                // Año
    "Blanco",            // Color
    "ABC-123",           // Placa
    "Sucursal Centro"    // Ubicación
);

// Usar el vehículo
System.out.println("Categoría: " + economyCar.getCategory());
System.out.println("Tarifa diaria: $" + economyCar.getDailyRate());
System.out.println("Pasajeros: " + economyCar.getPassengerCapacity());
```

**Salida esperada:**
```
✓ Vehículo creado: ECONOMY Toyota Corolla 2023 (ABC-123)
  - Tarifa diaria: $25.0
  - Capacidad: 4 pasajeros
  - Seguro: BASIC
Categoría: ECONOMY
Tarifa diaria: $25.0
Pasajeros: 4
```

### Ejemplo 2: Crear un SUV

```java
VehicleFactory suvFactory = new SUVVehicleFactory();

Vehicle suv = suvFactory.orderVehicle(
    "V003",
    "Jeep",
    "Grand Cherokee",
    2024,
    "Negro",
    "GHI-789",
    "Sucursal Norte"
);

// Características específicas de SUV
if (suv instanceof SUVVehicle) {
    SUVVehicle suvCast = (SUVVehicle) suv;
    System.out.println("Tiene 4x4: " + suvCast.hasAllWheelDrive());
    System.out.println("Capacidad de carga: " + suvCast.getCargoCapacity() + "L");
}
```

### Ejemplo 3: Crear un vehículo de lujo

```java
VehicleFactory luxuryFactory = new LuxuryVehicleFactory();

Vehicle luxury = luxuryFactory.orderVehicle(
    "V005",
    "Mercedes-Benz",
    "S-Class",
    2024,
    "Plata",
    "MNO-345",
    "Sucursal VIP"
);

// Servicios VIP
if (luxury instanceof LuxuryVehicle) {
    LuxuryVehicle luxuryCast = (LuxuryVehicle) luxury;
    System.out.println("Servicio de chofer: " + luxuryCast.hasChauffeurService());
    System.out.println("Amenidades VIP: " + luxuryCast.getVIPAmenities());
}
```

### Ventaja del Factory Method:
```java
// Fácil agregar nuevas categorías sin modificar código existente
public class SportVehicleFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle(...) {
        return new SportVehicle(...);
    }
}
```

---

## 2. State Pattern - Gestión de Estados

### Ejemplo 1: Ciclo de vida básico

```java
Vehicle vehicle = /* obtener vehículo */;

// Estado inicial: AVAILABLE
vehicle.setState(new AvailableState());
System.out.println("Estado: " + vehicle.getState().getStateName());

// Cliente renta el vehículo
vehicle.getState().rent(vehicle);
// Estado cambia a: RENTED

// Cliente devuelve el vehículo
vehicle.getState().returnVehicle(vehicle);
// Estado cambia automáticamente a: CLEANING

// Se completa la limpieza
vehicle.getState().complete(vehicle);
// Estado cambia a: AVAILABLE
```

**Salida esperada:**
```
Estado: AVAILABLE
✓ Rentando vehículo: ABC-123
✓ Devolviendo vehículo: ABC-123
  → El vehículo será enviado a limpieza automáticamente
✓ Limpieza completada para: ABC-123
  → El vehículo ahora está DISPONIBLE para renta
```

### Ejemplo 2: Intentar operaciones inválidas

```java
Vehicle vehicle = /* vehículo en estado RENTED */;

// Intentar rentar un vehículo ya rentado (fallará)
boolean result = vehicle.getState().rent(vehicle);
// result = false

// Intentar enviar a mantenimiento mientras está rentado (fallará)
result = vehicle.getState().sendToMaintenance(vehicle);
// result = false
```

**Salida esperada:**
```
✗ El vehículo ya está rentado: ABC-123
✗ No se puede enviar a mantenimiento mientras está rentado
```

### Ejemplo 3: Flujo de mantenimiento

```java
Vehicle vehicle = /* vehículo AVAILABLE */;

// Enviar a mantenimiento
vehicle.getState().sendToMaintenance(vehicle);
// Estado: MAINTENANCE

// Completar mantenimiento
vehicle.getState().complete(vehicle);
// Estado: CLEANING (automático)

// Completar limpieza
vehicle.getState().complete(vehicle);
// Estado: AVAILABLE
```

### Diagrama de Transiciones:
```
AVAILABLE → rent() → RENTED
RENTED → returnVehicle() → CLEANING
CLEANING → complete() → AVAILABLE

AVAILABLE → sendToMaintenance() → MAINTENANCE
MAINTENANCE → complete() → CLEANING → complete() → AVAILABLE

CLEANING → sendToMaintenance() → MAINTENANCE
```

---

## 3. Template Method - Proceso de Renta

### Ejemplo 1: Renta de vehículo económico

```java
// Crear el proceso
RentalProcess process = new EconomyRentalProcess();

// Ejecutar el proceso completo
Map<String, Object> result = process.processRental(
    vehicle,                    // Vehículo a rentar
    "C001",                     // ID del cliente
    "Juan Pérez",               // Nombre
    LocalDate.now().plusDays(1), // Inicio
    LocalDate.now().plusDays(4)  // Fin (3 días)
);

if ((boolean) result.get("success")) {
    System.out.println("Renta exitosa!");
    System.out.println("Total: $" + result.get("totalCost"));
}
```

**Salida esperada:**
```
╔════════════════════════════════════════════════════════════╗
║        INICIANDO PROCESO DE RENTA - ECONOMY               ║
╚════════════════════════════════════════════════════════════╝

→ PASO 1: Verificando disponibilidad del vehículo...
  ✓ Vehículo disponible: ECONOMY Toyota Corolla 2023 (ABC-123)

→ PASO 2: Verificando requisitos del cliente (ECONOMY)...
  - Licencia de conducir: ✓
  - Edad mínima 21 años: ✓
  - Tarjeta de crédito: ✓
  ✓ Cliente verificado para vehículo económico

→ PASO 3: Inspeccionando vehículo (ECONOMY)...
  Checklist básico:
  - Nivel de combustible: ✓ Lleno
  - Llantas en buen estado: ✓
  - Luces funcionando: ✓
  ✓ Inspección básica completada

→ PASO 4: Calculando costos (ECONOMY)...
  - Tarifa diaria: $25.0
  - Días de renta: 3
  - Subtotal: $75.0
  - Seguro básico: $15.0
  - Impuestos (10%): $9.0
  ✓ TOTAL: $99.0

[... continúa con pasos 5-9 ...]

╔════════════════════════════════════════════════════════════╗
║           ✓ RENTA COMPLETADA EXITOSAMENTE                 ║
╚════════════════════════════════════════════════════════════╝
```

### Ejemplo 2: Renta de SUV con descuento

```java
RentalProcess process = new SUVRentalProcess();

// Renta de 8 días (aplica descuento 10%)
Map<String, Object> result = process.processRental(
    suvVehicle,
    "C002",
    "María García",
    LocalDate.now(),
    LocalDate.now().plusDays(8)  // 8 días
);

// Verificar descuento
double discount = (double) result.get("discount");
System.out.println("Descuento aplicado: $" + discount);
```

### Ejemplo 3: Renta VIP de lujo

```java
RentalProcess process = new LuxuryRentalProcess();

// Renta de 10 días con servicios VIP
Map<String, Object> result = process.processRental(
    luxuryVehicle,
    "C003",
    "Carlos Rodríguez",
    LocalDate.now(),
    LocalDate.now().plusDays(10)
);

// Servicios incluidos
System.out.println("Servicios VIP:");
System.out.println("- Chofer: " + result.get("chauffeurHours") + " horas/día");
System.out.println("- Recogida aeropuerto: " + result.get("airportPickup"));
System.out.println("- Lounge VIP: " + result.get("vipLoungeAccess"));
```

---

## 4. Casos de Uso Completos

### Caso de Uso 1: Estudiante renta auto económico para fin de semana

```java
// 1. Crear el vehículo (Factory Method)
VehicleFactory factory = new EconomyVehicleFactory();
Vehicle car = factory.orderVehicle("V001", "Toyota", "Corolla", 
                                   2023, "Blanco", "ABC-123", "Centro");

// 2. Configurar estado inicial (State Pattern)
car.setState(new AvailableState());

// 3. Procesar la renta (Template Method)
RentalProcess process = new EconomyRentalProcess();
Map<String, Object> rental = process.processRental(
    car,
    "EST001",
    "Ana López",
    LocalDate.of(2024, 12, 20),  // Viernes
    LocalDate.of(2024, 12, 22)   // Domingo
);

// 4. Verificar resultado
if ((boolean) rental.get("success")) {
    System.out.println("✓ Renta confirmada");
    System.out.println("Total a pagar: $" + rental.get("totalCost"));
    System.out.println("Estado del vehículo: " + car.getState().getStateName());
}

// Resultado: $99.00 (2 días × $25 + seguro + impuestos)
```

### Caso de Uso 2: Familia renta SUV para vacaciones

```java
// 1. Crear SUV
VehicleFactory factory = new SUVVehicleFactory();
Vehicle suv = factory.orderVehicle("V003", "Jeep", "Grand Cherokee",
                                   2024, "Negro", "GHI-789", "Norte");
suv.setState(new AvailableState());

// 2. Rentar por 10 días (aplica descuento)
RentalProcess process = new SUVRentalProcess();
Map<String, Object> rental = process.processRental(
    suv,
    "FAM001",
    "Familia Martínez",
    LocalDate.of(2024, 12, 15),
    LocalDate.of(2024, 12, 25)  // 10 días
);

// Costos:
// Base: 10 × $55 = $550
// Seguro: 10 × $15 = $150
// GPS: 10 × $8 = $80
// Descuento 10%: -$55
// Impuestos: $86.70
// TOTAL: $811.70 (ahorro de $55)
```

### Caso de Uso 3: Ejecutivo renta Mercedes para evento

```java
// 1. Crear vehículo de lujo
VehicleFactory factory = new LuxuryVehicleFactory();
Vehicle luxury = factory.orderVehicle("V005", "Mercedes-Benz", "S-Class",
                                      2024, "Plata", "MNO-345", "VIP");
luxury.setState(new AvailableState());

// 2. Renta VIP de 5 días
RentalProcess process = new LuxuryRentalProcess();
Map<String, Object> rental = process.processRental(
    luxury,
    "VIP001",
    "Roberto Sánchez",
    LocalDate.of(2024, 12, 10),
    LocalDate.of(2024, 12, 15)  // 5 días
);

// Servicios incluidos automáticamente:
// - Chofer profesional (4 horas/día)
// - Recogida en aeropuerto
// - Champagne de bienvenida
// - Lavado premium
// - Asistencia 24/7
// - Acceso lounge VIP

// Costos:
// Base: 5 × $120 = $600
// Seguro Premium: 5 × $35 = $175
// Conserjería: 5 × $25 = $125
// Descuento VIP 15%: -$90
// Impuestos: $121.50
// TOTAL: $931.50
```

### Caso de Uso 4: Mantenimiento programado

```java
// 1. Obtener vehículo
Vehicle vehicle = service.getVehicleById("V001");

// 2. Verificar que esté disponible
if (vehicle.getState().canBeRented()) {
    
    // 3. Enviar a mantenimiento
    vehicle.getState().sendToMaintenance(vehicle);
    // Estado: MAINTENANCE
    
    // 4. Simular mantenimiento (en producción sería asíncrono)
    Thread.sleep(5000); // 5 segundos
    
    // 5. Completar mantenimiento
    vehicle.getState().complete(vehicle);
    // Estado: CLEANING (automático)
    
    // 6. Completar limpieza
    vehicle.getState().complete(vehicle);
    // Estado: AVAILABLE
    
    System.out.println("Vehículo listo para renta nuevamente");
}
```

### Caso de Uso 5: Devolución con transición automática

```java
// 1. Cliente devuelve vehículo rentado
Vehicle rentedVehicle = service.getVehicleById("V002");

// Estado actual: RENTED
System.out.println("Estado antes: " + rentedVehicle.getState().getStateName());

// 2. Procesar devolución
boolean returned = rentedVehicle.getState().returnVehicle(rentedVehicle);

// Estado cambia automáticamente: RENTED → CLEANING
System.out.println("Estado después: " + rentedVehicle.getState().getStateName());

// 3. Personal de limpieza completa el trabajo
rentedVehicle.getState().complete(rentedVehicle);

// Estado final: AVAILABLE
System.out.println("Estado final: " + rentedVehicle.getState().getStateName());
```

---

## 🎯 Resumen de Beneficios

### Factory Method:
- ✅ Agregar nuevas categorías sin modificar código
- ✅ Creación consistente de objetos
- ✅ Encapsulación de lógica de creación

### State Pattern:
- ✅ Transiciones de estado controladas
- ✅ Comportamiento específico por estado
- ✅ Fácil agregar nuevos estados

### Template Method:
- ✅ Proceso estandarizado pero flexible
- ✅ Reutilización de código común
- ✅ Personalización por categoría

---

## 💡 Tips de Uso

1. **Siempre inicializa el estado** del vehículo después de crearlo
2. **Verifica la disponibilidad** antes de rentar
3. **Usa el servicio** `VehicleRentalService` para operaciones complejas
4. **Consulta el estado** antes de realizar operaciones
5. **Maneja los resultados** del Template Method para errores

---

¡Explora más el código y experimenta con diferentes escenarios! 🚀
