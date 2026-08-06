package uhbvntest;

import org.testng.annotations.Test;

import uhbvn.CompleteRegistrationPage2;
import uhbvn.LoginPage;

public class CompleteRegistrationTest2 {

	LoginPage login = new LoginPage();
	CompleteRegistrationPage2 complaint = new CompleteRegistrationPage2();

	@Test(priority = 1,
			description = "Complete Complaint Registration Flow | Meter (TC_38-TC_40) | Bill (TC_45-TC_48) | System Improvement (TC_54-TC_56) | Shifting (TC_57-TC_59)")	public void verifyCompleteMeterBillShiftingAndSystemImprovementFlow() {

		System.out.println();
		System.out.println("********** COMPLETE METER, BILL, SHIFTING & SYSTEM IMPROVEMENT FLOW STARTED **********");
		login.launchBrowser();
		login.login();

		// ================= METER FLOW =================

		complaint.selectProjectAndRole();
		complaint.openComplaintRegistrationPage();
	
		CompleteRegistrationPage2.complaintType = "Meter";

		complaint.registerComplaintAndStoreComplaintNumber(
				"Meter Complaints",
				"Inspect and Check correctness",
				"9992233321",
				"Meter");

		complaint.switchToConcernOfficerProject();
		complaint.verifyComplaintReceivedByConcernOfficer();

		complaint.switchToanotherOfficerProject();
		complaint.verifyComplaintNotVisibleForAnotherConcernOfficer();

		complaint.switchToSeRole();
		complaint.verifyComplaintAvailableInCommercialComplaintReport();
		complaint.verifyComplaintAvailableInRealTimeDashboard();

		System.out.println("********** METER FLOW COMPLETED **********");

		// ================= BILL FLOW =================

		complaint.navigateToComplaintRegistrationPage("Bill Complaint Registration");

		CompleteRegistrationPage2.complaintType = "Bill";

		complaint.registerComplaintAndStoreComplaintNumber(
				"Redressal of consumer’s complaint regarding billing",
				"Wrong Bill",
				"9992233321",
				"Bill");

		complaint.switchToConcernOfficerProject();
		complaint.verifyComplaintReceivedByConcernOfficer();

		complaint.switchToanotherOfficerProject();
		complaint.verifyComplaintNotVisibleForAnotherConcernOfficer();

		complaint.switchToSeRole();
		complaint.verifyComplaintAvailableInCommercialComplaintReport();
		complaint.verifyComplaintAvailableInRealTimeDashboard();

		System.out.println("********** BILL FLOW COMPLETED **********"); 

		// ================= SHIFTING FLOW =================

		complaint.navigateToComplaintRegistrationPage("Shifting Complaint Registration");

		CompleteRegistrationPage2.complaintType = "Shifting";

		complaint.registerComplaintAndStoreComplaintNumber(
				"Shifting of meter/ Service connection/ Lines/ Equipments",
				"Shifting of Transformer",
				"9992233321",
				"Shifting");

		complaint.switchToConcernOfficerProject();
		complaint.verifyComplaintReceivedByConcernOfficer();

		complaint.switchToanotherOfficerProject();
		complaint.verifyComplaintNotVisibleForAnotherConcernOfficer();

		complaint.switchToSeRole();
		complaint.verifyComplaintAvailableInCommercialComplaintReport();
		complaint.verifyComplaintAvailableInRealTimeDashboard();

		System.out.println("********** SHIFTING FLOW COMPLETED **********");
		
		// ================= SYSTEM IMPROVEMENT FLOW =================

		complaint.navigateToComplaintRegistrationPage("System Improvement Complaint Registration");

		CompleteRegistrationPage2.complaintType = "System Improvement";

		complaint.registerComplaintAndStoreComplaintNumber(
				"Others",
				"System Improvement -Maintenance",
				"9992233321",
				"System Improvement");

		complaint.switchToConcernOfficerProject();
		complaint.verifyComplaintReceivedByConcernOfficer();

		complaint.switchToanotherOfficerProject();
		complaint.verifyComplaintNotVisibleForAnotherConcernOfficer();

		complaint.switchToSeRole();
		complaint.verifyComplaintAvailableInCommercialComplaintReport();
		complaint.verifyComplaintAvailableInRealTimeDashboard();

		System.out.println("********** SYSTEM IMPROVEMENT FLOW COMPLETED **********");
		
		System.out.println("********** COMPLETE METER, BILL, SHIFTING & SYSTEM IMPROVEMENT FLOW COMPLETED **********");

		
	}

	@Test(priority = 2, description = "TC_45 Covered - Verify Account Number is mandatory for Bill Related Complaint")
	public void verifyAccountNumberMandatoryForBillComplaint() {

		System.out.println();
		System.out.println("********** TC_45 STARTED **********");
		System.out.println("Verify Account Number Is Mandatory For Bill Related Complaint");
		

		
		complaint.verifyAccountNumberMandatoryForBillComplaint();


		System.out.println("********** TC_45 COMPLETED **********");
		System.out.println();
	}

	@Test(priority = 3)
	public void closeApplication() {

		System.out.println();
		System.out.println("********** CLOSING APPLICATION **********");

		login.closeBrowser();

		System.out.println("********** EXECUTION COMPLETED SUCCESSFULLY **********");
	}
}