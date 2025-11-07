import React, { useState, useEffect } from 'react';
import CarRentalService from '../services/CarRentalService';
import './VehicleCatalog.css';

/**
 * Catálogo de vehículos disponibles
 * Demuestra el patrón Factory Method en el frontend
 */
function VehicleCatalog({ onSelectVehicle }) {
    const [vehicles, setVehicles] = useState([]);
    const [filteredVehicles, setFilteredVehicles] = useState([]);
    const [selectedCategory, setSelectedCategory] = useState('ALL');
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        loadVehicles();
    }, []);

    useEffect(() => {
        filterVehicles();
    }, [selectedCategory, vehicles]);

    const loadVehicles = async () => {
        setLoading(true);
        try {
            const data = await CarRentalService.getAvailableVehicles();
            setVehicles(data);
            setFilteredVehicles(data);
        } catch (error) {
            console.error('Error loading vehicles:', error);
        }
        setLoading(false);
    };

    const filterVehicles = () => {
        if (selectedCategory === 'ALL') {
            setFilteredVehicles(vehicles);
        } else {
            const filtered = vehicles.filter(v => v.category === selectedCategory);
            setFilteredVehicles(filtered);
        }
    };

    const getCategoryIcon = (category) => {
        switch(category) {
            case 'ECONOMY': return '🚗';
            case 'SUV': return '🚙';
            case 'LUXURY': return '🏎️';
            default: return '🚗';
        }
    };

    const getCategoryBadgeClass = (category) => {
        switch(category) {
            case 'ECONOMY': return 'badge-economy';
            case 'SUV': return 'badge-suv';
            case 'LUXURY': return 'badge-luxury';
            default: return '';
        }
    };

    if (loading) {
        return (
            <div className="loading-container">
                <div className="spinner"></div>
                <p>Cargando vehículos disponibles...</p>
            </div>
        );
    }

    return (
        <div className="vehicle-catalog">
            <div className="catalog-header">
                <h1>🚗 Catálogo de Vehículos</h1>
                <p className="subtitle">Selecciona el vehículo perfecto para tu viaje</p>
            </div>

            {/* Filtros por categoría */}
            <div className="category-filters">
                <button 
                    className={`filter-btn ${selectedCategory === 'ALL' ? 'active' : ''}`}
                    onClick={() => setSelectedCategory('ALL')}
                >
                    Todos ({vehicles.length})
                </button>
                <button 
                    className={`filter-btn ${selectedCategory === 'ECONOMY' ? 'active' : ''}`}
                    onClick={() => setSelectedCategory('ECONOMY')}
                >
                    🚗 Económicos
                </button>
                <button 
                    className={`filter-btn ${selectedCategory === 'SUV' ? 'active' : ''}`}
                    onClick={() => setSelectedCategory('SUV')}
                >
                    🚙 SUV
                </button>
                <button 
                    className={`filter-btn ${selectedCategory === 'LUXURY' ? 'active' : ''}`}
                    onClick={() => setSelectedCategory('LUXURY')}
                >
                    🏎️ Lujo
                </button>
            </div>

            {/* Grid de vehículos */}
            <div className="vehicles-grid">
                {filteredVehicles.map(vehicle => (
                    <div key={vehicle.id} className="vehicle-card">
                        <div className="vehicle-image">
                            <img 
                                src={vehicle.imageUrl || `https://via.placeholder.com/400x300?text=${vehicle.brand}+${vehicle.model}`} 
                                alt={`${vehicle.brand} ${vehicle.model}`}
                                onError={(e) => {
                                    e.target.onerror = null;
                                    e.target.src = `https://via.placeholder.com/400x300/6366f1/ffffff?text=${vehicle.brand}+${vehicle.model}`;
                                }}
                            />
                            <span className={`category-badge ${getCategoryBadgeClass(vehicle.category)}`}>
                                {getCategoryIcon(vehicle.category)} {vehicle.category}
                            </span>
                        </div>
                        
                        <div className="vehicle-info">
                            <h3>{vehicle.brand} {vehicle.model}</h3>
                            <p className="vehicle-year">{vehicle.year} • {vehicle.color}</p>
                            
                            <div className="vehicle-features">
                                <div className="feature">
                                    <span className="feature-icon">👥</span>
                                    <span>{vehicle.passengerCapacity} pasajeros</span>
                                </div>
                                <div className="feature">
                                    <span className="feature-icon">📋</span>
                                    <span>{vehicle.licensePlate}</span>
                                </div>
                            </div>
                            
                            <p className="features-text">{vehicle.features}</p>
                            
                            <div className="vehicle-footer">
                                <div className="price">
                                    <span className="price-amount">${vehicle.dailyRate}</span>
                                    <span className="price-period">/día</span>
                                </div>
                                <button 
                                    className="rent-btn"
                                    onClick={() => onSelectVehicle(vehicle)}
                                >
                                    Rentar Ahora
                                </button>
                            </div>
                        </div>
                    </div>
                ))}
            </div>

            {filteredVehicles.length === 0 && (
                <div className="no-vehicles">
                    <p>No hay vehículos disponibles en esta categoría</p>
                </div>
            )}
        </div>
    );
}

export default VehicleCatalog;
