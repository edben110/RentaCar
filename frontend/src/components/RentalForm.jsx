import React, { useState } from 'react';
import CarRentalService from '../services/CarRentalService';
import './RentalForm.css';

/**
 * Formulario de renta que usa el Template Method Pattern
 * Cada categoría tiene su propio proceso de validación y cálculo
 */
function RentalForm({ vehicle, onBack, onRentalComplete }) {
    const [formData, setFormData] = useState({
        customerName: '',
        customerId: '',
        email: '',
        phone: '',
        startDate: '',
        endDate: '',
        licenseNumber: '',
        age: ''
    });

    const [costs, setCosts] = useState(null);
    const [step, setStep] = useState(1); // 1: Info, 2: Review, 3: Payment
    const [processing, setProcessing] = useState(false);
    const [errors, setErrors] = useState({});

    const handleInputChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: value
        }));

        // Calcular costos si las fechas están completas
        if (name === 'startDate' || name === 'endDate') {
            const start = name === 'startDate' ? value : formData.startDate;
            const end = name === 'endDate' ? value : formData.endDate;
            
            if (start && end) {
                calculateCosts(start, end);
            }
        }
    };

    const calculateCosts = (startDate, endDate) => {
        const start = new Date(startDate);
        const end = new Date(endDate);
        const days = Math.ceil((end - start) / (1000 * 60 * 60 * 24));

        if (days > 0) {
            const costBreakdown = CarRentalService.calculateRentalCost(
                vehicle.dailyRate,
                days,
                vehicle.category
            );
            costBreakdown.days = days;
            setCosts(costBreakdown);
        }
    };

    const validateStep1 = () => {
        const newErrors = {};

        if (!formData.customerName.trim()) {
            newErrors.customerName = 'Nombre requerido';
        }

        if (!formData.customerId.trim()) {
            newErrors.customerId = 'Identificación requerida';
        }

        if (!formData.email.trim() || !formData.email.includes('@')) {
            newErrors.email = 'Email válido requerido';
        }

        if (!formData.phone.trim()) {
            newErrors.phone = 'Teléfono requerido';
        }

        if (!formData.startDate) {
            newErrors.startDate = 'Fecha de inicio requerida';
        }

        if (!formData.endDate) {
            newErrors.endDate = 'Fecha de fin requerida';
        }

        if (!formData.licenseNumber.trim()) {
            newErrors.licenseNumber = 'Licencia de conducir requerida';
        }

        if (!formData.age || formData.age < 21) {
            newErrors.age = `Edad mínima ${getMinimumAge(vehicle.category)} años`;
        }

        // Validaciones específicas por categoría
        if (vehicle.category === 'SUV' && formData.age < 23) {
            newErrors.age = 'Edad mínima 23 años para SUV';
        }

        if (vehicle.category === 'LUXURY' && formData.age < 25) {
            newErrors.age = 'Edad mínima 25 años para vehículos de lujo';
        }

        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

    const getMinimumAge = (category) => {
        switch(category) {
            case 'ECONOMY': return 21;
            case 'SUV': return 23;
            case 'LUXURY': return 25;
            default: return 21;
        }
    };

    const handleNext = () => {
        if (step === 1 && validateStep1()) {
            setStep(2);
        }
    };

    const handleBack = () => {
        if (step > 1) {
            setStep(step - 1);
        } else {
            onBack();
        }
    };

    const handleSubmit = async () => {
        setProcessing(true);

        const rentalData = {
            vehicleId: vehicle.id,
            ...formData,
            totalCost: costs.total
        };

        try {
            const result = await CarRentalService.rentVehicle(rentalData);
            
            setTimeout(() => {
                setProcessing(false);
                onRentalComplete(result);
            }, 2000);
        } catch (error) {
            setProcessing(false);
            alert('Error procesando la renta. Intente nuevamente.');
        }
    };

    const renderStep1 = () => (
        <div className="form-step">
            <h3>📝 Información del Cliente</h3>
            
            <div className="form-group">
                <label>Nombre Completo *</label>
                <input
                    type="text"
                    name="customerName"
                    value={formData.customerName}
                    onChange={handleInputChange}
                    className={errors.customerName ? 'error' : ''}
                />
                {errors.customerName && <span className="error-message">{errors.customerName}</span>}
            </div>

            <div className="form-row">
                <div className="form-group">
                    <label>Identificación *</label>
                    <input
                        type="text"
                        name="customerId"
                        value={formData.customerId}
                        onChange={handleInputChange}
                        className={errors.customerId ? 'error' : ''}
                    />
                    {errors.customerId && <span className="error-message">{errors.customerId}</span>}
                </div>

                <div className="form-group">
                    <label>Edad *</label>
                    <input
                        type="number"
                        name="age"
                        value={formData.age}
                        onChange={handleInputChange}
                        min={getMinimumAge(vehicle.category)}
                        className={errors.age ? 'error' : ''}
                    />
                    {errors.age && <span className="error-message">{errors.age}</span>}
                </div>
            </div>

            <div className="form-row">
                <div className="form-group">
                    <label>Email *</label>
                    <input
                        type="email"
                        name="email"
                        value={formData.email}
                        onChange={handleInputChange}
                        className={errors.email ? 'error' : ''}
                    />
                    {errors.email && <span className="error-message">{errors.email}</span>}
                </div>

                <div className="form-group">
                    <label>Teléfono *</label>
                    <input
                        type="tel"
                        name="phone"
                        value={formData.phone}
                        onChange={handleInputChange}
                        className={errors.phone ? 'error' : ''}
                    />
                    {errors.phone && <span className="error-message">{errors.phone}</span>}
                </div>
            </div>

            <div className="form-group">
                <label>Licencia de Conducir *</label>
                <input
                    type="text"
                    name="licenseNumber"
                    value={formData.licenseNumber}
                    onChange={handleInputChange}
                    className={errors.licenseNumber ? 'error' : ''}
                />
                {errors.licenseNumber && <span className="error-message">{errors.licenseNumber}</span>}
            </div>

            <h3>📅 Fechas de Renta</h3>

            <div className="form-row">
                <div className="form-group">
                    <label>Fecha de Inicio *</label>
                    <input
                        type="date"
                        name="startDate"
                        value={formData.startDate}
                        onChange={handleInputChange}
                        min={new Date().toISOString().split('T')[0]}
                        className={errors.startDate ? 'error' : ''}
                    />
                    {errors.startDate && <span className="error-message">{errors.startDate}</span>}
                </div>

                <div className="form-group">
                    <label>Fecha de Fin *</label>
                    <input
                        type="date"
                        name="endDate"
                        value={formData.endDate}
                        onChange={handleInputChange}
                        min={formData.startDate}
                        className={errors.endDate ? 'error' : ''}
                    />
                    {errors.endDate && <span className="error-message">{errors.endDate}</span>}
                </div>
            </div>

            {costs && (
                <div className="cost-preview">
                    <h4>💰 Estimación de Costo</h4>
                    <div className="cost-line">
                        <span>Subtotal ({costs.days} días × ${vehicle.dailyRate}):</span>
                        <span>${costs.baseCost.toFixed(2)}</span>
                    </div>
                    <div className="cost-line">
                        <span>Seguro:</span>
                        <span>${costs.insuranceCost.toFixed(2)}</span>
                    </div>
                    {costs.extras > 0 && (
                        <div className="cost-line">
                            <span>Extras:</span>
                            <span>${costs.extras.toFixed(2)}</span>
                        </div>
                    )}
                    {costs.discount > 0 && (
                        <div className="cost-line discount">
                            <span>Descuento:</span>
                            <span>-${costs.discount.toFixed(2)}</span>
                        </div>
                    )}
                    <div className="cost-line">
                        <span>Impuestos:</span>
                        <span>${costs.taxes.toFixed(2)}</span>
                    </div>
                    <div className="cost-line total">
                        <span><strong>TOTAL:</strong></span>
                        <span><strong>${costs.total.toFixed(2)}</strong></span>
                    </div>
                </div>
            )}
        </div>
    );

    const renderStep2 = () => (
        <div className="form-step">
            <h3>✅ Confirmar Información</h3>
            
            <div className="review-section">
                <h4>Vehículo Seleccionado</h4>
                <div className="review-card">
                    <p><strong>{vehicle.brand} {vehicle.model}</strong> ({vehicle.year})</p>
                    <p>Categoría: {vehicle.category}</p>
                    <p>Placa: {vehicle.licensePlate}</p>
                </div>
            </div>

            <div className="review-section">
                <h4>Cliente</h4>
                <div className="review-card">
                    <p>{formData.customerName}</p>
                    <p>ID: {formData.customerId}</p>
                    <p>Email: {formData.email}</p>
                    <p>Teléfono: {formData.phone}</p>
                    <p>Licencia: {formData.licenseNumber}</p>
                </div>
            </div>

            <div className="review-section">
                <h4>Período de Renta</h4>
                <div className="review-card">
                    <p>Desde: {formData.startDate}</p>
                    <p>Hasta: {formData.endDate}</p>
                    <p>Duración: {costs.days} días</p>
                </div>
            </div>

            <div className="review-section">
                <h4>Resumen de Costos</h4>
                <div className="review-card cost-summary">
                    <div className="cost-line">
                        <span>Tarifa base:</span>
                        <span>${costs.baseCost.toFixed(2)}</span>
                    </div>
                    <div className="cost-line">
                        <span>Seguro:</span>
                        <span>${costs.insuranceCost.toFixed(2)}</span>
                    </div>
                    {costs.extras > 0 && (
                        <div className="cost-line">
                            <span>Servicios adicionales:</span>
                            <span>${costs.extras.toFixed(2)}</span>
                        </div>
                    )}
                    {costs.discount > 0 && (
                        <div className="cost-line discount">
                            <span>Descuento:</span>
                            <span>-${costs.discount.toFixed(2)}</span>
                        </div>
                    )}
                    <div className="cost-line">
                        <span>Impuestos:</span>
                        <span>${costs.taxes.toFixed(2)}</span>
                    </div>
                    <hr />
                    <div className="cost-line total">
                        <span><strong>TOTAL A PAGAR:</strong></span>
                        <span><strong>${costs.total.toFixed(2)}</strong></span>
                    </div>
                </div>
            </div>
        </div>
    );

    return (
        <div className="rental-form">
            <div className="form-header">
                <button className="back-btn" onClick={handleBack}>
                    ← Volver
                </button>
                <h2>Proceso de Renta - {vehicle.brand} {vehicle.model}</h2>
            </div>

            <div className="progress-bar">
                <div className={`progress-step ${step >= 1 ? 'active' : ''}`}>
                    <div className="step-number">1</div>
                    <div className="step-label">Información</div>
                </div>
                <div className={`progress-line ${step >= 2 ? 'active' : ''}`}></div>
                <div className={`progress-step ${step >= 2 ? 'active' : ''}`}>
                    <div className="step-number">2</div>
                    <div className="step-label">Confirmar</div>
                </div>
                <div className={`progress-line ${step >= 3 ? 'active' : ''}`}></div>
                <div className={`progress-step ${step >= 3 ? 'active' : ''}`}>
                    <div className="step-number">3</div>
                    <div className="step-label">Completado</div>
                </div>
            </div>

            <div className="form-content">
                {step === 1 && renderStep1()}
                {step === 2 && renderStep2()}
            </div>

            <div className="form-actions">
                {step === 1 && (
                    <button 
                        className="btn-primary" 
                        onClick={handleNext}
                        disabled={!costs}
                    >
                        Continuar →
                    </button>
                )}
                
                {step === 2 && (
                    <button 
                        className="btn-primary btn-submit" 
                        onClick={handleSubmit}
                        disabled={processing}
                    >
                        {processing ? 'Procesando...' : 'Confirmar Renta'}
                    </button>
                )}
            </div>
        </div>
    );
}

export default RentalForm;
