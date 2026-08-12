package org.example;

public class Vehicle {
    protected String brand;  // antes era private
    protected int year;      // antes era private

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() { return brand; }
    public int getYear() { return year; }

    public void describe() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
}