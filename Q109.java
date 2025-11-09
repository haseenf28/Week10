/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

class Vehicle {
    void run() {
        System.out.println("Vehicle is running...");
    }
}

class Bike extends Vehicle {
    void run() {
        System.out.println("Bike is running smoothly...");
    }
}

class Car extends Vehicle {
    void run() {
        System.out.println("Car is running fast...");
    }

    public static void Q109(String[] args) {
        Vehicle v;

        v = new Bike();
        v.run();

        v = new Car();
        v.run();
    }
}


