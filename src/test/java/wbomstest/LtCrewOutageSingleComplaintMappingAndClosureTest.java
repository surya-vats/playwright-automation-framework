package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.LtCrewOutageSingleComplaintMappingAndClosurePage;

public class LtCrewOutageSingleComplaintMappingAndClosureTest {

@Test(priority=1,
description="TC-131 || TC-133 || TC-138 || TC-157 Covered - Validate LT crew outage creation, complaint mapping and automatic complaint closure workflow")
public void validateLtCrewOutageComplaintMappingAndClosureFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-131 || TC-133 || TC-138 : LT CREW OUTAGE COMPLAINT MAPPING AND CLOSURE FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

LtCrewOutageSingleComplaintMappingAndClosurePage flow=
new LtCrewOutageSingleComplaintMappingAndClosurePage();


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
flow.compalintMappingOnLTOutage();
flow.logoutfromCrew();
login.login(); 
flow.verifyLatestLtFaultGridData();
flow.closeLtOutageFromFaultAnalysis();
flow.verifyComplaintAutoClosedAfterLtOutageClosure();
login.closeBrowser();


System.out.println();
System.out.println("********************************************************");
System.out.println("TC-131 & TC-133 FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();

}
}