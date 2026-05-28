package wbomstest;

import org.testng.annotations.Test;
import wboms.ComplaintCreationAndClosureFlowPage;
import wboms.LoginPage;

public class ComplaintCreationAndClosureFlowTest  {

@Test(priority=1,description="Verify Complaint Creation And Closure Flow Using API")

public void verifyComplaintCreationAndClosureFlow() {
	System.out.println();


System.out.println("********** WBOMS FLOW STARTED **********");

LoginPage login=new LoginPage();
login.setUp();

ComplaintCreationAndClosureFlowPage flow=
new ComplaintCreationAndClosureFlowPage(login.page,login.context,login.request);

flow.createComplaintFromAPI();
flow.selectProject();
flow.verifyLatestComplaintFromGrid();
flow.closeComplaintFromGrid();


System.out.println("********** WBOMS FLOW COMPLETED **********");
System.out.println();


}

}