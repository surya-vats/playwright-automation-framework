package wbomstest;

import org.testng.annotations.Test;

import wboms.FaultDashboardPage;
import wboms.LoginPage;

public class FaultDashboardTest {

	@Test(priority = 1, description = "TC-76 || TC-77 || TC-78 || TC-80 Covered - Verify that the Confirmed, Unassigned and Fault Locate Pending dashboard counts for 33KV, 11KV, DT and LT faults match the corresponding fault records displayed in the outage grid.")
	public void verifyFaultDashboardCounts() {

		System.out.println();
		System.out.println("========== FAULT DASHBOARD VALIDATION STARTED ==========");

		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		FaultDashboardPage faultDashboard = new FaultDashboardPage();

		faultDashboard.selectProject();

		// TC-76
		faultDashboard.validateConfirmedFaultDashboard();

		// TC-77
		faultDashboard.validateUnassignedFaultDashboard();

		// TC-78
		faultDashboard.validateFaultLocatePendingDashboard();

		login.closeBrowser();

		System.out.println();
		System.out.println("========== FAULT DASHBOARD VALIDATION COMPLETED ==========");
		System.out.println();
	}
}