
package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtCrewOutageSingleComplaintUnmappingAndClosurePage;

public class LtCrewOutageSingleComplaintUnmappingAndClosureTest {

@Test(priority=1,description="TC-159 Covered - Validate single complaint unmapping from LT outage and outage closure workflow")
public void validateLtCrewOutageSingleComplaintUnmappingAndClosureFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-159 : LT OUTAGE SINGLE COMPLAINT UNMAPPING FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

LtCrewOutageSingleComplaintUnmappingAndClosurePage flow=new LtCrewOutageSingleComplaintUnmappingAndClosurePage();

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

flow.unmapSingleComplaintFromLtOutage();

flow.verifyLatestLtFaultGridDataAfterSingleUnmap();

flow.closeLtOutageToMaintainTestIndependence();

login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-159 FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();

}
}