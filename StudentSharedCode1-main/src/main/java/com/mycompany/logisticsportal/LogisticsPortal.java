package com.mycompany.logisticsportal;

import java.util.Scanner;

public class LogisticsPortal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int count = 1;

        while (count <= 3) {

            System.out.println("\nShipment #" + count);
            System.out.print("Enter driver name: ");
            String name = input.nextLine();

            System.out.print("Enter truck number: ");
            String truck = input.nextLine();

            System.out.print("Enter delivery distance: ");
            double distance = input.nextDouble();

            System.out.print("Enter number of packages: ");
            int packages = input.nextInt();
            input.nextLine(); 

            Shipment s = new Shipment(name, truck, distance, packages);

            double cost = s.calculateCost();
            boolean longTrip = s.isLongDistance();
            String truckCode = s.getTruckCode();

            s.displaySummary();
            System.out.println("Delivery Cost: R" + cost);

            if (longTrip) {
                System.out.println("Trip Type: Long Distance");
            } else {
                System.out.println("Trip Type: Local");
            }

            System.out.println("Truck Code: " + truckCode);

            count++;
        }

        input.close();
    }
}