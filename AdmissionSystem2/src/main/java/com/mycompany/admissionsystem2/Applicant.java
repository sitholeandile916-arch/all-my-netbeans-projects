/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.admissionsystem2;

/**
 *
 * @author sitho
 */
public class Applicant {
     // Fields
    private String name;
    private double average;
    private boolean mathsPassed;
    private int age;
    
    // Default constructor
    public Applicant() {
    }
    
    // Parameterized constructor
    public Applicant(String name, double average, boolean mathsPassed, int age) {
        this.name = name;
        this.average = average;
        this.mathsPassed = mathsPassed;
        this.age = age;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getAverage() {
        return average;
    }
    
    public void setAverage(double average) {
        this.average = average;
    }
    
    public boolean isMathsPassed() {
        return mathsPassed;
    }
    
    public void setMathsPassed(boolean mathsPassed) {
        this.mathsPassed = mathsPassed;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "Applicant Summary\n" +
               "Name: " + name + "\n" +
               "Average: " + average + "\n" +
               "Maths Passed: " + mathsPassed + "\n" +
               "Age: " + age;
    }
    
}
