package com.mycompany.admissionsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdmissionLogicTest {
    
    AdmissionLogic logic = new AdmissionLogic();
    
    @Test
    public void testAcceptedApplicant() {
        String result = logic.determineDecision(72.0, true, 18);
        assertEquals("ACCEPTED", result);
    }
    
    @Test
    public void testWaitlistedApplicant() {
        String result = logic.determineDecision(65.0, true, 18);
        assertEquals("WAITLISTED", result);
    }
    
    @Test
    public void testRejectedLowAverage() {
        String result = logic.determineDecision(55.0, true, 18);
        assertEquals("REJECTED", result);
    }
    
    @Test
    public void testRejectedFailedMaths() {
        String result = logic.determineDecision(75.0, false, 18);
        assertEquals("REJECTED", result);
    }
    
    @Test
    public void testNotEligibleByAge() {
        String result = logic.determineDecision(80.0, true, 16);
        assertEquals("NOT ELIGIBLE", result);
    }
    
    @Test
    public void testScholarshipCandidate() {
        boolean result = logic.isScholarshipCandidate(90.0);
        assertTrue(result);
    }
    
    @Test
    public void testNotScholarshipCandidate() {
        boolean result = logic.isScholarshipCandidate(70.0);
        assertFalse(result);
    }
}