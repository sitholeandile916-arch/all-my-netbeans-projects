package com.mycompany.admissionsystem;

public class AdmissionLogic {
    
    // Decision constants
    public static final String ACCEPTED = "ACCEPTED";
    public static final String WAITLISTED = "WAITLISTED";
    public static final String REJECTED = "REJECTED";
    public static final String NOT_ELIGIBLE = "NOT ELIGIBLE";
    public static final String SCHOLARSHIP_CANDIDATE = "SCHOLARSHIP CANDIDATE";
    
    /**
     * Determines admission decision based on average, maths result, and age
     * Priority: Age check first, then scholarship, then standard admission rules
     */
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
            // Average < 60 OR Maths failed
            return REJECTED;
        }
    }
    
    /**
     * Overloaded method that takes an Applicant object
     */
    public String determineDecision(Applicant applicant) {
        return determineDecision(
            applicant.getAverage(), 
            applicant.isMathsPassed(), 
            applicant.getAge()
        );
    }
    
    /**
     * Determines if applicant qualifies for scholarship
     */
    public boolean isScholarshipCandidate(double average) {
        return average >= 85;
    }
    
    /**
     * Overloaded method that takes an Applicant object
     */
    public boolean isScholarshipCandidate(Applicant applicant) {
        return isScholarshipCandidate(applicant.getAverage());
    }
}