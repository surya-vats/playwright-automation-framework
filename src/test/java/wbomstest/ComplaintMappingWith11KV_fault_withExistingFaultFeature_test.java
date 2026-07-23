package wbomstest;


import org.testng.annotations.Test;
 
import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import wboms.BaseTest;
import wboms.complaintMappingWith11KV_fault_withExistingFaultFeature_page;

 
public class ComplaintMappingWith11KV_fault_withExistingFaultFeature_test extends BaseTest{

	//pre requisotes: close all 11kv fault on chatra feeder

	@Test(priority = 0)

	public void verifyComplaintsCreated11KV() throws InterruptedException {

		complaintMappingWith11KV_fault_withExistingFaultFeature_page HT_Complaint=new complaintMappingWith11KV_fault_withExistingFaultFeature_page(page);

		HT_Complaint.createComplaintAPI();

		System.out.println("15...............");


//		page.pause();
 
			   page.getByText("DIV_DCR_1[ Division Control").click();
 
		HT_Complaint.verify_AllComplint_HTGridData();

		System.out.println("15...............");

//		page.pause();

	}

	@Test(priority = 1)

	public void verifyOutageCreated11KV() throws InterruptedException {

		complaintMappingWith11KV_fault_withExistingFaultFeature_page HT_Complaint=new complaintMappingWith11KV_fault_withExistingFaultFeature_page(page);

		HT_Complaint.createComplaintAPI();

		System.out.println("22...............");

		HT_Complaint.verify_AllComplint_HTGridData();

		System.out.println("24...............");

		HT_Complaint.create11kvfault();

		System.out.println("26...............");

		HT_Complaint.verify_11KVFaultGridData();

		System.out.println("28...............");

//		page.pause();

	}

	@Test(priority = 2)

	public void verifymapExistingFaultWithexistingFaultfeature() throws InterruptedException {

		complaintMappingWith11KV_fault_withExistingFaultFeature_page HT_Complaint=new complaintMappingWith11KV_fault_withExistingFaultFeature_page(page);

		HT_Complaint.roleChangetoDivisionControlRoom();

		HT_Complaint.mapSingleComplaintWithExistingFault();

		System.out.println("40...............");

		HT_Complaint.verify_AllComplint_HTGridData();

//		HT_Complaint.verify_AllComplint_HTGridData();

//		System.out.println("24...............");

//		HT_Complaint.create11kvfault();

//		System.out.println("26...............");

//		HT_Complaint.verify_11KVFaultGridData();

//		System.out.println("28...............");

//		page.pause();

	}

}

 