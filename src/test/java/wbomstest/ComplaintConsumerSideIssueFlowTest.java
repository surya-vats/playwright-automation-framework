
package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintConsumerSideIssueFlowPage;

import wboms.LoginPage;

public class ComplaintConsumerSideIssueFlowTest {

	@Test(priority=1,description="Verify Complaint Creation And Consumer Side Issue Flow Using API With Negative And Positive Validation Scenario")
	public void verifyComplaintCreationAndConsumerSideIssueFlow() {
		System.out.println();



		System.out.println("========== WBOMS CONSUMER SIDE ISSUE FLOW STARTED ==========");

LoginPage login=new LoginPage();
login.setUp();

ComplaintConsumerSideIssueFlowPage flow=
new ComplaintConsumerSideIssueFlowPage(login.page,login.context,login.request);

flow.createComplaintFromAPI();
flow.selectProject();
flow.verifyLatestComplaintFromGrid();
flow.closeComplaintFromGrid();

System.out.println("========== WBOMS CONSUMER SIDE ISSUE FLOW COMPLETED ==========");
System.out.println();


}

}