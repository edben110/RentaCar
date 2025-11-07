package com.carrental.patterns.state;

import com.carrental.models.Vehicle;

/**
 * PATRÓN STATE
 * Interfaz que define el comportamiento de los diferentes estados del vehículo
 */
public interface VehicleState {
    
    /**
     * Intenta rentar el vehículo
     * @param vehicle El vehículo a rentar
     * @return true si se pudo rentar, false si no
     */
    boolean rent(Vehicle vehicle);
    
    /**
     * Intenta devolver el vehículo
     * @param vehicle El vehículo a devolver
     * @return true si se pudo devolver, false si no
     */
    boolean returnVehicle(Vehicle vehicle);
    
    /**
     * Envía el vehículo a mantenimiento
     * @param vehicle El vehículo a enviar a mantenimiento
     * @return true si se pudo enviar, false si no
     */
    boolean sendToMaintenance(Vehicle vehicle);
    
    /**
     * Envía el vehículo a limpieza
     * @param vehicle El vehículo a limpiar
     * @return true si se pudo enviar, false si no
     */
    boolean sendToCleaning(Vehicle vehicle);
    
    /**
     * Completa el proceso actual y pone el vehículo disponible
     * @param vehicle El vehículo
     * @return true si se completó, false si no
     */
    boolean complete(Vehicle vehicle);
    
    /**
     * Obtiene el nombre del estado
     * @return Nombre del estado
     */
    String getStateName();
    
    /**
     * Verifica si el vehículo puede ser rentado en este estado
     * @return true si puede ser rentado, false si no
     */
    boolean canBeRented();
}
