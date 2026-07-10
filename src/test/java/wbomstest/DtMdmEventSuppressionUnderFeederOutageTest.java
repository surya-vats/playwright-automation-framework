  package wbomstest;
	import org.testng.annotations.Test;
	import wboms.DtMdmEventSuppressionUnderFeederOutagepage;
	import wboms.LoginPage;
	public class DtMdmEventSuppressionUnderFeederOutageTest {
	@Test(priority=123,description="TC-123 Covered - Verify DT MDM Down Event does not create DT outage when 11KV feeder outage is already active on same feeder")
	public void validateDtEventUnderFeederOutageFlow() {
	System.out.println();
	System.out.println("********************************************************");
	System.out.println("TC-123 : DT EVENT UNDER ACTIVE FEEDER OUTAGE FLOW");
	System.out.println("********************************************************");
	LoginPage login=new LoginPage();
	login.launchBrowser();
	DtMdmEventSuppressionUnderFeederOutagepage dtEventFlow=new DtMdmEventSuppressionUnderFeederOutagepage();
	dtEventFlow.createFeederMdmDownEvent();
	login.login();
	dtEventFlow.selectDivisionProject();
	dtEventFlow.verifyElevenKvFaultGridData();
	dtEventFlow.logoutCurrentUser();
	dtEventFlow.createDtMdmDownEvent();
	login.login();
	dtEventFlow.selectDivisionProject();
	dtEventFlow.verifyDtFaultGridData();
	dtEventFlow.closeElevenKvOutageToMaintainTestIndependence();
	System.out.println();
	System.out.println("************************************************");
	System.out.println("TC-123 EXECUTED SUCCESSFULLY");
	System.out.println("FEEDER MDM EVENT : PASS");
	System.out.println("11KV FAULT       : PASS");
	System.out.println("DT MDM EVENT     : PASS");
	System.out.println("DT EVENT SUPPRESS : PASS");
	System.out.println("************************************************");
	System.out.println();
	}
	}


