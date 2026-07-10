package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtCrewOutageMultipleComplaintMappingAndClosurePage;

public class LtCrewOutageMultipleComplaintMappingAndClosureTest {

@Test(priority=1,
description="TC-139 || TC-48 || TC-158 Covered - Validate multiple LT complaints mapping with LT outage and automatic complaint closure workflow")
public void validateLtCrewOutageMultipleComplaintMappingAndClosureFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-139 : LT CREW MULTIPLE COMPLAINT MAPPING AND CLOSURE FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

LtCrewOutageMultipleComplaintMappingAndClosurePage flow=
new LtCrewOutageMultipleComplaintMappingAndClosurePage();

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

flow.verifyLatestLtFaultGridData();

flow.closeLtOutageFromFaultAnalysis();

flow.verifyComplaintAutoClosedAfterLtOutageClosure();
login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-139 FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();

}
}