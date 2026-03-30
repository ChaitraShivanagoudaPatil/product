package com.chaitrapatil.product_service.junitTest;

public class Calculator {
    public int add(int a,int b){
        return a+b;
    }
    public int subStract(int a,int b){
        return a-b;
    }
    public int multiple(int a,int b){
        return a*b;
    }
    public double divide(double a,double b){
        if(b==0){
            throw  new IllegalArgumentException("Cannot divide by zero.");
        }
        return  a /b;
    }

}
