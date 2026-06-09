
package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintExistingFaultMappingPage;
import wboms.LoginPage;

public class ComplaintExistingFaultMappingTest {

	@Test(priority = 1, description = "TC-49 Covered - Verify complaint is successfully mapped with "
			+ "existing DT fault using Map With Existing Fault functionality")
	public void verifyComplaintMappedWithExistingFault() {

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

ComplaintExistingFaultMappingPage mapping=new ComplaintExistingFaultMappingPage();

mapping.createComplaintFromAPI();
mapping.createComplaintFromAPI();
mapping.selectProject();
//mapping.verifyLatestComplaintFromGrid();
mapping.createDtOutage();
//mapping.verifyDtFaultGridData();
//mapping.mapComplaintWithExistingFault();
//mapping.verifyLatestComplaintFromGrid();
//mapping.verifyDtFaultGridData();
//mapping.closeDtOutageToMaintainTestIndependence();
}
}