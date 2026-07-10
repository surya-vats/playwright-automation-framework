package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtCrewOutageMultipleComplaintUnmappingAndClosurePage;

public class LtCrewOutageMultipleComplaintUnmappingAndClosureTest {

@Test(priority=1,
description="TC-137 || TC-140 || TC-142 || TC-170 Covered - Validate multiple complaint unmapping from LT outage and outage closure workflow")
public void validateLtCrewOutageMultipleComplaintUnmappingAndClosureFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-137 | TC-140 | TC-142 : LT OUTAGE MULTIPLE COMPLAINT UNMAPPING FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

LtCrewOutageMultipleComplaintUnmappingAndClosurePage flow=
new LtCrewOutageMultipleComplaintUnmappingAndClosurePage();

flow.createComplaintFromAPI();
flow.createComplaintFromAPI();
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
flow.verifyLatestLtFaultGridData();

flow.unmapMultipleComplaintsFromLtOutage();

flow.verifyLatestLtFaultGridDataAfterUn_map();

flow.closeLtOutageToMaintainTestIndependence();
login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-137 | TC-140 | TC-142 FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();

}
}