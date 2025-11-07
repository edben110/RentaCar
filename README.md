# 🚗 Sistema de Renta de Vehículos

Sistema completo de renta de vehículos implementado en **Java** (backend) y **React** (frontend), 
demostrando 3 patrones de diseño fundamentales.

## 📋 Tabla de Contenidos

- [Patrones de Diseño Implementados](#patrones-de-diseño-implementados)
- [Arquitectura del Sistema](#arquitectura-del-sistema)
- [Tecnologías Utilizadas](#tecnologías-utilizadas)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Instalación y Ejecución](#instalación-y-ejecución)
- [Funcionalidades](#funcionalidades)
- [Casos de Uso](#casos-de-uso)

---

## 🎯 Patrones de Diseño Implementados

### 1. **Factory Method** (Patrón Creacional)

**Propósito**: Define una interfaz para crear objetos, pero permite que las subclases 
decidan qué clase instanciar.

**Implementación**:
- `VehicleFactory` (abstracta): Define el método `createVehicle()`
- `EconomyVehicleFactory`: Crea vehículos económicos
- `SUVVehicleFactory`: Crea vehículos SUV
- `LuxuryVehicleFactory`: Crea vehículos de lujo

**Beneficio**: Permite agregar nuevas categorías de vehículos sin modificar el código 
existente (Principio Open/Closed).

```java
VehicleFactory factory = new SUVVehicleFactory();
Vehicle suv = factory.orderVehicle("V003", "Jeep", "Grand Cherokee", 
                                   2024, "Negro", "GHI-789", "Centro");
```

---

### 2. **State** (Patrón de Comportamiento)

**Propósito**: Permite que un objeto altere su comportamiento cuando su estado interno cambia.

**Implementación**:
- `VehicleState` (interfaz): Define operaciones comunes
- `AvailableState`: Vehículo disponible para renta
- `RentedState`: Vehículo rentado actualmente
- `MaintenanceState`: Vehículo en mantenimiento
- `CleaningState`: Vehículo en proceso de limpieza

**Beneficio**: Encapsula los comportamientos específicos de cada estado y facilita 
agregar nuevos estados sin modificar la clase Vehicle.

```java
vehicle.getState().rent(vehicle);        // Transición a RentedState
vehicle.getState().returnVehicle(vehicle); // Transición a CleaningState
vehicle.getState().complete(vehicle);     // Transición a AvailableState
```

---

### 3. **Template Method** (Patrón de Comportamiento)

**Propósito**: Define el esqueleto de un algoritmo en una operación, delegando algunos 
pasos a las subclases.

**Implementación**:
- `RentalProcess` (abstracta): Define el proceso completo de renta
- `EconomyRentalProcess`: Proceso para vehículos económicos
- `SUVRentalProcess`: Proceso para SUVs (con servicios adicionales)
- `LuxuryRentalProcess`: Proceso VIP para vehículos de lujo

**Pasos del Proceso**:
1. ✓ Verificar disponibilidad (común)
2. ✓ Verificar cliente (específico por categoría)
3. ✓ Inspeccionar vehículo (específico por categoría)
4. ✓ Calcular costos (específico por categoría)
5. ✓ Generar contrato (específico por categoría)
6. ✓ Procesar pago (común)
7. ✓ Entregar vehículo (común)
8. ✓ Servicios adicionales (hook opcional)
9. ✓ Finalizar proceso (común)

**Beneficio**: Garantiza consistencia en el proceso mientras permite personalización.

```java
RentalProcess process = new LuxuryRentalProcess();
Map<String, Object> result = process.processRental(vehicle, customerId, 
                                                    customerName, startDate, endDate);
```

---

## 🏗️ Arquitectura del Sistema

```
┌─────────────────────────────────────────────────────────────┐
│                     FRONTEND (React)                        │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │   Catalog    │  │  Rental Form │  │    Status    │     │
│  │  Component   │  │   Component  │  │   Display    │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
│           │                │                  │            │
│           └────────────────┴──────────────────┘            │
│                          │                                 │
│                 ┌────────▼────────┐                        │
│                 │  API Service    │                        │
│                 └────────┬────────┘                        │
└──────────────────────────┼─────────────────────────────────┘
                           │ REST API
┌──────────────────────────▼─────────────────────────────────┐
│                  BACKEND (Java Spring Boot)                │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐    │
│  │ Controllers  │  │   Services   │  │  Repositories│    │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘    │
│         │                 │                  │            │
│         └─────────────────┴──────────────────┘            │
│                          │                                │
│         ┌────────────────┴────────────────┐               │
│         │      Design Patterns Layer      │               │
│  ┌──────▼────────┐ ┌──────────┐ ┌───────▼──────┐        │
│  │    Factory    │ │   State  │ │   Template   │        │
│  │    Method     │ │  Pattern │ │    Method    │        │
│  └───────────────┘ └──────────┘ └──────────────┘        │
│                          │                                │
│         ┌────────────────┴────────────────┐               │
│         │          Domain Models          │               │
│  ┌──────▼────────┐ ┌──────────┐ ┌───────▼──────┐        │
│  │   Vehicle     │ │   Rental │ │   Customer   │        │
│  │   Hierarchy   │ │          │ │              │        │
│  └───────────────┘ └──────────┘ └──────────────┘        │
└────────────────────────────────────────────────────────────┘
```

---

## 💻 Tecnologías Utilizadas

### Backend
- **Java 17+**
- **Spring Boot 3.x** (opcional para REST API)
- **Maven** (gestión de dependencias)

### Frontend
- **React 18**
- **JavaScript ES6+**
- **CSS3** (diseño responsivo)
- **Fetch API** (comunicación con backend)

---

## 📂 Estructura del Proyecto

```
car-rental-system/
│
├── backend/
│   └── src/main/java/com/carrental/
│       ├── models/
│       │   ├── Vehicle.java (abstracta)
│       │   ├── EconomyVehicle.java
│       │   ├── SUVVehicle.java
│       │   └── LuxuryVehicle.java
│       │
│       ├── patterns/
│       │   ├── factory/
│       │   │   ├── VehicleFactory.java
│       │   │   ├── EconomyVehicleFactory.java
│       │   │   ├── SUVVehicleFactory.java
│       │   │   └── LuxuryVehicleFactory.java
│       │   │
│       │   ├── state/
│       │   │   ├── VehicleState.java
│       │   │   ├── AvailableState.java
│       │   │   ├── RentedState.java
│       │   │   ├── MaintenanceState.java
│       │   │   └── CleaningState.java
│       │   │
│       │   └── template/
│       │       ├── RentalProcess.java
│       │       ├── EconomyRentalProcess.java
│       │       ├── SUVRentalProcess.java
│       │       └── LuxuryRentalProcess.java
│       │
│       ├── services/
│       │   └── VehicleRentalService.java
│       │
│       └── CarRentalApplication.java
│
└── frontend/
    └── src/
        ├── components/
        │   ├── VehicleCatalog.jsx
        │   ├── VehicleCatalog.css
        │   ├── RentalForm.jsx
        │   └── RentalForm.css
        │
        ├── services/
        │   └── CarRentalService.js
        │
        ├── App.jsx
        ├── App.css
        └── index.js
```

---

## 🚀 Instalación y Ejecución

### Backend (Java)

1. **Compilar el proyecto**:
```bash
cd backend
javac -d bin src/main/java/com/carrental/**/*.java
```

2. **Ejecutar la aplicación de demostración**:
```bash
java -cp bin com.carrental.CarRentalApplication
```

### Frontend (React)

1. **Instalar dependencias**:
```bash
cd frontend
npm install
```

2. **Iniciar el servidor de desarrollo**:
```bash
npm start
```

La aplicación estará disponible en: `http://localhost:3000`

---

## ✨ Funcionalidades

### 1. Catálogo de Vehículos
- ✅ Visualización de todos los vehículos disponibles
- ✅ Filtrado por categoría (Económico, SUV, Lujo)
- ✅ Información detallada de cada vehículo
- ✅ Tarifa diaria y características

### 2. Proceso de Renta
- ✅ Formulario de información del cliente
- ✅ Validación de requisitos por categoría:
  - **Económico**: 21+ años
  - **SUV**: 23+ años, depósito $200
  - **Luxury**: 25+ años, depósito $500
- ✅ Selección de fechas
- ✅ Cálculo automático de costos
- ✅ Confirmación y resumen de renta

### 3. Gestión de Estados
- ✅ **Disponible**: Listo para rentar
- ✅ **Rentado**: En uso por cliente
- ✅ **Mantenimiento**: Servicio técnico
- ✅ **Limpieza**: Proceso de limpieza

### 4. Cálculo Inteligente de Costos
- ✅ Tarifa base por día según categoría
- ✅ Seguro según nivel:
  - Económico: $5/día (básico)
  - SUV: $15/día (completo)
  - Luxury: $35/día (premium)
- ✅ Servicios adicionales automáticos
- ✅ Descuentos por renta prolongada:
  - SUV: 10% en 7+ días
  - Luxury: 15% en 5+ días
- ✅ Impuestos según categoría

---

## 📊 Casos de Uso

### Caso 1: Renta Básica (Económico)
```
Cliente: Juan Pérez, 22 años
Vehículo: Toyota Corolla 2023 (Económico)
Período: 3 días
Cálculo:
  - Base: 3 × $25 = $75.00
  - Seguro: 3 × $5 = $15.00
  - Impuestos (10%): $9.00
  Total: $99.00
```

### Caso 2: Renta con Descuento (SUV)
```
Cliente: María García, 28 años
Vehículo: Jeep Grand Cherokee 2024 (SUV)
Período: 8 días
Cálculo:
  - Base: 8 × $55 = $440.00
  - Seguro: 8 × $15 = $120.00
  - GPS: 8 × $8 = $64.00
  - Descuento 10%: -$44.00
  - Impuestos (12%): $69.60
  Total: $649.60
```

### Caso 3: Renta VIP (Luxury)
```
Cliente: Carlos Rodríguez, 35 años
Vehículo: Mercedes-Benz S-Class 2024 (Luxury)
Período: 5 días
Cálculo:
  - Base: 5 × $120 = $600.00
  - Seguro Premium: 5 × $35 = $175.00
  - Conserjería: 5 × $25 = $125.00
  - Descuento VIP 15%: -$90.00
  - Impuestos (15%): $121.50
  Total: $931.50

Servicios VIP incluidos:
  ✓ Chofer profesional (4h/día)
  ✓ Recogida en aeropuerto
  ✓ Champagne de bienvenida
  ✓ Lavado premium
  ✓ Asistencia 24/7
```

---

## 🎓 Conceptos Demostrados

### Principios SOLID
- **Single Responsibility**: Cada clase tiene una responsabilidad única
- **Open/Closed**: Abierto para extensión, cerrado para modificación
- **Liskov Substitution**: Las subclases son intercambiables con sus clases base
- **Interface Segregation**: Interfaces específicas para cada propósito
- **Dependency Inversion**: Dependencia de abstracciones, no de implementaciones

### Buenas Prácticas
- ✅ Código modular y reutilizable
- ✅ Separación de responsabilidades
- ✅ Encapsulamiento efectivo
- ✅ Polimorfismo bien aplicado
- ✅ Comentarios y documentación
- ✅ Manejo de errores
- ✅ Validaciones en múltiples capas

---

## 📝 Notas Importantes

1. **Factory Method** permite agregar nuevas categorías sin modificar código existente
2. **State Pattern** facilita la gestión del ciclo de vida del vehículo
3. **Template Method** garantiza consistencia en procesos complejos
4. El sistema es **escalable** y **mantenible**
5. Fácil de **extender** con nuevas funcionalidades

---

## 🤝 Contribuciones

Este es un proyecto educativo para demostrar patrones de diseño en Java y React.
¡Las contribuciones son bienvenidas!

---

## 📄 Licencia

Proyecto educativo - Uso libre para fines académicos

---

## 👨‍💻 Autor

Sistema desarrollado como demostración de patrones de diseño GoF (Gang of Four)

**Fecha**: 2024
