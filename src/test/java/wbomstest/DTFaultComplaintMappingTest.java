package wbomstest;

import org.testng.annotations.Test;

import wboms.DTFaultManualComplaintMappingPage;
import wboms.LoginPage;

public class DTFaultComplaintMappingTest {


	@Test(priority = 1, description = "TC-48 Covered - Verify complaint is successfully mapped with DT fault "
			+ "using Map Complaints functionality")
	
	public void verifyDTManualComplaintMapping() {
	
	LoginPage login = new LoginPage();
	login.launchBrowser();
	login.login(); 


DTFaultManualComplaintMappingPage mapping = new DTFaultManualComplaintMappingPage();

mapping.createComplaintFromAPI();
mapping.selectProject();
mapping.verifyLatestComplaintFromGrid();
mapping.createDtOutage();
mapping.verifyDtFaultGridData();
mapping.mapComplaintsWithFault();
mapping.verifyLatestComplaintFromGrid();
mapping.verifyDtFaultGridData();
mapping.closeDtOutageToMaintainTestIndependence();


}}