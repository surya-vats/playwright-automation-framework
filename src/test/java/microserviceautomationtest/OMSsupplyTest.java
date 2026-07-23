package microserviceautomationtest;

import org.testng.annotations.Test;
import microserviceautomation.BaseTest;
import microserviceautomation.OMSsupplyPage;
public class OMSsupplyTest extends BaseTest {

	@Test(description = "Verify OMS Supply Complaint Flow Working Properly")
	public void testOmsComplaintFlow() {
		OMSsupplyPage supply = new OMSsupplyPage(page);  // Line 10
		supply.performOmsFlow();  
		System.out.println("========== OMS FLOW WORKING FINE ==========");
	}

}
