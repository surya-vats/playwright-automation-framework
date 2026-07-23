package wbomstest;

import org.testng.annotations.Test;

import wboms.LoginPage;
import wboms.NetworkElementLabelPage;

public class NetworkElementLabelTest {

	@Test(priority=1,
	description="TC-172 Covered - Verify Display Network Label functionality for Pole, DT and Edge on 11KV outage and close the outage successfully.")
	public void verifyNetworkElementLabels() {

		System.out.println();
		System.out.println("********** NETWORK ELEMENT LABEL TEST STARTED **********");

		LoginPage login=new LoginPage();
		login.launchBrowser();
		login.login();

		NetworkElementLabelPage networkLabel=new NetworkElementLabelPage();

		networkLabel.selectProject();
	networkLabel.create11KvOutage();
	networkLabel.createComplaintFromAPI();
		networkLabel.verifyNetworkElementLabelsAndClose11KvOutage();

		System.out.println();
		System.out.println("********** NETWORK ELEMENT LABEL TEST COMPLETED **********");
		System.out.println();
	}
}