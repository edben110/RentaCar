// CarRentalService.js
// Servicio para comunicarse con el backend Java

class CarRentalService {
    constructor() {
        this.baseURL = 'http://localhost:8080/api';
    }

    /**
     * Obtiene todos los vehículos disponibles
     */
    async getAvailableVehicles() {
        try {
            const response = await fetch(`${this.baseURL}/vehicles/available`);
            if (!response.ok) throw new Error('Error fetching vehicles');
            return await response.json();
        } catch (error) {
            console.error('Error:', error);
            // Datos de ejemplo para desarrollo sin backend
            return this.getMockAvailableVehicles();
        }
    }

    /**
     * Obtiene vehículos por categoría
     */
    async getVehiclesByCategory(category) {
        try {
            const response = await fetch(`${this.baseURL}/vehicles/category/${category}`);
            if (!response.ok) throw new Error('Error fetching vehicles');
            return await response.json();
        } catch (error) {
            console.error('Error:', error);
            return this.getMockVehiclesByCategory(category);
        }
    }

    /**
     * Obtiene detalles de un vehículo específico
     */
    async getVehicleById(vehicleId) {
        try {
            const response = await fetch(`${this.baseURL}/vehicles/${vehicleId}`);
            if (!response.ok) throw new Error('Error fetching vehicle');
            return await response.json();
        } catch (error) {
            console.error('Error:', error);
            return this.getMockVehicleById(vehicleId);
        }
    }

    /**
     * Crea una nueva renta
     */
    async rentVehicle(rentalData) {
        try {
            const response = await fetch(`${this.baseURL}/rentals`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(rentalData)
            });
            if (!response.ok) throw new Error('Error creating rental');
            return await response.json();
        } catch (error) {
            console.error('Error:', error);
            return this.getMockRentalResponse(rentalData);
        }
    }

    /**
     * Calcula el costo de la renta
     */
    calculateRentalCost(dailyRate, days, category) {
        let baseCost = dailyRate * days;
        let insuranceCost = 0;
        let extras = 0;
        let discount = 0;

        switch(category) {
            case 'ECONOMY':
                insuranceCost = 5 * days;
                break;
            case 'SUV':
                insuranceCost = 15 * days;
                extras = 8 * days; // GPS
                if (days >= 7) {
                    discount = baseCost * 0.10;
                }
                break;
            case 'LUXURY':
                insuranceCost = 35 * days;
                extras = 25 * days; // Concierge
                if (days >= 5) {
                    discount = baseCost * 0.15;
                }
                break;
        }

        const subtotal = baseCost + insuranceCost + extras;
        const taxes = subtotal * 0.12;
        const total = subtotal + taxes - discount;

        return {
            baseCost,
            insuranceCost,
            extras,
            subtotal,
            taxes,
            discount,
            total
        };
    }

    // ============================================
    // Datos de ejemplo (mock data)
    // ============================================

    getMockAvailableVehicles() {
        return [
            {
                id: 'V001',
                brand: 'Toyota',
                model: 'Corolla',
                year: 2023,
                color: 'Blanco',
                licensePlate: 'ABC-123',
                category: 'ECONOMY',
                dailyRate: 25.0,
                passengerCapacity: 4,
                features: 'Aire acondicionado, Radio AM/FM, 4 puertas',
                state: 'AVAILABLE',
                imageUrl: 'https://via.placeholder.com/300x200?text=Toyota+Corolla'
            },
            {
                id: 'V002',
                brand: 'Honda',
                model: 'Civic',
                year: 2023,
                color: 'Gris',
                licensePlate: 'DEF-456',
                category: 'ECONOMY',
                dailyRate: 25.0,
                passengerCapacity: 4,
                features: 'Aire acondicionado, Radio AM/FM, 4 puertas',
                state: 'AVAILABLE',
                imageUrl: 'https://via.placeholder.com/300x200?text=Honda+Civic'
            },
            {
                id: 'V003',
                brand: 'Jeep',
                model: 'Grand Cherokee',
                year: 2024,
                color: 'Negro',
                licensePlate: 'GHI-789',
                category: 'SUV',
                dailyRate: 55.0,
                passengerCapacity: 7,
                features: 'Sistema 4x4, Cámara trasera, Bluetooth',
                state: 'AVAILABLE',
                imageUrl: 'https://via.placeholder.com/300x200?text=Jeep+Grand+Cherokee'
            },
            {
                id: 'V005',
                brand: 'Mercedes-Benz',
                model: 'S-Class',
                year: 2024,
                color: 'Plata',
                licensePlate: 'MNO-345',
                category: 'LUXURY',
                dailyRate: 120.0,
                passengerCapacity: 5,
                features: 'Asientos de cuero, Sistema Bose, Techo panorámico',
                state: 'AVAILABLE',
                imageUrl: 'https://via.placeholder.com/300x200?text=Mercedes+S-Class'
            },
            {
                id: 'V006',
                brand: 'BMW',
                model: '7 Series',
                year: 2024,
                color: 'Negro',
                licensePlate: 'PQR-678',
                category: 'LUXURY',
                dailyRate: 120.0,
                passengerCapacity: 5,
                features: 'Asientos de cuero, Sistema de masaje, WiFi',
                state: 'AVAILABLE',
                imageUrl: 'https://via.placeholder.com/300x200?text=BMW+7+Series'
            }
        ];
    }

    getMockVehiclesByCategory(category) {
        return this.getMockAvailableVehicles().filter(v => v.category === category);
    }

    getMockVehicleById(vehicleId) {
        return this.getMockAvailableVehicles().find(v => v.id === vehicleId);
    }

    getMockRentalResponse(rentalData) {
        return {
            success: true,
            message: 'Renta procesada exitosamente',
            rentalId: 'R' + Date.now(),
            ...rentalData
        };
    }
}

export default new CarRentalService();
