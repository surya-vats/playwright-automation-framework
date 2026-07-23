package wbomstest;


import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.crewAssignmentAndChangeCrew_HT_Complaint_Page;
 

 
public class crewAssignmentAndChangeCrew_HT_Complaint_Test extends BaseTest {

	@Test(priority = 0,description = "TC_18, there should not be any existign complaint of Fault on PATUA feedder")

	public void VerfyDToutageRolledUp_to_11KVoutage() throws InterruptedException {

		crewAssignmentAndChangeCrew_HT_Complaint_Page HT_crewChange=new crewAssignmentAndChangeCrew_HT_Complaint_Page(page);

//		HT_crewChange.feederMDMDown();//it will wait for 3 mins for mdm service

		HT_crewChange.createComplaintAPI();

		HT_crewChange.loginWithDivisionControlRoomRole();

		HT_crewChange.verifyLatestComplaintFromGrid();

		HT_crewChange.assignHTCrew1ToComplaint();

		HT_crewChange.assignHTCrew2ToComplaint();

//		HT_crewChange.loginHT_van();//login_HT_Van

//		HT_crewChange.complaintAnalysis_HT();//login_HT_Van

		page.pause();

//		HT_crewChange.changeCrewToComplaint();



//		HT_crewChange.roleChangetoDivisionControlRoom();

//		HT_crewChange.verify_11KVFaultGridData();		

//		HT_crewChange.HT_van_Assignment();		

//		HT_crewChange.verify_11KVFaultGridData();	

////		page.pause();

//		HT_crewChange.CloseFaultbyHT_van();	

//		HT_crewChange.roleChangetoDivisionControlRoom();	

////		page.pause();

//		HT_crewChange.verify11kv_OutageCount();	

//		page.pause();

	}

}

 