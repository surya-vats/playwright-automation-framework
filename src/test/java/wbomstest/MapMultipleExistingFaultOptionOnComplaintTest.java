package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.MapMultipleExistingFaultOptionOnComplaintPage;

public class MapMultipleExistingFaultOptionOnComplaintTest {

@Test(priority=1,
description="TC-204 Covered - Validate multiple complaints mapping with an existing DT fault using Map Existing Fault option, verify crew synchronization on all mapped complaints, and validate DT fault details after mapping.")
public void validateMultipleExistingFaultMappingAndCrewSynchronizationFlow() {

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-204 : MULTIPLE EXISTING FAULT MAPPING AND CREW SYNCHRONIZATION FLOW");
	System.out.println("********************************************************");

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	MapMultipleExistingFaultOptionOnComplaintPage mapping=new MapMultipleExistingFaultOptionOnComplaintPage();

	mapping.createComplaintFromAPI();
	mapping.createComplaintFromAPI();
	mapping.createComplaintFromAPI();

	mapping.selectProject();

	mapping.verifyLatestComplaintsFromGridBeforeMapping();

	mapping.createDtOutage();

	mapping.verifyDtFaultGridDataBeforeMapping();

	mapping.assignCrewToDtOutage();

	mapping.mapMultipleComplaintsWithExistingFault();

	mapping.verifyLatestComplaintsFromGridAfterMapping();

	mapping.verifyDtFaultGridDataAfterMapping();

	mapping.closeDtOutageToMaintainTestIndependence();

	login.closeBrowser();

	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-204 FLOW EXECUTED SUCCESSFULLY");
	System.out.println("********************************************************");
	System.out.println();
}
}