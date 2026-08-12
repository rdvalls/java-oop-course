package org.example;

public class Car {
    private String brand;
    private String model;
    private int year;

    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Getters
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    // Setter con validación
    public void setYear(int year) {
        if (year > 1900 && year <= 2025) {
            this.year = year;
        } else {
            System.out.println("Invalid year: " + year);
        }
    }

    public void describe() {
        System.out.println("Car: " + brand + " " + model + " (" + year + ")");
    }
}