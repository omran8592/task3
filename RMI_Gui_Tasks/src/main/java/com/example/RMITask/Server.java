package com.example.RMITask;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(6000);
            System.out.println("Server --> RMI Registry started on port 6000.");

            CalculatorImpl calculator = new CalculatorImpl();

            Naming.rebind("//localhost:6000/CalculatorService", calculator);

            System.out.println("Server --> Calculator Service bound.");

        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
