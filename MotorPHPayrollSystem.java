/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorph_payroll;

/**
 *
 * @author user
 */
public class MotorPHPayrollSystem {

    public static void main(String[] args) {

        Payroll emp1 = new RegularEmployee(
                "EMP001", "Juan Dela Cruz", 20000
        );

        Payroll emp2 = new ContractualEmployee(
                "EMP002", "Maria Santos", 18000
        );

        System.out.println("Regular Employee Net Pay: " 
                + emp1.calculateNetPay());

        System.out.println("Contractual Employee Net Pay: " 
                + emp2.calculateNetPay());
    }
}

