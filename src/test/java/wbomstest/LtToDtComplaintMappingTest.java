package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtToDtComplaintMappingPage;

public class LtToDtComplaintMappingTest {

@Test(priority = 1,
description = "- TC-143 Covered-Validate that a complaint can be unmapped from LT outage and mapped to DT outage successfully ")
public void validateLtToDtComplaintMappingFlow() {

System.out.println();
System.out.println("****** TC-143 LT TO DT COMPLAINT MAPPING FLOW STARTED ******");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

LtToDtComplaintMappingPage mapping=new LtToDtComplaintMappingPage();

mapping.createComplaintFromAPI();
mapping.createComplaintFromAPI();
mapping.selectProject();
mapping.verifyLatestComplaintFromGrid();

mapping.assignCrewToComplaint();

mapping.logoutCurrentUser();
mapping.loginWithCrewAndSelctProject();

mapping.openTotalComplaintsAndSelectAction();
mapping.createLtOutageFromCrew();

mapping.openLTOutageAndSelectAction();
mapping.multipleComplaintMappingOnLTOutage();

mapping.logoutfromCrew();

login.login();
mapping.selectProject(); 

mapping.verifyLatestLtFaultGridDataAfterMapping();

mapping.unmapMultipleComplaintsFromLtOutage();

mapping.verifyLatestLtFaultGridDataAfterUn_map();

mapping.createDtOutage();

mapping.verifyDtFaultGridDataBeforeMapping();

mapping.mapComplaintsWithFault();

mapping.verifyDtFaultGridDataAfterMapping();
mapping.closeDtOutageToMaintainTestIndependence();
mapping.closeLtOutageToMaintainTestIndependence();
login.closeBrowser();

System.out.println("****** TC-143 LT TO DT COMPLAINT MAPPING FLOW COMPLETED ******");
}
}