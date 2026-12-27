package com.example.gradecalculator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String rollNo;
    public Integer maths, science, english, social, computer;
    public int total;
    public double percentage;
    public String grade;
    public String result;

    public boolean isValid() {
        if (name == null || name.isBlank() || rollNo == null || rollNo.isBlank()) return false;
        for (Integer m : new Integer[]{maths, science, english, social, computer}) {
            if (m == null || m < 0 || m > 100) return false;
        }
        return true;
    }

    public void calculate() {
        total = maths + science + english + social + computer;
        percentage = total / 5.0;
        boolean pass = maths >= 35 && science >= 35 && english >= 35
                && social >= 35 && computer >= 35;
        result = pass ? "Pass" : "Fail";

        if (!pass) grade = "F";
        else if (percentage >= 90) grade = "A+";
        else if (percentage >= 80) grade = "A";
        else if (percentage >= 70) grade = "B";
        else if (percentage >= 60) grade = "C";
        else if (percentage >= 50) grade = "D";
        else grade = "E";
    }
}