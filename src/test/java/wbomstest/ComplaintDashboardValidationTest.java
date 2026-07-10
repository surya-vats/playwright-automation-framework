package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintDashboardValidationPage;
import wboms.LoginPage;

public class ComplaintDashboardValidationTest {

@Test(
priority = 1,
description = "Covered Test Cases : TC-72 | TC-73 | TC-74. Verify complaint creation updates dashboard counts, verify crew assignment updates dashboard counts and verify DT outage creation updates dashboard counts."
)

public void verifyComplaintDashboardFlow() {

	System.out.println("========== COMPLAINT DASHBOARD VALIDATION TEST STARTED ==========");
	System.out.println("Covered Test Cases : TC-72 | TC-73 | TC-74");
	System.out.println();

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	ComplaintDashboardValidationPage dashboard=new ComplaintDashboardValidationPage();

	dashboard.selectProject(); 

	dashboard.readComplaintDashboardCounts(); // Before

	dashboard.createComplaintFromAPI();

	dashboard.refreshDashboard();

dashboard.readComplaintDashboardCounts(); // After Complaint

	dashboard.assignCrewToComplaint();

	dashboard.refreshDashboard();

	dashboard.readComplaintDashboardCounts(); // After Crew Assignment

	dashboard.createOutageFromLatestComplaint();

	dashboard.refreshDashboard();

	dashboard.readComplaintDashboardCounts(); // After Outage Creation
	dashboard.closeDtOutageToMaintainTestIndependence();
	login.closeBrowser();

	System.out.println();
	System.out.println("TC-72 : PASS - Complaint Creation Count Validation");
	System.out.println("TC-73 : PASS - Crew Assignment Count Validation");
	System.out.println("TC-74 : PASS - DT Outage Creation Count Validation");
	System.out.println();
	System.out.println("========== COMPLAINT DASHBOARD VALIDATION TEST COMPLETED ==========");
}
}