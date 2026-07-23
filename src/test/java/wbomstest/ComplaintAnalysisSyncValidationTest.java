
package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintAnalysisSyncValidationPage;
import wboms.LoginPage;

public class ComplaintAnalysisSyncValidationTest {

	@Test(priority = 1,
			description = " TC 32 || T 33 COVERED Validate complaint analysis synchronization between Control Room and"
					+ " Crew users by verifying remark visibility, real-time data synchronization, "
					+ "and parallel outage analysis workflow. Covers TC-32 (Crew-Control Room Data Sync Validation)"
					+ " and TC-33 (Parallel Outage Analysis Validation).")
	public void validateComplaintAnalysisSyncFlow() {

System.out.println("========== COMPLAINT ANALYSIS SYNC VALIDATION STARTED ==========");

LoginPage login = new LoginPage();
login.launchBrowser();
login.login();


ComplaintAnalysisSyncValidationPage syncPage= new ComplaintAnalysisSyncValidationPage();

syncPage.createComplaintFromAPI(); 
syncPage.selectProject();
syncPage.verifyLatestComplaintFromGrid();
syncPage.assignCrewToComplaint();
syncPage.updateControlRoomAnalysisRemark();
syncPage.logoutCurrentUser();
syncPage.loginWithCrewAndSelctProject();
syncPage.openTotalComplaintsAndSelectAction();
syncPage.performCrewAction("In Progress");
syncPage.openTotalComplaintsAndSelectAction();
syncPage.verifyCrewAndControlRoomRemarkSync();
login.closeBrowser();

System.out.println("========== COMPLAINT ANALYSIS SYNC VALIDATION COMPLETED ==========");
}
}