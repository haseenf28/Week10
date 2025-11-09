/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

 class Person {
    String name, phone;

    Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    class Address {
        String houseNo, street, city, state;

        Address(String houseNo, String street, String city, String state) {
            this.houseNo = houseNo;
            this.street = street;
            this.city = city;
            this.state = state;
        }

        void displayAddr() {
            System.out.println("Address: " + houseNo + ", " + street + ", " + city + ", " + state);
        }
    }

    class DateOfBirth {
        int day, month, year;

        DateOfBirth(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        void displayDOB() {
            System.out.println("DOB: " + day + "/" + month + "/" + year);
        }
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }

    public static void main(String[] args) {
        Person p = new Person("Amit", "9876543210");
        Person.Address addr = p.new Address("12A", "Park Street", "Kolkata", "WB");
        Person.DateOfBirth dob = p.new DateOfBirth(15, 8, 1998);
        p.display();
        addr.displayAddr();
        dob.displayDOB();
    }
}

