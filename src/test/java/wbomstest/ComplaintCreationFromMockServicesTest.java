package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.ComplaintCreationFromMockServicesPage;
 
//import wboms.pages.BaseTest;
//import wboms.pages.ComplaintCreationFromMockServicesPage;
 
public class ComplaintCreationFromMockServicesTest extends BaseTest{
	@Test(priority = 0) 
	public void verifyComplaintsCreatedByMockService() {
		ComplaintCreationFromMockServicesPage ob=new ComplaintCreationFromMockServicesPage(page);
		ob.createComplaintByMockService();
//		page.pause();
	}
	@Test(priority = 1)
	public void verifyCompaintCreatedAndComplaintAnalysis() {
		ComplaintCreationFromMockServicesPage ob=new ComplaintCreationFromMockServicesPage(page);
		ob.complaintAnalysis();
	}
	@Test(priority = 2)
	public void verifyOutageCreatd() {
		ComplaintCreationFromMockServicesPage ob=new ComplaintCreationFromMockServicesPage(page);
		ob.OutageCreation_LT();

	}
	@Test(priority = 3)
	public void verifyComplaintClosure() {
		ComplaintCreationFromMockServicesPage ob=new ComplaintCreationFromMockServicesPage(page);
		ob.faultAnalysisAndCloseFault();
	}
 
}