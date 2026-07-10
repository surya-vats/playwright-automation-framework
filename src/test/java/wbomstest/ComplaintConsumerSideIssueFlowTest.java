package wbomstest;

	import org.testng.annotations.Test;

import wboms.ComplaintConsumerSideIssueFlowPage;
import wboms.LoginPage;

	public class ComplaintConsumerSideIssueFlowTest {

		@Test(priority=1,description="Verify Complaint Creation And Consumer Side Issue Flow Using API With Negative And Positive Validation Scenario")
		public void verifyComplaintCreationAndConsumerSideIssueFlow() {
			System.out.println();


	LoginPage login = new LoginPage();
	login.launchBrowser();
	login.login();
	

	System.out.println("********** WBOMS CONSUMER SIDE ISSUE FLOW STARTED **********");


ComplaintConsumerSideIssueFlowPage flow=new ComplaintConsumerSideIssueFlowPage();

flow.createComplaintFromAPI();
flow.selectProject(); 
flow.verifyLatestComplaintFromGrid();
flow.closeComplaintFromGrid();
login.closeBrowser();



System.out.println("********** WBOMS CONSUMER SIDE ISSUE FLOW COMPLETED **********");
System.out.println();





	}
	}

