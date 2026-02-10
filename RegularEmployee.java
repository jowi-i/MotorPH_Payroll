/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorph_payroll;

/**
 *
 * @author user
 */
public class RegularEmployee extends Employee implements Payroll {

    public RegularEmployee(String employeeId, String name, double basicSalary) {
        super(employeeId, name, basicSalary);
    }

    @Override
    public double calculateGrossPay() {
        double dailyRate = getBasicSalary() / 22;
        return dailyRate * getAttendance().getDaysWorked();
    }

    @Override
    public double calculateDeductions() {
        return calculateGrossPay() * 0.10; // 10% deductions
    }

    @Override
    public double calculateNetPay() {
        return calculateGrossPay() - calculateDeductions();
    }
}


