/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

/**
 *
 * @author HP
 */
class Shape {
    void area(int side) {
        System.out.println("Area of square: " + (side * side));
    }

    void area(int length, int breadth) {
        System.out.println("Area of rectangle: " + (length * breadth));
    }

    void area(double radius) {
        System.out.println("Area of circle: " + (3.1416 * radius * radius));
    }

    public static void Q108(String[] args) {
        Shape s = new Shape();
        s.area(5);
        s.area(4, 6);
        s.area(3.5);
    }
}
