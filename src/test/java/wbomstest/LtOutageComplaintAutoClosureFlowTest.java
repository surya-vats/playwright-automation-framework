package wbomstest;

import org.testng.annotations.Test;

import wboms.LoginPage;
import wboms.LtOutageComplaintAutoClosureFlowPage;

public class LtOutageComplaintAutoClosureFlowTest {

@Test(priority = 1,description = "Validate complete LT Outage Complaint Auto Closure Flow")
public void validateLtOutageComplaintAutoClosureFlow() {

	LoginPage login=new LoginPage();
	login.setUp();

	LtOutageComplaintAutoClosureFlowPage flow=
			new LtOutageComplaintAutoClosureFlowPage(login.page,login.context,login.request);
flow.selectProject();

flow.createComplaintFromAPI();

flow.verifyLatestComplaintFromGrid();

flow.createLtOutageFromComplaint();

flow.verifyLatestLtFaultGridData();

flow.closeLtOutageFromFaultAnalysis();

flow.verifyComplaintAutoClosedAfterLtOutageClosure();

}
}