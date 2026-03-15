package com.yurii.pavlenko;

/**
 * Service that manages car inventory.
 */
public class CarRegistrationService {

    /**
     * Creates a car instance with specified data.
     */
    public Car createEntry(String brand, int year) {
        return new Car(brand, year);
    }
}