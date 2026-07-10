package wbomstest;



import org.testng.annotations.Test;

import wboms.LoginPage;
import wboms.LtCccOutageComplaintAutoClosurePage;



public class LtCccOutageComplaintAutoClosureTest {

	@Test(priority = 1, description = "TC-41 Covered -Validate complaint creation through API, LT outage creation from complaint,"
			+ " LT fault verification, LT outage closure and automatic complaint closure workflow.")
	
	public void validateLtOutageComplaintAutoClosureFlow() {
	System.out.println("*********** LT OUTAGE COMPLAINT AUTO CLOSURE FLOW STARTED ************");

	LoginPage login = new LoginPage();
	login.launchBrowser();
	login.login();
	
	LtCccOutageComplaintAutoClosurePage flow=new LtCccOutageComplaintAutoClosurePage();
flow.selectProject();

flow.createComplaintFromAPI();

flow.verifyLatestComplaintFromGrid(); 

flow.createLtOutageFromComplaint();

flow.verifyLatestLtFaultGridData();

flow.closeLtOutageFromFaultAnalysis();

flow.verifyComplaintAutoClosedAfterLtOutageClosure();
login.closeBrowser();

System.out.println("RESULT :  LT OUTAGE COMPLAINT AUTO CLOSURE FLOW SUCCESSFULLY PASSED");

}
}