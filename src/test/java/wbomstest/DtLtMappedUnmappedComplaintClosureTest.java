package wbomstest;

import org.testng.annotations.Test;

import wboms.DtLtMappedUnmappedComplaintClosurePage;
import wboms.LoginPage;

public class DtLtMappedUnmappedComplaintClosureTest {

@Test(priority=1,description="TC-169 Covered - Validate DT complaint unmapping, LT outage mapping and independent DT and LT outage closure workflow.")
public void validateDtLtComplaintClosureImpactFlow() {

	System.out.println();
	System.out.println("********** DT LT COMPLAINT CLOSURE IMPACT TEST STARTED **********");

	LoginPage login=new LoginPage();
	login.launchBrowser();
	login.login();

	DtLtMappedUnmappedComplaintClosurePage flow=new DtLtMappedUnmappedComplaintClosurePage();

	flow.selectProject();

	flow.createDtOutage();

	flow.createComplaintFromAPI();
	flow.createComplaintFromAPI();
	flow.createComplaintFromAPI();

	flow.verifyGeneratedComplaintsBeforeUnmapping();

	flow.verifyDtFaultGridDataBeforeUnmapping();

	flow.unmapLastComplaintFromDtOutage();

	flow.verifyDtFaultGridDataAfterUnmapping();

	flow.verifyGeneratedComplaintsAfterUnmapping();

	flow.createLtOutageForUnmappedComplaint();

	flow.verifyUnmappedComplaintMappedWithLtOutage();

	flow.closeDtOutageToMaintainTestIndependence();

	flow.closeLtOutageToMaintainTestIndependence();

	login.closeBrowser();

	System.out.println();
	System.out.println("********** DT LT COMPLAINT CLOSURE IMPACT TEST COMPLETED **********");
	System.out.println();
}
}