package wbomstest;

import org.testng.annotations.Test;

import wboms.ApiEventFlowPage;
import wboms.LoginPage;

public class ApiEventFlowTest {

	@Test(priority = 1, description = "Verify Complaint Registration API execution and complaint creation in WBOMS.")
	public void verifyComplaintRegistrationApi() {

		System.out.println();
		System.out.println("************************************************");
		System.out.println("WBOMS API EVENT FLOW STARTED");
		System.out.println("************************************************");

		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		ApiEventFlowPage apiFlow = new ApiEventFlowPage();

		apiFlow.createComplaintFromAPI();
		apiFlow.selectProject();
		apiFlow.verifyLatestComplaintFromGrid();

		login.closeBrowser();

		System.out.println("************************************************");
		System.out.println("WBOMS API EVENT FLOW COMPLETED");
		System.out.println("************************************************");
		System.out.println();
	}

	@Test(priority = 2, description = "Verify DT MDM Event API execution and DT outage creation.")
	public void verifyDtMdmEventApi() {

		// TODO
		// login
		// triggerDtMdmEventAPI();
		// selectProject();
		// verifyDtOutage();
		// closeBrowser();

	}

	@Test(priority = 3, description = "Verify Feeder MDM Event API execution and feeder outage creation.")
	public void verifyFeederMdmEventApi() {

		// TODO
		// login
		// triggerFeederMdmEventAPI();
		// selectProject();
		// verifyFeederOutage();
		// closeBrowser();

	}

}