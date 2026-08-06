package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.CommercialComplaintActionPage;
import uhbvn.LoginPage;

public class CommercialComplaintActionTest {

	LoginPage login = new LoginPage();
	CommercialComplaintActionPage commercialComplaint = new CommercialComplaintActionPage();

	@BeforeClass
	public void setup() {

		login.launchBrowser();
		login.login();

	}

	@Test(
			priority = 1,
			description = "TC_XX - Verify registered Commercial Complaint details are displayed correctly in Action On Complaint page."
	)
	public void verifyCommercialComplaintActionFlow() {

		System.out.println();
		System.out.println("========== COMMERCIAL COMPLAINT ACTION FLOW STARTED ==========");

		// Select BSK Role
		commercialComplaint.selectProjectAndRole();

		// Open Complaint Registration
		commercialComplaint.openComplaintRegistrationPage();

		// Register Commercial Complaint
		commercialComplaint.registerCommercialComplaintAndStoreComplaintNumber();

		// Back to Role Selection
		commercialComplaint.backToRoleSelection();

		// Select Concerned AE Role
		commercialComplaint.selectConcernedAeRole();

		// Open Action On Complaint Page
		commercialComplaint.openActionOnComplintPage();

		// Open Registered Commercial Complaint
		commercialComplaint.openRegisteredCommercialComplaint();

		// Verify Complaint Details
		commercialComplaint.verifyComplaintDetails(
				commercialComplaint.commercialComplaintNumber,
				"Ankit",
				"9992233321",
				"1410330000",
				"AWHO Society Sector 27");

		System.out.println();
		System.out.println("========== COMMERCIAL COMPLAINT ACTION FLOW EXECUTED SUCCESSFULLY ==========");
	}
}