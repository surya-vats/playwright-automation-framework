package wbomstest;

import org.testng.annotations.Test;

import wboms.DtComplaintUnmappingImpactPage;
import wboms.LoginPage;

public class DtComplaintUnmappingImpactTest {

	@Test(priority=1,
	description="TC-166 Covered - Validate DT complaint unmapping impact by verifying one complaint is successfully unmapped while remaining complaints stay mapped with the same DT outage.")
	public void validateDtComplaintUnmappingImpact() {

		System.out.println();
		System.out.println("********** DT COMPLAINT UNMAPPING IMPACT TEST STARTED **********");

		LoginPage login=new LoginPage();
		login.launchBrowser();
		login.login();

		DtComplaintUnmappingImpactPage dt=new DtComplaintUnmappingImpactPage();

	//	dt.selectProject();
		dt.cleanupExistingOutages();

		dt.createDtOutage();

		dt.createComplaintFromAPI();
		dt.createComplaintFromAPI();
		dt.createComplaintFromAPI();

		dt.verifyGeneratedComplaintsBeforeUnmapping();

		dt.verifyDtFaultGridDataBeforeUnmapping();

		dt.unmapLastComplaintFromDtOutage();

		dt.verifyGeneratedComplaintsAfterUnmapping();

		dt.verifyDtFaultGridDataAfterUnmapping();

		dt.closeDtOutageToMaintainTestIndependence();
		login.closeBrowser();


		System.out.println("********** DT COMPLAINT UNMAPPING IMPACT TEST COMPLETED SUCCESSFULLY **********");
	}
}