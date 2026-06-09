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
login.login();

		ComplaintCreationAndGridVerificationPage flow=
				new ComplaintCreationAndGridVerificationPage();
		
		flow.createComplaintFromMockService();
		flow.selectProject();
		flow.verifyLatestComplaintFromGrid();
		
		System.out.println("**********  COMPLAINT CREATION AND GRID VERIFICATION COMPLETED **********");
		System.out.println();
		
		
	}
	
	

}
