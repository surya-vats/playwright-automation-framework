package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.FaultManagementRoleAccessPage;
import uhbvn.LoginPage;

public class FaultManagementRoleAccessTest {

	LoginPage login;
	FaultManagementRoleAccessPage faultManagementRoleAccessPage;

	@BeforeClass
	public void setup() {

		login = new LoginPage();

		login.launchBrowser();
		login.login();

		faultManagementRoleAccessPage = new FaultManagementRoleAccessPage();
	}

	@Test(
			priority = 1,
			description = "Verify TC_78 - BSK, Concerned AE and Outbound Agent roles can access complaints and open the Fault Management System popup"
	)
	public void verifyTC78_FmsAccessFromMultipleRoles() {

		System.out.println();
		System.out.println("==================================================================");
		System.out.println("TC_78 FMS ACCESS FROM MULTIPLE ROLES STARTED");
		System.out.println("==================================================================");

		// ==================== BSK ROLE ====================

		System.out.println();
		System.out.println("********** VERIFYING FMS ACCESS FROM BSK ROLE **********");

		// Select BSK Role
		faultManagementRoleAccessPage.selectProjectAndRole();

		// Open Complaint Registration
		faultManagementRoleAccessPage.openComplaintRegistrationPage();

		// Register Complaint
		faultManagementRoleAccessPage.registerComplaintAndStoreComplaintNumber();

		// Open Fault Dashboard
		faultManagementRoleAccessPage.openFaultDashboard();

		// Open Pending Complaints
		faultManagementRoleAccessPage.openPendingComplaints();

		// Verify FMS Popup
		faultManagementRoleAccessPage.verifyFmsPopupOpenedSuccessfully();

		System.out.println("FMS Access Verified Successfully From BSK Role.");

		// Back To Role Selection
		faultManagementRoleAccessPage.backToRoleSelection();

		// ==================== CONCERNED AE ROLE ====================

		System.out.println();
		System.out.println("********** VERIFYING FMS ACCESS FROM CONCERNED AE ROLE **********");

		// Select Concerned AE Role
		faultManagementRoleAccessPage.selectConcernedAeRole();

		// Open Fault Dashboard
		faultManagementRoleAccessPage.openFaultDashboard();

		// Open Pending Complaints
		faultManagementRoleAccessPage.openPendingComplaints();

		// Verify FMS Popup
		faultManagementRoleAccessPage.verifyFmsPopupOpenedSuccessfully();

		System.out.println("FMS Access Verified Successfully From Concerned AE Role.");

		// Back To Role Selection
		faultManagementRoleAccessPage.backToRoleSelection();

		// ==================== OUTBOUND AGENT ROLE ====================

		System.out.println();
		System.out.println("********** VERIFYING FMS ACCESS FROM OUTBOUND AGENT ROLE **********");

		// Select Outbound Agent Role
		faultManagementRoleAccessPage.selectOutboundAgentRole();

		// Open Fault Dashboard
		faultManagementRoleAccessPage.openFaultDashboard();

		// Open Panchkula Complaints
		faultManagementRoleAccessPage.openPanchkulaComplaintsForOutboundRole();

		// Verify FMS Popup
		faultManagementRoleAccessPage.verifyFmsPopupOpenedSuccessfully();
		
		faultManagementRoleAccessPage.resolveFaultAndCloseComplaint();

		System.out.println("FMS Access Verified Successfully From Outbound Agent Role.");

		System.out.println();
		System.out.println("==================================================================");
		System.out.println("TC_78 FMS ACCESS FROM BSK, CONCERNED AE AND OUTBOUND AGENT VERIFIED SUCCESSFULLY");
		System.out.println("==================================================================");
	}

	@Test(priority = 2)
	public void closeApplication() {

		System.out.println();
		System.out.println("********** CLOSING APPLICATION **********");

		login.closeBrowser();

		System.out.println("********** EXECUTION COMPLETED SUCCESSFULLY **********");
	}
}