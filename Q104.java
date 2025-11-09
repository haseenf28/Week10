/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

 class ObjectOriented {
    void abstraction() { System.out.println("Using abstraction concept."); }
    void polymorphism() { System.out.println("Using polymorphism concept."); }
    void inheritance() { System.out.println("Using inheritance concept."); }
}

class JavaLanguage extends ObjectOriented {
    void persistence() { System.out.println("Java supports persistence via JDBC and Hibernate."); }
    void interfaces() { System.out.println("Java uses interfaces for abstraction."); }

    public static void Q104(String[] args) {
        JavaLanguage obj = new JavaLanguage();
        obj.abstraction();
        obj.polymorphism();
        obj.inheritance();
        obj.persistence();
        obj.interfaces();
    }
}
