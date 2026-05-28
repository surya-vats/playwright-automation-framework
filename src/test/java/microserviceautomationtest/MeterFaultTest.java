package microserviceautomationtest;


import org.testng.Assert;
import org.testng.annotations.Test;
import microserviceautomation.BaseTest;
import microserviceautomation.MeterFaultPage;

import microserviceautomation.UIActions;

public class MeterFaultTest extends BaseTest {

	@Test(description = "Verify Complaint load change Flow Working Properly")
	public void testComplaintFlow() {

		MeterFaultPage meter = new MeterFaultPage(page);

		meter.performMeterFaultFlow();

		System.out.println("==========  METER FAULT COMPLAINT FLOW WORKING FINE ==========");
	}
}