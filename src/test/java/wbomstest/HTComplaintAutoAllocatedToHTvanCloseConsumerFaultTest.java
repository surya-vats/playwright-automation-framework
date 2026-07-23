package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.HTComplaintAutoAllocatedToHTvanCloseConsumerFaultPage;
 

 
public class HTComplaintAutoAllocatedToHTvanCloseConsumerFaultTest extends BaseTest{

	@Test(priority = 0, description = "TC-127")

	public void VerifyHTComplaintAutoAllocatedToHTvanCloseConsumerFaultTest() throws InterruptedException {

		HTComplaintAutoAllocatedToHTvanCloseConsumerFaultPage HT_Complaint=new HTComplaintAutoAllocatedToHTvanCloseConsumerFaultPage(page);


		HT_Complaint.createComplaintAPI();//feedr is : CHARGHAT_LABONGOLA 11 KV

		HT_Complaint.roleChangetoDivisionControlRoom();

		HT_Complaint.verify_AllComplint_GridData();

		HT_Complaint.HT_van_Assignment();

		HT_Complaint.CloseComplaintByConsumerSideIssue();

		HT_Complaint.verify_AllComplint_GridData2();

//		HT_Complaint.test();

	}

}

//FeederMdmDownUpHtCrewOutageWorkflowTest
 