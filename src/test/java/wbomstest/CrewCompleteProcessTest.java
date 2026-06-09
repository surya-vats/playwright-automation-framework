package wbomstest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import wboms.CrewCompleteProcessPagee;
import wboms.LoginPage;

public class CrewCompleteProcessTest {
@Test ( priority = 1,description = "Validate end-to-end crew completion process including complaint creation, complaint assignment, crew allocation,"
		+ " latest complaint verification, and crew completion workflow validation.")
public void runCrewCompleteProcessTest() {
	System.out.println();
System.out.println("****** CREW COMPLETE PROCESS TEST STARTED ******");

LoginPage login = new LoginPage();
login.launchBrowser();
login.login(); 

CrewCompleteProcessPagee crewProcess=new CrewCompleteProcessPagee();

crewProcess.createComplaintFromMockService();
crewProcess.selectProject();
crewProcess.verifyLatestComplaintFromGrid();

crewProcess.assignCrewToComplaint();
crewProcess.verifyLatestComplaintFromGrid();
crewProcess.changeCrewToComplaint();
crewProcess.startCrewCompleteProcess();

System.out.println("****** CREW COMPLETE PROCESS TEST COMPLETED ******");
System.out.println();

}
}
