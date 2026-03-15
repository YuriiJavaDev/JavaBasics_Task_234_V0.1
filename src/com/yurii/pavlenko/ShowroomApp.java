package com.yurii.pavlenko;

/**
 * Main application for the Virtual Showroom.
 */
public class ShowroomApp {

    public static void main(String[] args) {
        CarRegistrationService registrar = new CarRegistrationService();
        CarReporter reporter = new CarReporter();

        // Registering two independent cars
        Car firstCar = registrar.createEntry("Toyota", 2020);
        Car secondCar = registrar.createEntry("BMW", 2010);

        System.out.println("[SHOWROOM]: Presenting our collection...");

        // Presenting each car
        reporter.displayCarInfo(firstCar);
        reporter.displayCarInfo(secondCar);
    }
}