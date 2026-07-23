package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsPage;
 



 
public class FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsTest extends BaseTest{

	@Test(priority = 0,description = "TC-124")

	public void FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignment() throws InterruptedException {

//		pre-requisites: there must not be 1111kv fault for the PATUA feeder in GOBARDANGA

		FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsPage Complaint_Transfer=new FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsPage(page);

//		page.pause(); 

		Complaint_Transfer.feederMDMDown();//it will wait for 3 mins for mdm service

		Complaint_Transfer.createComplaintAPI();

		Complaint_Transfer.createComplaintAPI();

		Complaint_Transfer.roleChangetoDivisionControlRoom();

		Complaint_Transfer.verify_11KVFaultGridData();		

		Complaint_Transfer.HT_van_Assignment();		

		Complaint_Transfer.verify_11KVFaultGridData();	

//		page.pause();

		Complaint_Transfer.CloseFaultbyHT_van();	

		Complaint_Transfer.roleChangetoDivisionControlRoom();	

//		page.pause();

		Complaint_Transfer.verify11kv_OutageCount();	

//		page.pause();


	}
 
}

 