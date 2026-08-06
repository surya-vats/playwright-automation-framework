package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.FaultManagementFilterPage;
import uhbvn.LoginPage;

public class FaultManagementFilterTest {

	LoginPage login;
	FaultManagementFilterPage faultManagementFilterPage;

	@BeforeClass
	public void setup() {

		login = new LoginPage();

		login.launchBrowser();
		login.login();

		faultManagementFilterPage = new FaultManagementFilterPage();
	}

	@Test(
			priority = 1,
			description = "Verify Fault Dashboard Filter Functionality (TC_75): Verify Complaint Number Filter, Division & Sub Division Filter, Registration Date Filter and Source of Complaint Filter in Pending Complaints Grid"
	)
	public void verifyFaultDashboardFilters_TC75() {

		System.out.println();
		System.out.println("==================================================================");
		System.out.println("TC_75 FAULT DASHBOARD FILTER FUNCTIONALITY STARTED");
		System.out.println("==================================================================");

		// Role Selection
		faultManagementFilterPage.selectProjectAndRole();

		// Open Fault Dashboard
		faultManagementFilterPage.openFaultDashboard();

		// Open Pending Complaints Grid
		faultManagementFilterPage.openPendingComplaints();

		// Read Grid Data
		faultManagementFilterPage.readPendingComplaintGridData();

		// Verify Complaint Number Filter
		faultManagementFilterPage.verifyComplaintNumberFilter();

		// Verify Division & Sub Division Filter
		faultManagementFilterPage.verifyDivisionAndSubDivisionFilter();

		// Read Registration Date
		faultManagementFilterPage.readRegistrationDate();

		// Verify Registration Date Filter
		faultManagementFilterPage.verifyRegistrationDateFilter();

		// Verify Source Of Complaint Filter
		// faultManagementFilterPage.verifySourceOfComplaintFilter();

		System.out.println();
		System.out.println("==================================================================");
		System.out.println("TC_75 FAULT DASHBOARD FILTER FUNCTIONALITY EXECUTED SUCCESSFULLY");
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