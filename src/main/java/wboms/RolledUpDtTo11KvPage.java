package wboms;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class RolledUpDtTo11KvPage extends BasePage {
	String createdFaultId="";
	String createdFaultId1="";
	String createdFaultId2="";
	int initial11KvCount;
	int initialDtCount;
	int current11KvCount;
	int currentDtCount;
	String created11KvFaultId="";
	public void selectProject() {

		page.waitForTimeout(3000);
	Locator projectRole=page.locator("text=CCC_CCR_6").last();
	projectRole.scrollIntoViewIfNeeded();

	projectRole.click();
	page.waitForTimeout(3000);
	System.out.println("Project Selected");
	}
	
	
	public void createDtOutage1() {
		System.out.println("-----DT OUTAGE CREATION STARTED-----");
	System.out.println();
	page.locator("#btncap139367").waitFor();	
	page.locator("#btncap139367").click();


		page.waitForSelector("#modalIframe");
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(
				new Locator.WaitForOptions().setTimeout(3000)  
				);
		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
		
		popupFrame.locator("#ctrl137954").waitFor();
		popupFrame.locator("#ctrl137954").selectOption("DT");
		popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
		page.waitForTimeout(3000);
	    popupFrame.locator("#ctrl137953").waitFor();
		popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
		page.waitForTimeout(3000);
		popupFrame.locator("#ctrl137952").waitFor();
		popupFrame.locator("#ctrl137952").selectOption("DHAMATI DTW");
	    popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);
	   
		System.out.println("-----DT OUTAGE CREATED SUCCESSFULLY-----");
	}
	
	public void verify1stDtFaultGridData() {
		page.waitForTimeout(2000);
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening DT Fault Grid");
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(2000);
		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("========== DT FAULT GRID DATA BEFORE MAPPING ==========");
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		createdFaultId1=visibleCells.nth(1).innerText().trim();
		System.out.println("Fault ID : "+createdFaultId1);
		System.out.println("First DT Fault ID Stored : "+createdFaultId1);
		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		
		Assert.assertEquals(faultType,"DT","Fault Type Mismatch");
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		String crewName=visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : "+crewName);
		
		Assert.assertEquals(crewName,"Not Assigned","Crew Already Assigned Before Mapping");
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : "+noOfComplaints);
		
		Assert.assertEquals(noOfComplaints,"0","Complaint Already Mapped With DT Fault");
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		String impactedDt=visibleCells.nth(8).innerText().trim();
		System.out.println("Impacted DT : "+impactedDt);
		Assert.assertEquals(impactedDt,"1","Impacted DT Count Mismatch");
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		System.out.println();
	}
	
	public void createDtOutage2() {
		System.out.println("-----DT OUTAGE CREATION STARTED-----");
	System.out.println();
	page.locator("#btncap139367").waitFor();	
	page.locator("#btncap139367").click();


		page.waitForSelector("#modalIframe");
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(
				new Locator.WaitForOptions().setTimeout(3000)  
				);
		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
		
		popupFrame.locator("#ctrl137954").waitFor();
		popupFrame.locator("#ctrl137954").selectOption("DT");
		popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
		page.waitForTimeout(3000);
	    popupFrame.locator("#ctrl137953").waitFor();
		popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
		page.waitForTimeout(3000);
		popupFrame.locator("#ctrl137952").waitFor();
		popupFrame.locator("#ctrl137952").selectOption("LAMBU BAGAN");
	    popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);
	   
		System.out.println("-----DT OUTAGE CREATED SUCCESSFULLY-----");
	
}
	public void verify2ndDtFaultGridData() {
		page.waitForTimeout(2000);
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening DT Fault Grid");
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(2000);
		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("========== SECOND DT FAULT GRID DATA BEFORE MAPPING ==========");
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		createdFaultId2=visibleCells.nth(1).innerText().trim();
		System.out.println("Fault ID : "+createdFaultId2);
		System.out.println("Second DT Fault ID Stored : "+createdFaultId2);
		Assert.assertNotEquals(createdFaultId1,createdFaultId2,"Both DT Fault IDs Should Be Different");
		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		Assert.assertEquals(faultType,"DT","Fault Type Mismatch");
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		String crewName=visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : "+crewName);
		Assert.assertEquals(crewName,"Not Assigned","Crew Already Assigned Before Mapping");
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : "+noOfComplaints);
		Assert.assertEquals(noOfComplaints,"0","Complaint Already Mapped With DT Fault");
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		String impactedDt=visibleCells.nth(8).innerText().trim();
		System.out.println("Impacted DT : "+impactedDt);
		Assert.assertEquals(impactedDt,"1","Impacted DT Count Mismatch");
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		System.out.println();
	}
	public void switchToDivisionControlRoom() {
		System.out.println("========== SWITCHING TO DIVISION CONTROL ROOM ==========");
		page.locator("#usericon").click();
		page.waitForTimeout(2000);
		page.locator("#btnbak").click();
		page.waitForTimeout(1000);
		page.locator("text=DIV_DCR_1").click();
		page.waitForTimeout(1000);
		System.out.println("DIVISION CONTROL ROOM PROJECT SELECTED");
		}
	public void create11KvOutage() {
		System.out.println();
		System.out.println("========== CREATING 11 KV OUTAGE ==========");
	
	
		page.locator("#btncap139367").waitFor();	
		page.locator("#btncap139367").click();


			page.waitForSelector("#modalIframe");
			FrameLocator popupFrame=page.frameLocator("#modalIframe");
			popupFrame.locator("#ctrl135672").waitFor(
					new Locator.WaitForOptions().setTimeout(3000)  
					);
			popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
			
			popupFrame.locator("#ctrl137954").waitFor();
			popupFrame.locator("#ctrl137954").selectOption("11 KV");
			popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
			page.waitForTimeout(1000);
		    popupFrame.locator("#ctrl137953").waitFor();
			popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
			page.waitForTimeout(2000);
		
		    popupFrame.locator("#ctrl133854").click();
			page.waitForTimeout(2000);
		   
	
		System.out.println("11 KV OUTAGE CREATED SUCCESSFULLY");
		System.out.println();
		}
	public void verify11KvFaultGridDataBeforeRolledUP() {
		page.waitForTimeout(2000);
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11 KV Fault Grid");
		page.locator("div[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(2000);
		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("========== 11 KV FAULT GRID DATA BEFORE MAPPING ==========");
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		created11KvFaultId=visibleCells.nth(1).innerText().trim();
		System.out.println("Fault ID : "+created11KvFaultId);
		System.out.println("11 KV Fault ID Stored : "+created11KvFaultId);
		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		Assert.assertEquals(faultType,"11 KV","Fault Type Mismatch");
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		String crewName=visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : "+crewName);
		Assert.assertEquals(crewName,"Not Assigned","Crew Already Assigned Before Mapping");
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : "+noOfComplaints);
		Assert.assertEquals(noOfComplaints,"0","Complaint Already Mapped With 11 KV Fault");
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		String impactedDt=visibleCells.nth(8).innerText().trim();
		System.out.println("Impacted DT : "+impactedDt);
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		System.out.println();
	}

	
public void selectCccProject() { 
		
		
		
		page.locator("#usericon").click();
		page.waitForTimeout(2000);
		page.locator("#btnbak").click();
		page.waitForTimeout(1000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(3000);
		System.out.println("Project Selected");
		
		
		System.out.println();}

public void rollUp1stDtFaultTo11Kv() {
page.locator("div[id*='btn_132959_3_DT Fault']").waitFor();
page.locator("div[id*='btn_132959_3_DT'][id*='Fault']").click();
page.mouse().wheel(0,1500);
page.waitForTimeout(1000);
Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(createdFaultId1));
targetRow.waitFor();
System.out.println("Opening Fault Analysis For DT Fault ID : "+createdFaultId1);
Locator faultAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
faultAnalysisButton.scrollIntoViewIfNeeded();

faultAnalysisButton.click();
page.waitForTimeout(1000);
FrameLocator popupFrame=page.frameLocator("#modalIframe");
popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(5000));
popupFrame.locator("#ctrl135672").selectOption("Roll Up Outage");
System.out.println("Roll Up Action Selected For DT Fault ID : "+createdFaultId1);
popupFrame.locator("#ctrl133854").click();
}
public void rollUp2ndDtFaultTo11Kv() {
page.locator("div[id*='btn_132959_3_DT Fault']").waitFor();
page.locator("div[id*='btn_132959_3_DT'][id*='Fault']").click();
page.mouse().wheel(0,1500);
page.waitForTimeout(1000);
Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(createdFaultId2));
targetRow.waitFor();
System.out.println("Opening Fault Analysis For DT Fault ID : "+createdFaultId2);
Locator faultAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
faultAnalysisButton.scrollIntoViewIfNeeded();
faultAnalysisButton.click();
page.waitForTimeout(1000);
FrameLocator popupFrame=page.frameLocator("#modalIframe");
popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(5000));
popupFrame.locator("#ctrl135672").selectOption("Roll Up Outage");
System.out.println("Roll Up Action Selected For DT Fault ID : "+createdFaultId2);
popupFrame.locator("#ctrl133854").click();
}
public void verifyDtFaultsRemovedAfterRollUp() {
System.out.println();
System.out.println("========== VERIFYING DT FAULTS REMOVED AFTER ROLL UP ==========");
page.locator("div[id='btn_132959_3_DT Fault']").click();
 
page.mouse().wheel(0,1500);
Locator dtFault1=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(createdFaultId1));
Locator dtFault2=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(createdFaultId2));

boolean fault1Exists=dtFault1.count()>0;
boolean fault2Exists=dtFault2.count()>0;

System.out.println("DT Fault ID 1 : "+createdFaultId1);
System.out.println("DT Fault ID 2 : "+createdFaultId2);

Assert.assertFalse(fault1Exists,"First DT Fault Still Present In DT Grid");
Assert.assertFalse(fault2Exists,"Second DT Fault Still Present In DT Grid");

System.out.println("Both DT Faults Removed Successfully From DT Grid");
System.out.println("DT Faults Successfully Rolled Up Into 11 KV Outage");
System.out.println("========== DT ROLL UP VALIDATION PASSED ==========");
System.out.println();
}

public void close11KvOutageToMaintainTestIndependence() { 
System.out.println();
System.out.println("==========CLOSING 11 KV OUTAGE TO MAINTAIN TEST INDEPENDENCE==========");
page.locator("div[id='btn_132959_2_11KV Fault']").click();
page.waitForTimeout(3000);
Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(created11KvFaultId));
targetRow.waitFor();
System.out.println("Opening Fault Analysis For 11 KV Fault ID : "+createdFaultId);
Locator complaintAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
complaintAnalysisButton.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);
complaintAnalysisButton.click();
page.waitForTimeout(2000);
FrameLocator popupFrame=page.frameLocator("#modalIframe");
popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(10000));
popupFrame.locator("#ctrl135672").selectOption("Close*");
popupFrame.locator("#ctrl145811").waitFor();
popupFrame.locator("#ctrl145811").selectOption("Transformer");
popupFrame.locator("#ctrl133854").click();
page.waitForTimeout(3000);
System.out.println("11 KV Outage Closed Successfully For Fault ID : "+created11KvFaultId);
System.out.println("==========CLOSED 11 KV OUTAGE TO MAINTAIN TEST INDEPENDENCE==========");
}}

