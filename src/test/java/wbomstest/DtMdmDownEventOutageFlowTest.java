package wbomstest;
import org.testng.annotations.Test;
import wboms.DtMdmDownEventOutageFlowPage;
import wboms.LoginPage;
public class DtMdmDownEventOutageFlowTest {
@Test(priority=1,description=" TC: 122 COVERED ,Verify DT MDM Down Event creates DT outage automatically and supports outage flow validation - TC-122 Covered")
public void validateDtMdmDownEventOutageFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-122 : DT MDM DOWN EVENT OUTAGE FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();

DtMdmDownEventOutageFlowPage dtMdmFlow=new DtMdmDownEventOutageFlowPage();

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

dtMdmFlow.logoutCurrentUser();
dtMdmFlow.loginWithCrewAndSelctProject();

dtMdmFlow.openTotalComplaintsAndSelectAction();
dtMdmFlow.performOutageAnalysis();



dtMdmFlow.logoutCurrentUser();

login.login(); 
dtMdmFlow.selectProject();


dtMdmFlow.verifyComplaintClosed(dtMdmFlow.getLatestComplaintNumber());
dtMdmFlow.verifyFaultClosed(dtMdmFlow.getFaultId());
login.closeBrowser();

System.out.println();
System.out.println("************************************************");
System.out.println("TC-122 EXECUTED SUCCESSFULLY");
System.out.println("DT MDM EVENT  : PASS");
System.out.println("DT FAULT      : PASS");
System.out.println("COMPLAINT MAP : PASS");
System.out.println("CREW ASSIGN   : PASS");
System.out.println("OUTAGE CLOSE  : PASS");
System.out.println("************************************************");
System.out.println();
}

}