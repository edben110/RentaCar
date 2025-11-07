@echo off
echo ==========================================
echo   Car Rental System - Run Script
echo ==========================================
echo.

if not exist "bin" (
    echo Project not compiled. Please run:
    echo   build.bat
    pause
    exit /b 1
)

echo Starting application...
echo.

java -cp bin com.carrental.CarRentalApplication

echo.
echo Application finished
pause
