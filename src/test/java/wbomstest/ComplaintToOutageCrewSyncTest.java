package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintToOutageCrewSyncPage;
import wboms.LoginPage;

public class ComplaintToOutageCrewSyncTest {


	@Test(priority = 1, description = "TC-46 Covered - Validate complaint to crew synchronization flow including complaint creation, crew assignment, crew dashboard verification, outage creation and outage mapping verification")public void validateComplaintToCrewSyncFlow() {

		System.out.println("========== TC-46 COMPLAINT TO CREW SYNC FLOW STARTED ==========");
		
LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

ComplaintToOutageCrewSyncPage syncPage=new ComplaintToOutageCrewSyncPage();

syncPage.createComplaintFromAPI(); 
syncPage.selectProject();
syncPage.verifyLatestComplaintFromGrid();
syncPage.assignCrewToComplaint();
syncPage.logoutCurrentUser();
syncPage.loginWithCrewAndSelctProject();
syncPage.openTotalComplaintsAndSelectAction();
syncPage.verifyComplaintNumberInCrewDashboard();
syncPage.logoutCrewUser();
login.login();
syncPage.selectProject(); 
syncPage.createDtOutage();
syncPage.verifyDtFaultGridData();
syncPage.assignCrewToOutage();
syncPage.logoutCurrentUser();
syncPage.loginWithCrewAndSelctProject();
syncPage.verifyOutageMappedInCrewDashboard();
syncPage.closeDtOutageToMaintainTestIndependence();  
login.closeBrowser();

System.out.println("========== TC-46 COMPLAINT TO CREW SYNC FLOW COMPLETED ==========");

	}}