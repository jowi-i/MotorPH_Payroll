/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorph_payroll;

/**
 *
 * @author user
 */
public class Employee {
    private final String employeeId;
    private final String name;
    private final double basicSalary;
    private Attendance attendance; // NEW

    public Employee(String employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.attendance = new Attendance(0); // default 0 days
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    protected double getBasicSalary() { return basicSalary; }

    public Attendance getAttendance() { return attendance; }
    public void setAttendance(Attendance attendance) { this.attendance = attendance; }
}



