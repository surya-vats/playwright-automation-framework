package wbomstest;

import org.testng.annotations.Test;

import wboms.LoginPage;
import wboms.MapComplaintOptionOnFaultByCrewPage;

public class MapComplaintOptionOnFaultByCrewTest {

@Test(priority=1,
description="TC-205 Covered - Validate crew user can map complaint with DT outage using Map Complaint option and verify complaint and fault details after mapping.")
public void validateMapComplaintOptionOnFaultByCrewFlow() {

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-205 : MAP COMPLAINT OPTION ON FAULT BY CREW FLOW");
	System.out.println("********************************************************");

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	MapComplaintOptionOnFaultByCrewPage crew=new MapComplaintOptionOnFaultByCrewPage();

	crew.createComplaintFromAPI();

	crew.selectProject();

	crew.verifyLatestComplaintFromGridBeforeMapping();

	crew.createDtOutage();

	crew.verifyDtFaultGridDataBeforeMapping();

	crew.assignCrewToDtOutage();

	crew.logoutCurrentUser();

	crew.loginWithCrewAndSelctProject();

//	crew.openTotalComplaintsAndSelectAction();

	crew.openDtOutageAndSelectAction();

	crew.multipleComplaintMappingOnLTOutage();

	crew.logoutfromCrew();

	login.login();

	crew.verifyLatestDtFaultGridData();

	crew.closeDtOutageToMaintainTestIndependence();

	

	login.closeBrowser();

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-205 FLOW EXECUTED SUCCESSFULLY");
	System.out.println("********************************************************");
	System.out.println();
}
}