
package com.mycompany.admissionsystem2;

import org.junit.Test;
import static org.junit.Assert.*;


public class AdmissionSystem2Test {
    
    public AdmissionSystem2Test() {
    }

    
    AdmissionLogic logic = new AdmissionLogic();
    
    @Test
    public void testAcceptedApplicant() {
        String result = logic.determineDecision(72.0, true, 18);
        assertEquals(AdmissionLogic.ACCEPTED, result);
    }
    
    @Test
    public void testWaitlistedApplicant() {
        String result = logic.determineDecision(65.0, true, 18);
        assertEquals(AdmissionLogic.WAITLISTED, result);
    }
    
    @Test
    public void testRejectedLowAverage() {
        String result = logic.determineDecision(55.0, true, 18);
        assertEquals(AdmissionLogic.REJECTED, result);
    }
    
    @Test
    public void testRejectedFailedMaths() {
        String result = logic.determineDecision(75.0, false, 18);
        assertEquals(AdmissionLogic.REJECTED, result);
    }
    
    @Test
    public void testNotEligibleByAge() {
        String result = logic.determineDecision(80.0, true, 16);
        assertEquals(AdmissionLogic.NOT_ELIGIBLE, result);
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
