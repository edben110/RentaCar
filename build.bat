@echo off
echo ==========================================
echo   Car Rental System - Build Script
echo ==========================================
echo.

echo Creating directories...
if not exist "bin" mkdir bin

echo Compiling Java code...
dir /s /B backend\src\main\java\*.java > sources.txt
javac -d bin @sources.txt
del sources.txt

if %ERRORLEVEL% EQU 0 (
    echo Build successful!
    echo.
    echo To run the application, use:
    echo   run.bat
) else (
    echo Build failed!
    exit /b 1
)

pause
