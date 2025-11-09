/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeeek10;

/**
 *
 * @author HP
 */
class University {
    String name;
    int ranking;

    University(String name, int ranking) {
        this.name = name;
        this.ranking = ranking;
    }
}

class Faculty extends University {
    String facultyName;

    Faculty(String uniName, int ranking, String facultyName) {
        super(uniName, ranking);
        this.facultyName = facultyName;
    }

    void Details() {
        System.out.println("Faculty: " + facultyName);
    }
}

class Department extends Faculty {
    String deptName, chairman;

    Department(String uniName, int ranking, String facultyName, String deptName, String chairman) {
        super(uniName, ranking, facultyName);
        this.deptName = deptName;
        this.chairman = chairman;
    }

    void Details() {
        System.out.println("Department: " + deptName);
        System.out.println("Chairman: " + chairman);
    }

    void Display() {
        super.Details();
        Details();
    }

    public static void Q106(String[] args) {
        Department d = new Department("ABC University", 5, "Science", "Computer Science", "Dr. Sharma");
        d.Display();
        System.out.println("University Ranking: " + d.ranking);
    }
}