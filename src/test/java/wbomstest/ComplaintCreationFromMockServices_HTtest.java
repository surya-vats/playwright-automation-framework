package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.ComplaintCreationFromMockServices_HTpage;
 

 
public class ComplaintCreationFromMockServices_HTtest extends BaseTest{

	@Test(priority = 0)

	public void verifyComplaintsCreated() throws InterruptedException {

		ComplaintCreationFromMockServices_HTpage HT_Complaint=new ComplaintCreationFromMockServices_HTpage(page);

//		HT_Complaint.createComplaintByMockService();

		HT_Complaint.createComplaintAPI();

		page.pause();

		HT_Complaint.readCountof11KVFault();

		HT_Complaint.readCountOf_AllComplaints();

//		page.pause();

	}
 
	@Test(priority = 1)

	public void verifyHTComplaintClosure() throws InterruptedException {

		ComplaintCreationFromMockServices_HTpage HT_Complaint=new ComplaintCreationFromMockServices_HTpage(page);

		HT_Complaint.ComplaintClosure_HT();

		HT_Complaint.readCountof11KVFault();

		HT_Complaint.readCountOf_AllComplaints();

//		page.pause();


	}

	@Test(priority = 2)

	public void verify11KVOutageCreation() throws InterruptedException {

		ComplaintCreationFromMockServices_HTpage HT_Complaint=new ComplaintCreationFromMockServices_HTpage(page);

		HT_Complaint.complaintAnalysis_HT();

		HT_Complaint.OutageCreation_HT();
 
		HT_Complaint.readCountof11KVFault();

		HT_Complaint.readCountOf_AllComplaints();

//		page.pause();

	}

	@Test(priority = 3)

	public void verify11KVOutageClosure() throws InterruptedException {

		ComplaintCreationFromMockServices_HTpage HT_Complaint=new ComplaintCreationFromMockServices_HTpage(page);

		HT_Complaint.OutageClosure_HT();

		HT_Complaint.readCountof11KVFault();

		HT_Complaint.readCountOf_AllComplaints();

	}

//	@Test(priority = 4)

	public void verifyLT_backDateClosureByCCC() throws InterruptedException {

		ComplaintCreationFromMockServices_HTpage HT_Complaint=new ComplaintCreationFromMockServices_HTpage(page);

		HT_Complaint.OutageClosure_HT();

		HT_Complaint.readCountof11KVFault();

		HT_Complaint.readCountOf_AllComplaints();

	}

}

 