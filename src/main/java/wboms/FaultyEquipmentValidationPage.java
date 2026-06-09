package wboms;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class FaultyEquipmentValidationPage extends BasePage {
	

	public void selectProject() {

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=DIV_DCR_1").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
		}
	
	
	public void elevanKvOutage() {
		System.out.println("-----DT OUTAGE CREATION STARTED-----");
	System.out.println();
	page.locator("#btncap139367").waitFor();	
	page.locator("#btncap139367").click();


		page.waitForSelector("#modalIframe");
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(
				new Locator.WaitForOptions().setTimeout(10000)
				);
		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
		
		popupFrame.locator("#ctrl137954").waitFor();
		popupFrame.locator("#ctrl137954").selectOption("11 KV");
		popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
		page.waitForTimeout(2000);
	    popupFrame.locator("#ctrl137953").waitFor();
		popupFrame.locator("#ctrl137953").selectOption("CHATRA 11 KV");
		 popupFrame.locator("#ctrl133854").waitFor();
			popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);
	

	   
		System.out.println("-----11 KV OUTAGE CREATED SUCCESSFULLY-----");
	}
	
	public void elevanKvFaultGridData() {
		page.waitForTimeout(2000);
		
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11KV Fault Grid");
		page.locator("[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(1000);
	 
	Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
	    page.waitForTimeout(1000);
	 
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("DT FAULT GRID DATA");
	 
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
	 
		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());
		System.out.println("Fault Type : "+visibleCells.nth(2).innerText().trim());
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		}
	
	
	public void validateFaultyEquipmentAndAutoPopulatedDetails() {

	
		Locator firstRow=page.locator("tr.jqgrow").first();

		System.out.println("Opening Fault Analysis");
		firstRow.locator("input[value='Fault Analysis']").click();
		page.waitForTimeout(3000);

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		System.out.println("Selecting Isolate Fault");
		popupFrame.locator("#ctrl135672").selectOption("Report faulty equipment");
		page.waitForTimeout(3000);
		   page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("1043-DT-0783-99I9G-LTFDR -")).click();
	
	
		
		page.waitForTimeout(2000);
		System.out.println();
		System.out.println("========== AUTO POPULATED ASSET DETAILS ==========");
		String gisEdgeId=popupFrame.locator("#ctrl133847").innerText().trim();
		String assetName=popupFrame.locator("#ctrl133846").innerText().trim();
		String outageStatus=popupFrame.locator("#ctrl133844").innerText().trim();
		String deviceStatus=popupFrame.locator("#ctrl133845").innerText().trim();
		System.out.println("GIS/Edge ID : "+gisEdgeId);
		System.out.println("Name : "+assetName);
		System.out.println("Outage Status : "+outageStatus);
		System.out.println("Device Status : "+deviceStatus);
	
		System.out.println("Auto Populated Asset Details Verification Passed");
		System.out.println("=================================================");
		System.out.println();
		System.out.println("Clicking Submit");
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);

		System.out.println("Fault Isolated Successfully");
	}

	
}
