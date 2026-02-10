/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorph_payroll;

/**
 *
 * @author user
 */
public class ContractualEmployee extends Employee implements Payroll {

    public ContractualEmployee(String employeeId, String name, double basicSalary) {
        super(employeeId, name, basicSalary);
    }

    @Override
    public double calculateGrossPay() {
        double dailyRate = getBasicSalary() / 22;
        return dailyRate * getAttendance().getDaysWorked();
    }

    @Override
    public double calculateDeductions() {
        return calculateGrossPay() * 0.05; // 5% deductions
    }

    @Override
    public double calculateNetPay() {
        return calculateGrossPay() - calculateDeductions();
    }
}


