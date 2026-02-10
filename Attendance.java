/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.motorph_payroll;

/**
 *
 * @author user
 */
public class Attendance {
    private int daysWorked;

    public Attendance(int daysWorked) {
        if (daysWorked < 0) {
            this.daysWorked = 0;
        } else {
            this.daysWorked = daysWorked;
        }
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(int daysWorked) {
        if (daysWorked >= 0) {
            this.daysWorked = daysWorked;
        }
    }
}

