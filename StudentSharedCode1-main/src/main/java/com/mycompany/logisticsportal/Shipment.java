package com.mycompany.logisticsportal;

public class Shipment {

    String driverName;
    String truckNumber;
    double distance;
    int packages;

    public Shipment(String driverName, String truckNumber, double distance, int packages) {
        this.driverName = driverName;
        this.truckNumber = truckNumber;
        this.distance = distance;
        this.packages = packages;
    }

    public double calculateCost() {
        return (this.distance * 2.5) + (this.packages * 10);
    }

    public boolean isLongDistance() {
        return this.distance > 200;
    }

    public void displaySummary() {
        System.out.println("\n--- Shipment Summary ---");
        System.out.println("Driver: " + driverName);
        System.out.println("Truck Number: " + truckNumber);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Packages: " + packages);
    }

    public String getTruckCode() {
        if (truckNumber != null && truckNumber.length() >= 3) {
            return truckNumber.substring(0, 3);
        }
        return "N/A";
    }
}