package com.yurii.pavlenko;

/**
 * Service responsible for car presentations.
 */
public class CarReporter {
    public void displayCarInfo(Car car) {
        System.out.println("Brand: " + car.carBrand + ", year: " + car.carYear);
    }
}