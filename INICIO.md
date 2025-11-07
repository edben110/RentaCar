# 🚗 Sistema de Renta de Vehículos - Índice Principal

¡Bienvenido al Sistema de Renta de Vehículos! Este proyecto demuestra la implementación 
de 3 patrones de diseño en Java y React.

---

## 📚 Documentación Disponible

### 🚀 Para Empezar Rápidamente:
1. **[QUICKSTART.md](QUICKSTART.md)** ⭐ **COMIENZA AQUÍ**
   - Instrucciones de instalación
   - Cómo compilar y ejecutar
   - Solución de problemas comunes

### 📖 Documentación Completa:
2. **[README.md](README.md)**
   - Descripción completa del sistema
   - Arquitectura y tecnologías
   - Estructura del proyecto
   - Funcionalidades implementadas

3. **[PROYECTO-COMPLETO.md](PROYECTO-COMPLETO.md)**
   - Resumen ejecutivo del proyecto
   - Lista de todos los componentes
   - Características implementadas
   - Próximos pasos sugeridos

4. **[EJEMPLOS-USO.md](EJEMPLOS-USO.md)**
   - Ejemplos de código de cada patrón
   - Casos de uso completos
   - Snippets listos para usar
   - Tips y mejores prácticas

5. **[UML-Diagram.puml](UML-Diagram.puml)**
   - Diagrama de clases UML
   - Relaciones entre patrones
   - Vista arquitectónica

---

## 🎯 Los 3 Patrones Implementados

### 1. 🏭 Factory Method (Creacional)
**Ubicación**: `backend/src/main/java/com/carrental/patterns/factory/`

**Propósito**: Crear diferentes tipos de vehículos sin especificar la clase exacta.

**Archivos**:
- `VehicleFactory.java` - Factory abstracta
- `EconomyVehicleFactory.java`
- `SUVVehicleFactory.java`
- `LuxuryVehicleFactory.java`

### 2. 🔄 State Pattern (Comportamiento)
**Ubicación**: `backend/src/main/java/com/carrental/patterns/state/`

**Propósito**: Gestionar el ciclo de vida del vehículo con transiciones controladas.

**Estados**:
- `AvailableState.java` - Disponible para renta
- `RentedState.java` - Actualmente rentado
- `MaintenanceState.java` - En mantenimiento
- `CleaningState.java` - En limpieza

### 3. 📋 Template Method (Comportamiento)
**Ubicación**: `backend/src/main/java/com/carrental/patterns/template/`

**Propósito**: Definir el proceso estándar de renta con personalización por categoría.

**Procesos**:
- `RentalProcess.java` - Plantilla base (9 pasos)
- `EconomyRentalProcess.java` - Proceso básico
- `SUVRentalProcess.java` - Proceso con extras
- `LuxuryRentalProcess.java` - Proceso VIP

---

## 📂 Estructura del Proyecto

```
car-rental-system/
│
├── 📖 DOCUMENTACIÓN
│   ├── QUICKSTART.md          ← Comienza aquí
│   ├── README.md              
│   ├── PROYECTO-COMPLETO.md   
│   ├── EJEMPLOS-USO.md        
│   └── UML-Diagram.puml       
│
├── 🔧 SCRIPTS DE EJECUCIÓN
│   ├── build.sh / build.bat   ← Compilar
│   └── run.sh / run.bat       ← Ejecutar
│
├── ☕ BACKEND (Java)
│   └── backend/src/main/java/com/carrental/
│       ├── models/            → 4 archivos (Vehicle + 3 tipos)
│       ├── patterns/
│       │   ├── factory/       → 4 archivos (Factory Method)
│       │   ├── state/         → 5 archivos (State Pattern)
│       │   └── template/      → 4 archivos (Template Method)
│       ├── services/          → 1 archivo (Service principal)
│       └── CarRentalApplication.java (Demo)
│
└── ⚛️ FRONTEND (React)
    └── frontend/src/
        ├── components/        → 4 archivos (UI components)
        ├── services/          → 1 archivo (API service)
        ├── App.jsx            → Componente principal
        └── App.css            → Estilos globales

Total: 22 archivos Java + 7 archivos React + 5 documentos
```

---

## ⚡ Inicio Rápido (3 Pasos)

### Paso 1: Compilar el Backend
```bash
# Linux/Mac
./build.sh

# Windows
build.bat
```

### Paso 2: Ejecutar la Demo
```bash
# Linux/Mac
./run.sh

# Windows
run.bat
```

### Paso 3: Ver el Frontend (opcional)
```bash
cd frontend
npm install
npm start
```

---

## 🎓 Contenido Educativo

### Conceptos Demostrados:
✅ Patrones de Diseño GoF (Gang of Four)
✅ Principios SOLID
✅ Programación Orientada a Objetos
✅ Arquitectura limpia
✅ Separación de responsabilidades
✅ Polimorfismo y herencia
✅ Interfaces y clases abstractas
✅ Encapsulamiento

### Tecnologías:
- **Backend**: Java 17+
- **Frontend**: React 18, JavaScript ES6+, CSS3
- **Patrones**: Factory Method, State, Template Method

---

## 📊 Datos del Sistema

### Categorías de Vehículos:

#### 🚗 ECONÓMICO ($25/día)
- Toyota Corolla 2023
- Honda Civic 2023
- **Requisitos**: 21+ años

#### 🚙 SUV ($55/día)
- Jeep Grand Cherokee 2024
- Toyota Highlander 2024
- **Requisitos**: 23+ años, Depósito $200
- **Extras**: GPS, 4x4, Descuento 10% (7+ días)

#### 🏎️ LUJO ($120/día)
- Mercedes-Benz S-Class 2024
- BMW 7 Series 2024
- **Requisitos**: 25+ años, Depósito $500
- **Extras**: Chofer, Conserjería, Descuento 15% (5+ días)

---

## 🎯 Casos de Uso Típicos

### 1. Estudiante - Fin de Semana
```
Vehículo: Toyota Corolla (Económico)
Período: 2 días
Costo: $99.00
```

### 2. Familia - Vacaciones
```
Vehículo: Jeep Grand Cherokee (SUV)
Período: 10 días
Costo: $811.70 (con descuento)
```

### 3. Ejecutivo - Evento VIP
```
Vehículo: Mercedes S-Class (Lujo)
Período: 5 días
Costo: $931.50 (con servicios VIP)
```

---

## 🔗 Enlaces Rápidos

- [Ver código de Factory Method](backend/src/main/java/com/carrental/patterns/factory/)
- [Ver código de State Pattern](backend/src/main/java/com/carrental/patterns/state/)
- [Ver código de Template Method](backend/src/main/java/com/carrental/patterns/template/)
- [Ver componentes React](frontend/src/components/)
- [Ver ejemplos de uso completos](EJEMPLOS-USO.md)

---

## ✨ Características Destacadas

### Backend:
✅ 3 patrones de diseño implementados correctamente
✅ Código extensamente comentado
✅ Validaciones por categoría
✅ Cálculo dinámico de costos
✅ Sistema de descuentos
✅ Transiciones de estado controladas
✅ Demo interactiva completa

### Frontend:
✅ Interfaz moderna y responsiva
✅ Catálogo con filtros
✅ Formulario multi-paso
✅ Validaciones en tiempo real
✅ Cálculo automático de costos
✅ Experiencia de usuario fluida

---

## 🤝 Uso del Proyecto

Este proyecto es ideal para:
- 📚 Aprender patrones de diseño
- 🎓 Proyectos universitarios
- 💼 Portfolio profesional
- 🔧 Base para sistemas reales
- 👨‍🏫 Material de enseñanza

---

## 📞 Siguiente Paso

👉 **[Abre QUICKSTART.md para comenzar](QUICKSTART.md)**

O explora cualquier otro documento según tu necesidad.

---

## 💡 Nota Final

Este sistema está completamente funcional y listo para usar. El código está 
diseñado para ser fácil de entender, modificar y extender.

**¡Disfruta aprendiendo y desarrollando!** 🚀

---

*Proyecto educativo - Sistema de Renta de Vehículos*  
*Implementación de Factory Method, State Pattern y Template Method*  
*Java + React - 2024*
