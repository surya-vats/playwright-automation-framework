package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Page;
 

 
public class LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Test extends BaseTest{

	@Test(priority = 0,description = "TC-115")

	public void LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC() throws InterruptedException {

		LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Page Complaint_Transfer=new LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Page(page);

		Complaint_Transfer.createComplaintAPI();

		Complaint_Transfer.roleChangetoCCCRole();

		Complaint_Transfer.allocateCrew_LT_van();

		Complaint_Transfer.verify_AllComplint_GridData();

		Complaint_Transfer.creatDT_Outage();
 
	

	}
 
}

 