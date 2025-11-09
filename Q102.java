/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

class Edible {
    static class Fruit {
        static void fruitDetails() {
            System.out.println("Fruits are sweet and edible.");
        }

        void fruitPackaging() {
            System.out.println("Fruit packaging: use cartons or mesh bags.");
        }
    }

    static class Vegetable {
        static void vegetableDetails() {
            System.out.println("Vegetables are nutritious and healthy.");
        }

        void vegetablePackaging() {
            System.out.println("Vegetable packaging: use plastic trays or paper bags.");
        }
    }

    public static void Q102(String[] args) {
        Fruit.fruitDetails();
        Fruit f= new Fruit();
        f.fruitPackaging();
        //new Fruit().fruitPackaging();

        Vegetable.vegetableDetails();
        new Vegetable().vegetablePackaging();
    }
}