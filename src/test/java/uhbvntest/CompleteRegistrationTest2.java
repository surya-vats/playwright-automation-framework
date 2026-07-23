package uhbvntest;

import org.testng.annotations.Test;

import uhbvn.CompleteRegistrationPage2;
import uhbvn.LoginPage;

public class CompleteRegistrationTest2 {

	LoginPage login = new LoginPage();
	CompleteRegistrationPage2 complaint = new CompleteRegistrationPage2();

	@Test(priority = 1, description = "TC_38 | TC_39 | TC_40 Covered - Verify Meter Complaint Registration, Concern Officer Visibility, Another Officer Restriction, Commercial Complaint Report and Real Time Dashboard")
	public void verifyMeterComplaintCompleteFlow() {

		System.out.println();
		System.out.println("********** TC_38 | TC_39 | TC_40 STARTED **********");
		System.out.println("Verify Complete Meter Complaint Flow");

		login.launchBrowser();
		login.login();

		// BSK
		complaint.selectProjectAndRole();
		complaint.openComplaintRegistrationPage();
		complaint.registerMeterComplaintAndStoreComplaintNumber();

		// Concern Officer
		complaint.switchToConcernOfficerProject();
		complaint.verifyComplaintReceivedByConcernOfficer();

		// Another Officer
		complaint.switchToanotherOfficerProject();
		complaint.verifyComplaintNotVisibleForAnotherConcernOfficer();

		// SE Role
		complaint.switchToSeRole();
		complaint.verifyComplaintAvailableInCommercialComplaintReport();
		complaint.verifyComplaintAvailableInRealTimeDashboard();

		System.out.println("********** TC_38 | TC_39 | TC_40 COMPLETED **********");
		System.out.println();
	}

	@Test(priority = 2)
	public void closeApplication() {

		System.out.println();
		System.out.println("********** CLOSING APPLICATION **********");

		login.closeBrowser();

		System.out.println("********** EXECUTION COMPLETED SUCCESSFULLY **********");
	}
}