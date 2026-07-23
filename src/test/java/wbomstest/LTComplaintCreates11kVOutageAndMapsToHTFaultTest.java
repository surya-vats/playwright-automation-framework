package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.LTComplaintCreates11kVOutageAndMapsToHTFaultPage;
 

public class LTComplaintCreates11kVOutageAndMapsToHTFaultTest extends BaseTest {

	@Test(priority = 0, description = "TC-135")

	//there must not exist any chatra feeder

	public void VerifyHTComplaintAutoAllocatedToHTvanCloseConsumerFaultTest() throws InterruptedException {

		LTComplaintCreates11kVOutageAndMapsToHTFaultPage HT_Complaint=new LTComplaintCreates11kVOutageAndMapsToHTFaultPage(page);

	System.out.println("LT Complaint creation");

		HT_Complaint.createComplaintAPI();//feedr is : CHARGHAT_LABONGOLA 11 KV

		System.out.println("Role change to Division role");

		HT_Complaint.roleChangetoDivisionControlRoom();//so that to redirect 11kv fault screen

		System.out.println("11kv outage creation");

		HT_Complaint.Create11kv_outage();//to create 11kv fault	

		System.out.println("Role chnage to CCC");

		HT_Complaint.loginWithCCCRole();
 
		System.out.println("LT Complaint Transfer_to HT_Team");

		HT_Complaint.LTcomplaintTransferToHTteambyCCC();

//		HT_Complaint.validationbyFaultID();
 
	}
 
}

 