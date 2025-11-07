# 🚀 Guía de Inicio Rápido

## ⚡ Inicio Rápido - Backend Java

### Linux / macOS:
```bash
# 1. Dar permisos de ejecución
chmod +x build.sh run.sh

# 2. Compilar
./build.sh

# 3. Ejecutar
./run.sh
```

### Windows:
```batch
# 1. Compilar
build.bat

# 2. Ejecutar
run.bat
```

### Compilación Manual:
```bash
# Crear directorio
mkdir bin

# Compilar
javac -d bin backend/src/main/java/com/carrental/**/*.java

# Ejecutar
java -cp bin com.carrental.CarRentalApplication
```

---

## 🎨 Inicio Rápido - Frontend React

```bash
# 1. Instalar dependencias
cd frontend
npm install

# 2. Iniciar servidor de desarrollo
npm start

# La aplicación se abrirá en http://localhost:3000
```

---

## 📊 Salida Esperada del Backend

Al ejecutar la aplicación Java verás:

```
╔══════════════════════════════════════════════════════════════════╗
║          🚗 SISTEMA DE RENTA DE VEHÍCULOS 🚗                    ║
║      Demostración de Patrones de Diseño en Java                 ║
╚══════════════════════════════════════════════════════════════════╝

✓ Inventario inicializado con 6 vehículos

======================================================================
DEMOSTRACIÓN 1: FACTORY METHOD PATTERN
======================================================================
[Muestra cómo se crean diferentes tipos de vehículos]

======================================================================
DEMOSTRACIÓN 2: STATE PATTERN
======================================================================
[Muestra las transiciones entre estados del vehículo]

======================================================================
DEMOSTRACIÓN 3: TEMPLATE METHOD PATTERN
======================================================================
[Muestra el proceso de renta para cada categoría]

======================================================================
DEMOSTRACIÓN 4: INTEGRACIÓN COMPLETA
======================================================================
[Muestra el estado final del inventario]
```

---

## 🔍 Verificación

### Backend está funcionando si ves:
- ✅ Mensaje de bienvenida
- ✅ 6 vehículos creados
- ✅ Demostraciones de los 3 patrones
- ✅ Sin errores de compilación

### Frontend está funcionando si:
- ✅ Página se abre en http://localhost:3000
- ✅ Ves el catálogo de vehículos
- ✅ Puedes filtrar por categoría
- ✅ Puedes hacer clic en "Rentar Ahora"

---

## 🐛 Resolución de Problemas

### Error: "javac no encontrado"
**Solución**: Instala JDK 17 o superior
- Windows: https://adoptium.net/
- macOS: `brew install openjdk@17`
- Linux: `sudo apt install openjdk-17-jdk`

### Error: "npm no encontrado"
**Solución**: Instala Node.js
- https://nodejs.org/ (versión LTS)

### Error en compilación Java
**Solución**: Verifica que estés en el directorio correcto
```bash
cd car-rental-system
ls backend/  # Deberías ver src/
```

### Puerto 3000 ocupado
**Solución**: 
```bash
# Opción 1: Usa otro puerto
PORT=3001 npm start

# Opción 2: Mata el proceso en el puerto 3000
# Linux/Mac: lsof -ti:3000 | xargs kill -9
# Windows: netstat -ano | findstr :3000
```

---

## 📚 Próximos Pasos

1. **Explora el código**:
   - `backend/src/main/java/com/carrental/patterns/` - Patrones implementados
   - `frontend/src/components/` - Componentes React

2. **Modifica el sistema**:
   - Agrega una nueva categoría de vehículo
   - Crea un nuevo estado para el vehículo
   - Personaliza el proceso de renta

3. **Extiende las funcionalidades**:
   - Agrega base de datos
   - Implementa autenticación
   - Crea REST API con Spring Boot

---

## 💡 Recursos Adicionales

- **Documentación completa**: Ver `README.md`
- **Diagramas UML**: Ver `UML-Diagram.puml`
- **Código fuente**: Carpetas `backend/` y `frontend/`

---

¡Disfruta explorando los patrones de diseño! 🎓
