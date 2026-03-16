package com.example.CalculatorBasic;

public class Calculator {

    public int integerDivision(int dividend, int divisor){
        return dividend / divisor;
    }

    public int integerSubtraction(int a, int b){
        return (a - b);
    }

    public double findSquareRoot (int a){
        if(a < 0){
            throw new IllegalArgumentException("Cannot find square root of negative numbers");
        }
        return Math.sqrt(a);
    }
}
