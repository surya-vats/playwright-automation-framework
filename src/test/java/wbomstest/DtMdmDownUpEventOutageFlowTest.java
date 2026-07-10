package wbomstest;

import org.testng.annotations.Test;

import wboms.DtMdmDownUpEventOutageFlowPage;
import wboms.LoginPage;

public class DtMdmDownUpEventOutageFlowTest {

@Test(priority=128,
description="TC-128 Covered - Verify DT MDM Down Event creates DT outage, supports complaint mapping, crew action processing and validates DT MDM Up event handling")
public void validateDtMdmDownUpEventOutageFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-128 : DT MDM DOWN UP EVENT OUTAGE FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();

DtMdmDownUpEventOutageFlowPage dtMdmFlow=new DtMdmDownUpEventOutageFlowPage();

dtMdmFlow.dtMdmDown();

login.login();
dtMdmFlow.selectProject();

dtMdmFlow.verifyDtFaultGridData();

dtMdmFlow.createComplaintFromAPI();
dtMdmFlow.verifyLatestComplaintFromGrid();

dtMdmFlow.createComplaintFromAPI();
dtMdmFlow.verifyLatestComplaintFromGrid();

dtMdmFlow.verifyDtFaultGridData();

dtMdmFlow.assignCrewToComplaint();

dtMdmFlow.takingActionFromCrew();

dtMdmFlow.dtMdmUP();
dtMdmFlow.openProjectLoginPage();
dtMdmFlow.logoutfromCrew();
login.login();
dtMdmFlow.selectProject();

dtMdmFlow.verifyDtFaultClosedAfterMdmUp();

System.out.println();
System.out.println("************************************************");
System.out.println("TC-128 EXECUTED SUCCESSFULLY");
System.out.println("DT MDM DOWN EVENT : PASS");
System.out.println("DT FAULT CREATE   : PASS");
System.out.println("COMPLAINT MAP     : PASS");
System.out.println("CREW ACTION       : PASS");
System.out.println("DT MDM UP EVENT   : PASS");
System.out.println("************************************************");
System.out.println();
}
}

