
package microserviceautomationtest;

import org.testng.annotations.Test;

import microserviceautomation. CheckMeterPage;
import microserviceautomation.BaseTest;

public class CheckMeterTest  extends BaseTest {
	
	 @Test(description = "Verify Check Meter Complaint Flow Working Properly")
	    public void testComplaintFlow() {

		 CheckMeterPage meter = new CheckMeterPage (page);

	        meter.checkMeterFlow();

	        System.out.println("========== CHECK METER COMPLAINT FLOW WORKING FINE ==========");
	    }
	}


