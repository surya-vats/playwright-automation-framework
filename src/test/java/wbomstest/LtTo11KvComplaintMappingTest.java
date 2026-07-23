package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtTo11KvComplaintMappingPage;

public class LtTo11KvComplaintMappingTest {

@Test(priority=1,description="TC-144 || TC CoveredValidate LT complaint mapping with 11 KV outage and verify complaint count updates correctly on 11 KV fault grid - ")
public void validateLtComplaintTo11KvOutageMappingFlow() {

	System.out.println();
	System.out.println("****** LT COMPLAINT TO 11 KV OUTAGE MAPPING FLOW TEST STARTED ******");

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	LtTo11KvComplaintMappingPage flow=new LtTo11KvComplaintMappingPage();

	flow.createComplaintFromAPI();
	flow.createComplaintFromAPI();
	flow.selectProject();
	flow.verifyLatestComplaintFromGrid();
	flow.assignCrewToComplaint();

	flow.logoutCurrentUser();
	flow.loginWithCrewAndSelctProject(); 

	flow.openTotalComplaintsAndSelectAction();
	flow.createLtOutageFromCrew();

	flow.openLTOutageAndSelectAction();
	flow.multipleComplaintMappingOnLTOutage();
	flow.logoutfromCrew();

	login.login();
	flow.selectProject();

	
	flow.verifyLatestLtFaultGridDataAfterMapping();

	flow.unmapMultipleComplaintsFromLtOutage();
	flow.verifyLatestLtFaultGridDataAfterUn_map();


	flow.switchToDivisionControlRoom();
	flow.create11KvOutage();
	flow.verify11KvFaultGridDataBeforeMapping();

	flow.mapComplaintsWithFault();
	flow.verify11KvFaultGridDataAfterMapping();

	flow.close11KvOutageToMaintainTestIndependence();
	flow.closeLtOutageToMaintainTestIndependence();
	login.closeBrowser();

	System.out.println();
	System.out.println("****** LT COMPLAINT TO 11 KV OUTAGE MAPPING FLOW TEST COMPLETED ******");
}
}