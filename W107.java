/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

/**
 *
 * @author HP
 */
class Employee {
    String empName;
    int empId;

    Employee(String empName, int empId) {
        this.empName = empName;
        this.empId = empId;
    }

    class Salary {
        double basic, hra, pf;

        Salary(double basic, double hra, double pf) {
            this.basic = basic;
            this.hra = hra;
            this.pf = pf;
        }

        void displaySalary() {
            System.out.println("Salary Details - Basic: " + basic + ", HRA: " + hra + ", PF: " + pf);
        }
    }

    class JoiningDate {
        int day, month, year;

        JoiningDate(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        void displayJoiningDate() {
            System.out.println("Joining Date: " + day + "/" + month + "/" + year);
        }
    }

    void displayEmployee() {
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee ID: " + empId);
    }

    public static void Q107(String[] args) {
        Employee e = new Employee("Ravi", 101);
        Employee.Salary s = e.new Salary(30000, 5000, 2000);
        Employee.JoiningDate jd = e.new JoiningDate(10, 2, 2020);
        e.displayEmployee();
        s.displaySalary();
        jd.displayJoiningDate();
    }
}
