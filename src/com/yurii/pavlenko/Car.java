package com.yurii.pavlenko;

/**
 * Data model for a Car.
 */
public class Car {
    public String carBrand;
    public int carYear;

    /**
     * Constructor for instant car creation.
     */
    public Car(String brand, int year) {
        this.carBrand = brand;
        this.carYear = year;
    }
}