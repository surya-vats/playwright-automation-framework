package wbomstest;
import org.testng.annotations.Test;

import wboms.ComplaintCreationAndGridVerificationPage;
import wboms.LoginPage;

public class ComplaintCreationAndGridVerificationTest {
	
	@Test(priority = 1,description = "Validate Complaint Creation and Grid Verification")
	public void validateComplaintCreationAndGridVerification() {
		System.out.println();
		
		System.out.println("**********  COMPLAINT CREATION AND GRID VERIFICATION STARTED **********");
		
	


LoginPage login = new LoginPage();
login.launchBrowser();


		ComplaintCreationAndGridVerificationPage flow=
				new ComplaintCreationAndGridVerificationPage();
		
		flow.createComplaintFromMockService();
	
		login.login();
		flow.selectProject();
		flow.verifyLatestComplaintFromGrid();
		login.closeBrowser();
		
		System.out.println("**********  COMPLAINT CREATION AND GRID VERIFICATION COMPLETED **********");
		System.out.println();
		
		
	}
	
	

}
