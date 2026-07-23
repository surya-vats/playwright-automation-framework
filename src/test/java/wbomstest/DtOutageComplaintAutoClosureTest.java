package wbomstest;



import org.testng.annotations.Test;

import wboms.DtOutageComplaintAutoClosurePagee;
import wboms.LoginPage;



public class DtOutageComplaintAutoClosureTest {
	
	@Test(priority = 1, description = "Validate complete DT Outage Auto Complaint Mapping and Auto Closure "
			+ " including DT outage creation, automatic complaint mapping with active outage, DT fault grid validation, "
			+ "complaint analysis process, outage closure, and automatic complaint removal validation after DT outage closure.")
	public void runDtOutageComplaintFlowTest() {

	System.out.println("********** DT OUTAGE AUTO COMPLAINT MAPPING AND AUTO CLOSURE FLOW TEST STARTED **********");

	DtOutageComplaintAutoClosurePagee dt = new DtOutageComplaintAutoClosurePagee();
	System.out.println();
	System.out.println("========== BROWSER LAUNCH AND LOGIN =========="); 
	LoginPage login = new LoginPage();
	login.launchBrowser();
	login.login(); 

	dt.selectProject();  
	System.out.println(); 
	System.out.println("========== BEFORE COMPLAINT CREATION ==========");
	dt.readComplaintAndDtFaultCount();
	dt.createDtOutage();
	dt.verifyDtFaultGridData();
	System.out.println();
	System.out.println("========== AFTER FIRST COMPLAINT AUTO MAPPING ==========");
	dt.openMockServicePage();
	dt.fillComplaintData();
	dt.openWbomsPage();
	dt.selectProject();
	dt.readComplaintAndDtFaultCount();
	dt.verifyDtFaultGridData();
	System.out.println(); 
	System.out.println("========== AFTER SECOND COMPLAINT AUTO MAPPING ==========");
	dt.openMockServicePage();
	dt.fillComplaintData();
	dt.openWbomsPage();
	dt.selectProject();
	dt.readComplaintAndDtFaultCount();
	dt.verifyDtFaultGridData();
	System.out.println();
	System.out.println("========== DT OUTAGE CLOSURE PROCESS ==========");
	dt.closeDtOutage();
	System.out.println();
	System.out.println("========== FINAL DASHBOARD VALIDATION AFTER DT OUTAGE CLOSURE ==========");
	dt.openWbomsPage();
	dt.selectProject();
	dt.readComplaintAndDtFaultCount();

	System.out.println("********** DT OUTAGE AUTO COMPLAINT MAPPING AND AUTO CLOSURE FLOW TEST COMPLETED **********");
	
	  }}
