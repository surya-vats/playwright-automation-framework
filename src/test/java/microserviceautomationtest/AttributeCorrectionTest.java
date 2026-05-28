package microserviceautomationtest;

import org.testng.annotations.Test;

import microserviceautomation.AttributeCorrectionPage;
import microserviceautomation.BaseTest;

public class AttributeCorrectionTest extends BaseTest {

    @Test(description = "Verify Attribute Correction Flow Working Properly")
    public void testComplaintFlow() {

        AttributeCorrectionPage attribute = new AttributeCorrectionPage(page);

        attribute.AttributeCorrectionFlow();

        System.out.println("========== ATTRIBUTE CORRECTION COMPLAINT FLOW WORKING FINE ==========");
    }
}