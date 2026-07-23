package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.FeederMDMDownEventOutageManagementPage;
 

 
public class FeederMDMDownEventOutageManagementTest extends BaseTest {

	//prerequisites: close all chatra 11kv outage and DT outtage too

	@Test(priority = 0,description = "TC-125")

	public void VerfyDToutageRolledUp_to_11KVoutage() throws InterruptedException {

		FeederMDMDownEventOutageManagementPage obj=new FeederMDMDownEventOutageManagementPage(page);

		System.out.println("login CCC role");

		obj.loginWithCCCRole();
 
		System.out.println("create DT outage");

		obj.CreateDT_outage("DT","GOBARDANGA", "CHATRA 11 KV","MATH, PAPILA");
 
		System.out.println("Create complaint");

		obj.createComplaintAPI();
 
		System.out.println("Feeder MDM Down");

		obj.feederMDMDown();

		obj.loginToWB();

		obj.roleChangetoDivisionControlRoom2();

		page.pause();

		obj.HT_van_AssignmentOnFault();

		page.pause();

	}

}

 