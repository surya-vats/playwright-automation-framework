package wbomstest;

import org.testng.annotations.Test;

import wboms.LoginPage;
import wboms.MapExistingFaultOptionOnComplaintByCrewPage;

public class MapExistingFaultOptionOnComplaintByCrewTest {

@Test(priority=1,
description="TC-206 Covered - Validate crew user can map complaint with existing DT fault using Map Existing Fault option and verify complaint and DT fault details after mapping.")
public void validateExistingFaultMappingByCrewFlow() {

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-206 : MAP EXISTING FAULT OPTION ON COMPLAINT BY CREW FLOW");
	System.out.println("********************************************************");

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	MapExistingFaultOptionOnComplaintByCrewPage mapping=new MapExistingFaultOptionOnComplaintByCrewPage();

	mapping.createComplaintFromAPI();

	mapping.selectProject();

	mapping.verifyLatestComplaintFromGrid();
	mapping.assignCrewToComplaint();
	mapping.verifyLatestComplaintAfterCrewAssignment();
	mapping.createDtOutage();

	mapping.verifyDtFaultGridDataBeforeMapping();



	mapping.logoutCurrentUser();

	mapping.loginWithCrewAndSelctProject();

	mapping.openTotalComplaintsAndSelectAction();

	mapping.mapExistingFaultFromCrew();

	mapping.logoutfromCrew();

	login.login();

	mapping.verifyLatestDtFaultGridData();

	mapping.closeDtOutageToMaintainTestIndependence();

	login.closeBrowser();

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-206 FLOW EXECUTED SUCCESSFULLY");
	System.out.println("********************************************************");
	System.out.println();
}
}