package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintCreationFromAPIAndClosurePage;
import wboms.LoginPage;

public class ComplaintCreationFromAPIAndClosureTest {

	@Test(priority = 1, description = " TC-55 || TC -141 || TC-164 Covered -Verify complaint creation through API, validate complaint visibility in grid,"
			+ " close the complaint successfully and verify end-to-end complaint lifecycle.")

public void verifyComplaintCreationFromAPIAndClosureFlow() {
	

System.out.println("*********** API COMPLAINT CREATION AND CLOSURE FLOW STARTED ************");


LoginPage login = new LoginPage();
login.launchBrowser();
login.login();



ComplaintCreationFromAPIAndClosurePage complaint = new ComplaintCreationFromAPIAndClosurePage();

complaint.createComplaintFromAPI();
complaint.selectProject();
complaint.verifyLatestComplaintFromGrid();
complaint.closeComplaintFromGrid();
login.closeBrowser();

System.out.println(" API COMPLAINT CREATION AND CLOSED SUCCESSFULLY PASSED");
}
}
