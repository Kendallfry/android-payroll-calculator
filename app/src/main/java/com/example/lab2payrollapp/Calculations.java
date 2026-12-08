package com.example.lab2payrollapp;

public class Calculations {

    private double num1;

    private double num2;

    private double result;


    public Calculations(double n1, double n2)
    {
        this.num1=n1;
        this.num2=n2;
    }


    public void Multiplication()
    {
        if (num1>40)
        {
            double overtime = num1 - 40;
            double overtimeRate = num2 * 1.5;
            double regularPay = 40 * num2;
            this.result=(overtime * overtimeRate) + regularPay;
        }

        else
        {
            this.result=this.num1*this.num2;
        }
    }

    public double getResult()
    {
        return this.result;
    }
}
