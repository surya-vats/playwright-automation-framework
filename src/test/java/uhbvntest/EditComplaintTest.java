package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.EditComplaintPage;
import uhbvn.LoginPage;

public class EditComplaintTest {

	LoginPage login = new LoginPage();
	EditComplaintPage editComplaint = new EditComplaintPage();

	@BeforeClass
	public void setup() {

		login.launchBrowser();
		login.login();

	}

	@Test(
			priority = 1,
			description = "TC_85 - Verify hierarchy editing for Supply Related Complaint. "
					+ "TC_86 - Verify Commercial Complaint hierarchy is non-editable and Save button is not available. "
					+ "TC_91 - Verify Edit Complaint functionality is accessible only for Concerned AE and Outbound Agent roles. "
					+ "TC_92 - Verify Complaint Registration Time remains unchanged after editing the complaint. "
					+ "TC_95 - Verify updated complaint hierarchy is reflected in Fault Dashboard in real-time after complaint editing."
	)
	public void verifyTC85_TC86_TC91_TC92_TC95_EditComplaintFlow() {

		System.out.println();
		System.out.println("========== TC_85, TC_86, TC_91, TC_92 & TC_95 STARTED ==========");

		// Select BSK Role and Open Complaint Registration
		editComplaint.selectProjectAndRole();
		editComplaint.openComplaintRegistrationPage();

		// Register No Supply Complaint
		editComplaint.registerComplaintAndStoreComplaintNumber();

		// Open Edit Complaint Page
		editComplaint.openEditComplaintPage();

		// Search Registered No Supply Complaint
		editComplaint.searchComplaintByComplaintNumber(
				editComplaint.noSupplyComplaintNumber);

		// Store Registration Time
		editComplaint.storeRegistrationTimeBeforeEdit();

		// TC_85 - Verify Hierarchy Editing
		editComplaint.verifyHierarchyEditingForSupplyComplaint();

		// TC_95 - Verify Updated Area in Fault Dashboard
		editComplaint.verifyUpdatedAreaInFaultDashboard();

		// Open Edit Complaint Again
		editComplaint.openEditComplaintFromComplaintMenu();

		// Search Same Complaint Again
		editComplaint.searchComplaintByComplaintNumber(
				editComplaint.noSupplyComplaintNumber);

		// TC_92 - Verify Registration Time
		editComplaint.verifyRegistrationTimeAfterEdit();

		// Back to Role Selection
		editComplaint.backToRoleSelection();

		// TC_91 - Verify Edit Complaint Access for Concerned AE
		editComplaint.selectConcernedAeRole();
		editComplaint.openEditComplaintPageAfterRoleSelection();
		editComplaint.searchComplaintByComplaintNumber(
				editComplaint.noSupplyComplaintNumber);
		editComplaint.verifyEditComplaintAccessibleForAE();

		// Back to Role Selection
		editComplaint.backToRoleSelection();

		// TC_91 - Verify Edit Complaint Access for Outbound Agent
		editComplaint.selectOutboundAgentRole();
		editComplaint.openEditComplaintPageAfterRoleSelection();
		editComplaint.searchComplaintByComplaintNumber(
				editComplaint.noSupplyComplaintNumber);
		editComplaint.verifyEditComplaintAccessibleForOutboundAgent();

		// Back to BSK Role
		editComplaint.backToRoleSelection();
		editComplaint.selectProjectAndRole();
		editComplaint.openComplaintRegistrationPage();

		// Register Commercial Complaint
		editComplaint.registerCommercialComplaintAndStoreComplaintNumber();

		// Open Edit Complaint Page
		editComplaint.openEditComplaintPage();

		// Search Commercial Complaint
		editComplaint.searchComplaintByComplaintNumber(
				editComplaint.commercialComplaintNumber);

		// TC_86 - Verify Commercial Complaint is Non-Editable
		editComplaint.verifySaveButtonNotVisibleForCommercialComplaint();

		System.out.println();
		System.out.println("========== TC_85, TC_86, TC_91, TC_92 & TC_95 EXECUTED SUCCESSFULLY ==========");
	}
}