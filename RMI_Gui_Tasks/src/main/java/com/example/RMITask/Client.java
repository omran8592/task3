package com.example.RMITask;


// Client.java

import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Calculator calculator = (Calculator) Naming.lookup("//localhost:6000/CalculatorService");

            Scanner scanner = new Scanner(System.in);

            System.out.print("Client --> Enter the first number: ");
            int num1 = scanner.nextInt();

            System.out.print("Client --> Enter the second number: ");
            int num2 = scanner.nextInt();

            int sum = calculator.add(num1, num2);
            int difference = calculator.subtract(num1, num2);

            System.out.println("Client --> " + num1 + " + " + num2 + " = " + sum);
            System.out.println("Client --> " + num1 + " - " + num2 + " = " + difference);

            scanner.close();

        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}