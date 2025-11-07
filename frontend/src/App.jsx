import React, { useState } from 'react';
import VehicleCatalog from './components/VehicleCatalog';
import RentalForm from './components/RentalForm';
import './App.css';

/**
 * Aplicación principal que integra todos los componentes
 * y demuestra los patrones de diseño
 */
function App() {
    const [selectedVehicle, setSelectedVehicle] = useState(null);
    const [rentalComplete, setRentalComplete] = useState(null);

    const handleSelectVehicle = (vehicle) => {
        setSelectedVehicle(vehicle);
        setRentalComplete(null);
    };

    const handleBack = () => {
        setSelectedVehicle(null);
    };

    const handleRentalComplete = (result) => {
        setRentalComplete(result);
        setTimeout(() => {
            setSelectedVehicle(null);
            setRentalComplete(null);
        }, 5000);
    };

    return (
        <div className="app">
            {/* Header */}
            <header className="app-header">
                <div className="container">
                    <div className="header-content">
                        <div className="logo">
                            <span className="logo-icon">🚗</span>
                            <span className="logo-text">CarRental Pro</span>
                        </div>
                        <nav className="nav-menu">
                            <a href="#catalog">Vehículos</a>
                            <a href="#about">Nosotros</a>
                            <a href="#contact">Contacto</a>
                            <button className="btn-account">Mi Cuenta</button>
                        </nav>
                    </div>
                </div>
            </header>

            {/* Hero Banner */}
            {!selectedVehicle && !rentalComplete && (
                <section className="hero">
                    <div className="container">
                        <div className="hero-content">
                            <h1 className="hero-title">
                                Renta el Vehículo Perfecto para tu Viaje
                            </h1>
                            <p className="hero-subtitle">
                                Sistema avanzado con patrones de diseño: Factory Method, 
                                State Pattern y Template Method
                            </p>
                            <div className="hero-features">
                                <div className="hero-feature">
                                    <span className="feature-icon">✓</span>
                                    <span>Amplia selección de vehículos</span>
                                </div>
                                <div className="hero-feature">
                                    <span className="feature-icon">✓</span>
                                    <span>Precios competitivos</span>
                                </div>
                                <div className="hero-feature">
                                    <span className="feature-icon">✓</span>
                                    <span>Seguro incluido</span>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            )}

            {/* Main Content */}
            <main className="main-content">
                <div className="container">
                    {rentalComplete ? (
                        <div className="success-message">
                            <div className="success-icon">✓</div>
                            <h2>¡Renta Completada Exitosamente!</h2>
                            <p>ID de Renta: {rentalComplete.rentalId}</p>
                            <p>Recibirás un email de confirmación en: {rentalComplete.email}</p>
                            <p className="redirect-message">Redirigiendo al catálogo...</p>
                        </div>
                    ) : selectedVehicle ? (
                        <RentalForm 
                            vehicle={selectedVehicle}
                            onBack={handleBack}
                            onRentalComplete={handleRentalComplete}
                        />
                    ) : (
                        <VehicleCatalog onSelectVehicle={handleSelectVehicle} />
                    )}
                </div>
            </main>

            {/* Footer */}
            <footer className="app-footer">
                <div className="container">
                    <div className="footer-content">
                        <div className="footer-section">
                            <h4>CarRental Pro</h4>
                            <p>Sistema de renta de vehículos implementado con patrones de diseño.</p>
                        </div>
                        <div className="footer-section">
                            <h4>Patrones Implementados</h4>
                            <ul>
                                <li>Factory Method - Creación de vehículos</li>
                                <li>State Pattern - Estados del vehículo</li>
                                <li>Template Method - Proceso de renta</li>
                            </ul>
                        </div>
                        <div className="footer-section">
                            <h4>Contacto</h4>
                            <p>Email: info@carrentalpro.com</p>
                            <p>Tel: +1 (555) 123-4567</p>
                        </div>
                    </div>
                    <div className="footer-bottom">
                        <p>&copy; 2024 CarRental Pro. Proyecto Educativo - Patrones de Diseño</p>
                    </div>
                </div>
            </footer>
        </div>
    );
}

export default App;
