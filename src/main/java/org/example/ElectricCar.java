package org.example;

public class ElectricCar extends Vehicle {
    private int batteryRange;

    ElectricCar(String brand, int year, int batteryRange) {
        super(brand, year);
        this.batteryRange = batteryRange;
    }

    public int getBatteryRange() { return batteryRange; }

    @Override
    public void describe() {
        System.out.println("Electric Car: " + brand + " (" + year + ") | Range: " + batteryRange + "km");
    }
}