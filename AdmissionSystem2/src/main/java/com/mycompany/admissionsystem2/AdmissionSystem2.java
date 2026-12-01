
package com.mycompany.admissionsystem2;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author sitho
 */
public class AdmissionSystem2 {

     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AdmissionLogic logic = new AdmissionLogic();
        
        System.out.println("=== University Admission System ===\n");
        
        try {
            // Get applicant name
            System.out.print("Enter applicant name: ");
            String name = scanner.nextLine().trim();
            
            // Get average mark with validation
            double average = 0;
            boolean validInput = false;
            while (!validInput) {
                System.out.print("Enter average mark: ");
                try {
                    average = scanner.nextDouble();
                    if (average < 0 || average > 100) {
                        System.out.println("Error: Average must be between 0 and 100. Please try again.");
                    } else {
                        validInput = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next(); // Clear invalid input
                }
            }
            
            // Get maths result
            scanner.nextLine(); 
            boolean mathsPassed = false;
            validInput = false;
            while (!validInput) {
                System.out.print("Did the student pass Mathematics? (true/false): ");
                String input = scanner.nextLine().trim().toLowerCase();
                if (input.equals("true")) {
                    mathsPassed = true;
                    validInput = true;
                } else if (input.equals("false")) {
                    mathsPassed = false;
                    validInput = true;
                } else {
                    System.out.println("Error: Please enter 'true' or 'false'.");
                }
            }
            
            // Get age with validation
            int age = 0;
            validInput = false;
            while (!validInput) {
                System.out.print("Enter applicant age: ");
                try {
                    age = scanner.nextInt();
                    if (age < 0 || age > 120) {
                        System.out.println("Error: Please enter a valid age (0-120).");
                    } else {
                        validInput = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number.");
                    scanner.next(); // Clear invalid input
                }
            }
            
            // Create applicant object
            Applicant applicant = new Applicant(name, average, mathsPassed, age);
            
            // Get decision
            String decision = logic.determineDecision(applicant);
            boolean scholarshipEligible = logic.isScholarshipCandidate(applicant);
            
            // Display results
            System.out.println("\n" + applicant.toString());
            System.out.println("Decision: " + decision);
            
            // Additional info for scholarship
            if (scholarshipEligible && !decision.equals(AdmissionLogic.NOT_ELIGIBLE)) {
                System.out.println("Note: Applicant meets scholarship criteria (Average >= 85)");
            }
            
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("\n=== End of Program ===");
        }
    }
}
