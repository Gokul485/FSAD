package com.example.myproject;

public class Main {
    public static void main(String[] args) {
        ElectricCar obj = new ElectricCar();

        obj.vehicleType();   // from Vehicle
        obj.carType();       // from Car
        obj.electricType();  // from ElectricCar
    }
}