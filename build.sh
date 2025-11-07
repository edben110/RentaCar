#!/bin/bash

echo "=========================================="
echo "  🚗 Car Rental System - Build Script   "
echo "=========================================="
echo ""

# Crear directorio de salida
echo "📁 Creando directorios..."
mkdir -p bin

# Compilar todos los archivos Java
echo "🔨 Compilando código Java..."
javac -d bin -sourcepath backend/src/main/java \
    backend/src/main/java/com/carrental/**/*.java \
    backend/src/main/java/com/carrental/*.java

if [ $? -eq 0 ]; then
    echo "✅ Compilación exitosa!"
    echo ""
    echo "Para ejecutar la aplicación, usa:"
    echo "  ./run.sh"
else
    echo "❌ Error en la compilación"
    exit 1
fi
