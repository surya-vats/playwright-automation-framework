package wbomstest;

import org.testng.annotations.Test;

import wboms.LTCrewConsumerSideIssueClosurePage;
import wboms.LoginPage;

public class LTCrewConsumerSideIssueClosureTest {
	@Test(priority = 1, description = " TC-126 COVERED, Validate complaint creation through API, project selection,"
			+ " grid verification, crew assignment, consumer side issue closure by LT Crew and"
			+ " verify complaint is removed from active complaint grid.")
	public void validateLTCrewConsumerSideIssueClosureFlow() {
		System.out.println();
		System.out.println("========== LT CREW CONSUMER SIDE ISSUE CLOSURE FLOW STARTED ==========");

LoginPage login = new LoginPage();
login.launchBrowser();  
login.login();


LTCrewConsumerSideIssueClosurePage consumerFlow=new LTCrewConsumerSideIssueClosurePage();

consumerFlow.createComplaintFromAPI();
consumerFlow.selectProject();
consumerFlow.verifyLatestComplaintFromGrid();
consumerFlow.assignCrewToComplaint();
consumerFlow.logoutCurrentUser();
consumerFlow.loginWithCrewAndSelctProject();
consumerFlow.openTotalComplaintsAndSelectAction();
consumerFlow.complaintConsumerSideIssueFlow();
consumerFlow.logoutCrewUser();
consumerFlow.verifyComplaintClosedAfterConsumerSideIssueClosure();

login.closeBrowser();





System.out.println("========== LT CREW CONSUMER SIDE ISSUE CLOSURE FLOW COMPLETED ==========");
System.out.println();

}
}