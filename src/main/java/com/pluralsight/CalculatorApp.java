package com.pluralsight;
import java.util.Scanner;
public class CalculatorApp {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the first number: ");
       float firstNumber=input.nextFloat();
        System.out.print("Enter the second number: ");
       float secondNumber=input.nextFloat();
        System.out.println("Possible calculations");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ulitply");
        System.out.println("(D)ivide");
        System.out.print("Please select an option: ");
        char option=input.next().charAt(0);
        float product=(int)(firstNumber)*(int)(secondNumber);
        System.out.println((int)(firstNumber)+" * "+(int)(secondNumber)+" = "+(int)(product));
        }
    }
