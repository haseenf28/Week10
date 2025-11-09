/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

class PolymorphismExample {

    // Integers
    static void minMaxAdd(int a, int b) {
        System.out.println("Min: " + Math.min(a, b));
        System.out.println("Max: " + Math.max(a, b));
        System.out.println("Sum: " + (a + b));
    }

    // Doubles
    static void minMaxAdd(double a, double b) {
        System.out.println("Min: " + Math.min(a, b));
        System.out.println("Max: " + Math.max(a, b));
        System.out.println("Sum: " + (a + b));
    }

    // Characters
    static void minMaxAdd(char a, char b) {
        System.out.println("Min: " + (char)Math.min(a, b));
        System.out.println("Max: " + (char)Math.max(a, b));
        System.out.println("Sum: " + (a + b));
    }

    public static void Q103(String[] args) {
        minMaxAdd(10, 20);
        minMaxAdd(5.5, 7.3);
        minMaxAdd('A', 'Z');
    }
}
