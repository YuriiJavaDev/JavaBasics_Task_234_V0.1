# Virtual Showroom: Independent Objects (JavaBasics_Task_234_V0.1)

## 📖 Description
The power of OOP lies in the ability to create multiple instances from a single blueprint. This project demonstrates object independence. We define a `Car` class and then create two separate objects: a 2020 Toyota and a 2010 BMW. Each object maintains its own memory space, proving that while they share the same structure, their data remains distinct and isolated.

## 📋 Requirements Compliance
- **Multiple Instantiation**: Created two distinct `Car` objects within the main execution flow.
- **State Isolation**: Successfully assigned different brands and years to each instance.
- **Presentation Logic**: Implemented a reporting mechanism to display each car's details.
- **Clean Architecture**: Maintained separation between the Model (Car), Service (Registrar), and View (Reporter).
- **Naming Conventions**: Followed PascalCase for classes and camelCase for variables/methods.

## 🚀 Architectural Stack
- Java 8+ (Object Independence, Heap Memory Allocation)

## 🏗️ Implementation Details
- **Car**: The Model. Stores `carBrand` and `carYear`.
- **CarRegistrationService**: The Logic. Handles the creation of car instances.
- **CarReporter**: The View. Formats and prints the car data.
- **ShowroomApp**: The Orchestrator. Coordinates the exhibition of multiple cars.

## 📋 Expected result
```text
[SHOWROOM]: Presenting our collection...
Brand: Toyota, year: 2020
Brand: BMW, year: 2010
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_234/
                ├── src/
                │   └── com/
                │       └── yurii/
                │           └── pavlenko/
                │               ├── Car.java
                │               ├── CarRegistrationService.java
                │               ├── CarReporter.java
                │               └── ShowroomApp.java
                └── README.md

Code
```java
package com.yurii.pavlenko;

public class ShowroomApp {

    public static void main(String[] args) {
        CarRegistrationService registrar = new CarRegistrationService();
        CarReporter reporter = new CarReporter();

        Car firstCar = registrar.createEntry("Toyota", 2020);
        Car secondCar = registrar.createEntry("BMW", 2010);

        System.out.println("[SHOWROOM]: Presenting our collection...");

        reporter.displayCarInfo(firstCar);
        reporter.displayCarInfo(secondCar);
    }
}
```
```java
package com.yurii.pavlenko;

public class Car {
    public String carBrand;
    public int carYear;

    public Car(String brand, int year) {
        this.carBrand = brand;
        this.carYear = year;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
