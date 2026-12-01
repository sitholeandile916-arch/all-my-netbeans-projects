/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.onethird;
import java.util.Scanner;


/**
 *
 * @author sitho
 */
public class OneThird {

    public static void main(String[] args) {
         
        Scanner input = new Scanner(System.in);

        // Prompt user for 3 integers
        System.out.print("Enter first number (num1): ");
        int num1 = input.nextInt();
        
        System.out.print("Enter second number (num2): ");
        int num2 = input.nextInt();
        
        System.out.print("Enter third number (num3): ");
        int num3 = input.nextInt();

        int greatest, least;

        // Logic to find the greatest
        if (num1 >= num2 && num1 >= num3) {
            greatest = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            greatest = num2;
        } else {
            greatest = num3;
        }

        // Logic to find the least
        if (num1 <= num2 && num1 <= num3) {
            least = num1;
        } else if (num2 <= num1 && num2 <= num3) {
            least = num2;
        } else {
            least = num3;
        }

        // Display results
        System.out.println("\n--- Results ---");
        System.out.println("Greatest value: " + greatest);
        System.out.println("Least value: " + least);
        
        input.close();
    }
}
