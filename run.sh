#!/bin/bash

echo "=========================================="
echo "  🚗 Car Rental System - Run Script     "
echo "=========================================="
echo ""

# Verificar que esté compilado
if [ ! -d "bin" ]; then
    echo "❌ El proyecto no está compilado. Ejecuta primero:"
    echo "  ./build.sh"
    exit 1
fi

echo "🚀 Iniciando aplicación..."
echo ""

java -cp bin com.carrental.CarRentalApplication

echo ""
echo "✅ Aplicación finalizada"
