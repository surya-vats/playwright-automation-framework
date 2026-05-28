package microserviceautomationtest;

import org.testng.annotations.Test;

import microserviceautomation.SmartMeterPage;
import microserviceautomation.BaseTest;

public class SmartMeterTest extends BaseTest {
	
	 @Test(description = "Verify Smart Meter Flow Working Properly")
	    public void testComplaintFlow() {

	        SmartMeterPage smart = new SmartMeterPage(page);

	        smart.SmartMeterFlow();

	        System.out.println("========== SMART METER COMPLAINT FLOW WORKING FINE ==========");
	    }
	}


