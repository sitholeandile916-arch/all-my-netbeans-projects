/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.admissionsystem2;

/**
 *
 * @author sitho
 */
public class AdmissionLogic {
     // Decision constants
    public static final String ACCEPTED = "ACCEPTED";
    public static final String WAITLISTED = "WAITLISTED";
    public static final String REJECTED = "REJECTED";
    public static final String NOT_ELIGIBLE = "NOT ELIGIBLE";
    public static final String SCHOLARSHIP_CANDIDATE = "SCHOLARSHIP CANDIDATE";
    
    
    public String determineDecision(double average, boolean mathsPassed, int age) {
        // Extension: Check age eligibility first
        if (age < 17) {
            return NOT_ELIGIBLE;
        }
        
        // Extension: Check for scholarship candidate (average >= 85)
        if (average >= 85 && mathsPassed) {
            return SCHOLARSHIP_CANDIDATE;
        }
        
        // Standard admission rules
        if (average >= 70 && mathsPassed) {
            return ACCEPTED;
        } else if (average >= 60 && mathsPassed) {
            return WAITLISTED;
        } else {
            
            return REJECTED;
        }
    }
 
    public String determineDecision(Applicant applicant) {
        return determineDecision(
            applicant.getAverage(), 
            applicant.isMathsPassed(), 
            applicant.getAge()
        );
    }
  
    public boolean isScholarshipCandidate(double average) {
        return average >= 85;
    }
    
    public boolean isScholarshipCandidate(Applicant applicant) {
        return isScholarshipCandidate(applicant.getAverage());
    }
    
}
