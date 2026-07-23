package wbomstest;

import org.testng.annotations.Test;

import wboms.CrewAssignPage;
import wboms.LoginPage;

public class CrewAssignmentFlowTest {
	
	
	@Test(priority = 1, description = " TC-52 || TC-170  Covered -Validate successful complaint creation through Mock Service, "
			+ "complaint verification in grid, crew assignment and crew reassignment workflow.")	 
	public void runCrewAssignmentFlow() {
		 
			System.out.println();
			
			System.out.println("**********  CREW ASSIGNMENT FLOW STARTED **********");
		 
		 LoginPage login = new LoginPage();
		 login.launchBrowser();
		 login.login();
CrewAssignPage crewAssignPage = new CrewAssignPage();
crewAssignPage.cleanupExistingOutages	();
crewAssignPage.createComplaintFromAPI();
//crewAssignPage.selectProject();
crewAssignPage.verifyLatestComplaintFromGrid();

crewAssignPage.assignCrewToComplaint();
crewAssignPage.changeCrewToComplaint();
crewAssignPage.sequeneceOfEvent();
login.closeBrowser();


System.out.println("********** CREW ASSIGNMENR FLOW SUCCESSFULLY COMPLETED **********");
System.out.println();


	 }

}
