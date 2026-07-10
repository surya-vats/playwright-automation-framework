package wboms;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class IsolateFaultOptionPage extends BasePage{
	
	String created11KvFaultId="";
	String createdDtFaultIdOne="";
	public void selectDivisionControlRoom() {
		System.out.println("========== SWITCHING TO DIVISION CONTROL ROOM ==========");
		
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
	public void verifyLatestFaultFromGrid() {
		page.waitForTimeout(2000);
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11 KV Fault Grid");
		page.locator("div[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(2000);
		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
	
		System.out.println("========== 11 KV FAULT GRID DATA BEFORE MAPPING ==========");
		Locator targetRow=page.locator("tr.jqgrow").filter(
				new Locator.FilterOptions().setHasText("MADHUSUDAN KATHI 11 KV")).first();

				targetRow.waitFor();
		Locator visibleCells=targetRow.locator("td:not([style*='display:none'])");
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
	public void isolateDtFrom11Kv() { 
		System.out.println();
		System.out.println("==========ISOLATE DT FROM 11 KV OUTAGE ==========");
	
		Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(created11KvFaultId));
		targetRow.waitFor();
		System.out.println("Opening Fault Analysis For 11 KV Fault ID : "+created11KvFaultId);
		Locator faultAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
	
		faultAnalysisButton.click();
		page.waitForTimeout(2000);
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(5000));
		popupFrame.locator("#ctrl135672").selectOption("Isolate Fault");
		popupFrame.locator("#btncap139804").scrollIntoViewIfNeeded();
		
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(3000);
    Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
		map.hover();
	
		page.waitForTimeout(2000);
	
		System.out.println("GIS Map Zoomed Successfully");

		Locator dtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("972-DT-0787-99I6H-BADE KHANTURA"));
		dtAsset.scrollIntoViewIfNeeded();
		System.out.println("DT Asset Visible On Map");
		dtAsset.click();
		page.waitForTimeout(2000);
		System.out.println("DT Asset Selected Successfully");
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
	
		popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);

		System.out.println("==========ISOLATE DT FROM 11 KV OUTAGE SUCCESSFULLY  ==========");
		System.out.println();
		}


	public void verifyDtFaultAfterIsolation() {
	
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening DT Fault Grid");
	
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(2000);
		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		System.out.println("========== VERIFY DT FAULT AFTER ISOLATION ==========");
		Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText("MADHUSUDAN KATHI 11 KV")).first();
		targetRow.waitFor();
		Locator visibleCells=targetRow.locator("td:not([style*='display:none'])");
		String areaFeeder=visibleCells.nth(0).innerText().trim();
		System.out.println("Area/Feeder : "+areaFeeder);
		Assert.assertEquals(areaFeeder,"MADHUSUDAN KATHI 11 KV","Area/Feeder Mismatch");
		createdDtFaultIdOne=visibleCells.nth(1).innerText().trim();
		System.out.println("DT Fault ID : "+createdDtFaultIdOne);
		Assert.assertTrue(Integer.parseInt(createdDtFaultIdOne)>Integer.parseInt(created11KvFaultId),"New DT Fault Not Created");
		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		Assert.assertEquals(faultType,"DT","Fault Type is not DT");
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		String feederCode=visibleCells.nth(9).innerText().trim();
		System.out.println("DT/Feeder Code : "+feederCode);
		
		Assert.assertTrue(feederCode.contains("99I6H"),"DT Code Mismatch");
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		page.waitForTimeout(5000);
	}
	public void switchToRole() {
		
		page.locator("#usericon").click();
		page.locator("#btnbak").click();
		
	}
	public void selectControlRoom() {
	
		page.locator("text=CCC_CCR_6").click();
		page.waitForTimeout(1000);
	
	}
	
	public void closeDtOutageToMaintainTestIndependence() {
		System.out.println();
		System.out.println("========== CLOSING DT OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");

		page.locator("#ctrl139254").click();
		System.out.println(">>Opening DT Fault Grid");
	
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(2000);
		
		Locator targetRow=page.locator("tr.jqgrow").filter(
				new Locator.FilterOptions().setHasText(createdDtFaultIdOne));

		targetRow.waitFor();

		System.out.println("Opening Fault Analysis For DT Fault ID : "+createdDtFaultIdOne);

		Locator faultAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		faultAnalysisButton.click();

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(10000));
		popupFrame.locator("#ctrl135672").selectOption("Close*");

		popupFrame.locator("#ctrl145811").waitFor();
		popupFrame.locator("#ctrl145811").selectOption("Transformer");

		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);

		System.out.println("DT Outage Closed Successfully");
		System.out.println("Closed DT Fault ID : "+createdDtFaultIdOne);
		System.out.println("========== DT OUTAGE CLOSED TO MAINTAIN TEST INDEPENDENCE ==========");
	}
	
	
	
	public void close11KvOutageToMaintainTestIndependence() {
		System.out.println();
		System.out.println("========== CLOSING 11 KV OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");
		page.waitForTimeout(2000);
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11 KV Fault Grid");
		page.locator("div[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(2000);
		Locator targetRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(created11KvFaultId));
		targetRow.waitFor();
		System.out.println("Opening Fault Analysis For 11 KV Fault ID : "+created11KvFaultId);
		Locator faultAnalysisButton=targetRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		faultAnalysisButton.click();
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(10000));
		popupFrame.locator("#ctrl135672").selectOption("Close*");
		popupFrame.locator("#ctrl145811").waitFor();
		popupFrame.locator("#ctrl145811").selectOption("Transformer");
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);
		System.out.println("11 KV Outage Closed Successfully");
		System.out.println("Closed 11 KV Fault ID : "+created11KvFaultId);
		System.out.println("========== 11 KV OUTAGE CLOSED TO MAINTAIN TEST INDEPENDENCE ==========");
	}
}

	
	


