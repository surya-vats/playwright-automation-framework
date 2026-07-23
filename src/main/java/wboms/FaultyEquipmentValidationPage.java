package wboms;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class FaultyEquipmentValidationPage extends BasePage {
	private String created11KvFaultId;
	private int faultyEquipmentBefore;
	public void selectProject() {

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=DIV_DCR_1").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
		}
	
	
	public void elevanKvOutage() {
		System.out.println("-----11 KV OUTAGE CREATION STARTED-----");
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
		popupFrame.locator("#ctrl137953").selectOption("SOLUA 11 KV");
		 popupFrame.locator("#ctrl133854").waitFor();
			popupFrame.locator("#ctrl133854").click(); 
		page.waitForTimeout(1000);
	

	   
		System.out.println("-----11 KV OUTAGE CREATED SUCCESSFULLY-----");
	}
	
	public void verify11KvFaultGridDataBeforeFaultyEquipmentReporting() {		

		System.out.println();
		System.out.println("========== 11KV FAULT GRID DATA ==========");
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
		created11KvFaultId = visibleCells.nth(1).innerText().trim();
		System.out.println("Fault ID : " + created11KvFaultId);
		System.out.println("Fault Type : "+visibleCells.nth(2).innerText().trim());
		faultyEquipmentBefore=Integer.parseInt(visibleCells.nth(3).innerText().trim());

		System.out.println("Faulty Equipment : "+faultyEquipmentBefore);

		Assert.assertEquals(faultyEquipmentBefore,0,
				"Faulty Equipment Count Should Be 0 Before Reporting");
		System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		
		System.out.println("========== 11KV FAULT GRID VERIFICATION COMPLETED==========");
	
		System.out.println();
		}
	
	
	public void validateFaultyEquipmentAndAutoPopulatedDetails() {
		System.out.println();
		System.out.println("===== OPENING FAULT ANALYSIS FOR MULTIPLE EQUIPMENT MARKING =====");
		Locator firstRow=page.locator("tr.jqgrow").first();
		firstRow.locator("input[value='Fault Analysis']").click();
		page.waitForTimeout(3000);
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		System.out.println("Report faulty equipment");
		popupFrame.locator("#ctrl135672").selectOption("Report faulty equipment");
		page.waitForTimeout(2000);
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(3000);
		Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
		map.hover();
		page.waitForTimeout(2000);
		System.out.println("GIS Map Zoomed Successfully");
		Locator firstDtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("899-DT-078D-99I34-LTFDR - DTR of CHATRA SOUTH"));
		firstDtAsset.scrollIntoViewIfNeeded();
		System.out.println("First DT Asset Visible On Map");
		firstDtAsset.click();
		page.waitForTimeout(2000);
		System.out.println("First DT Asset Selected Successfully");
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(2000);
		System.out.println("==== FIRST DT AUTO POPULATED ASSET DETAILS ====");
		popupFrame.locator("#ctrl133847").scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);
		String firstGisEdgeId=popupFrame.locator("#ctrl133847").innerText().trim();
		String firstAssetName=popupFrame.locator("#ctrl133846").innerText().trim();
		String firstOutageStatus=popupFrame.locator("#ctrl133844").innerText().trim();
		String firstDeviceStatus=popupFrame.locator("#ctrl133845").innerText().trim();
		System.out.println("GIS/Edge ID : "+firstGisEdgeId);
		System.out.println("Name : "+firstAssetName);
		System.out.println("Outage Status : "+firstOutageStatus);
		System.out.println("Device Status : "+firstDeviceStatus);
		Assert.assertTrue(firstOutageStatus.toLowerCase().contains("down"),"First DT Outage Status Is Not Down");
		Assert.assertTrue(firstDeviceStatus.toLowerCase().contains("de-energize"),
				"First DT Device Status Is Not De-energize");
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);
		System.out.println("First DT Faulty Equipment Marked Successfully");
		
	}	
	public void reportSecondFaultyEquipment() {
		System.out.println();
		System.out.println("===== REOPENING FAULT ANALYSIS FOR SECOND DT =====");

		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11KV Fault Grid");

		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(1000);

		Locator gridWrapper = page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		page.waitForTimeout(1000);

		page.locator("tr.jqgrow").first().waitFor();

		Locator firstRow = page.locator("tr.jqgrow").first();
		firstRow.locator("input[value='Fault Analysis']").click();
		page.waitForTimeout(3000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		System.out.println("Report Faulty Equipment");
		popupFrame.locator("#ctrl135672").waitFor();
		popupFrame.locator("#ctrl135672").selectOption("Report faulty equipment");

		page.waitForTimeout(2000);

	
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(3000);
		Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
		map.hover();
		page.waitForTimeout(2000);
		Locator secondDtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("906-DT-078D-99I3C-LTFDR - DTR of NEAR MATH"));
		secondDtAsset.scrollIntoViewIfNeeded();
		System.out.println("Second DT Asset Visible On Map");
		secondDtAsset.click();
		page.waitForTimeout(2000);
		System.out.println("Second DT Asset Selected Successfully");
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(2000);
		System.out.println("==== SECOND DT AUTO POPULATED ASSET DETAILS ====");
		popupFrame.locator("#ctrl133847").scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);
		String secondGisEdgeId=popupFrame.locator("#ctrl133847").innerText().trim();
		String secondAssetName=popupFrame.locator("#ctrl133846").innerText().trim();
		String secondOutageStatus=popupFrame.locator("#ctrl133844").innerText().trim();
		String secondDeviceStatus=popupFrame.locator("#ctrl133845").innerText().trim();
		System.out.println("GIS/Edge ID : "+secondGisEdgeId);
		System.out.println("Name : "+secondAssetName);
		System.out.println("Outage Status : "+secondOutageStatus);
		System.out.println("Device Status : "+secondDeviceStatus);
		Assert.assertTrue(secondOutageStatus.toLowerCase().contains("down"),"Second DT Outage Status Is Not Down");
		Assert.assertTrue(secondDeviceStatus.toLowerCase().contains("de-energize"),
				"Second DT Device Status Is Not De-energize");	
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(3000);
		System.out.println("Second DT Faulty Equipment Marked Successfully");
		System.out.println("Both DT Assets Are Down And De-energized Under 11KV Outage");
		System.out.println("======== MULTIPLE FAULTY EQUIPMENT VALIDATION COMPLETED ========");
		System.out.println();
	}
	public void verify11KvFaultGridDataAfterFaultyEquipmentReporting() {

		System.out.println();
		System.out.println("========== VERIFYING 11KV FAULT GRID AFTER FAULTY EQUIPMENT REPORTING ==========");

		page.waitForTimeout(2000);

		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11KV Fault Grid");
		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(2000);

		Locator faultRow=page.locator("tr.jqgrow")
				.filter(new Locator.FilterOptions().setHasText(created11KvFaultId));

		faultRow.waitFor();

		Locator visibleCells=faultRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());
		System.out.println("Fault Type : "+visibleCells.nth(2).innerText().trim());

		int faultyEquipmentAfter=Integer.parseInt(visibleCells.nth(3).innerText().trim());

		System.out.println("Faulty Equipment Before : "+faultyEquipmentBefore);
		System.out.println("Faulty Equipment After : "+faultyEquipmentAfter);

		Assert.assertEquals(faultyEquipmentAfter,2,
				"Faulty Equipment Count Should Be 2 After Reporting");

		System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());

		System.out.println("Verified : Two Faulty Equipments Reported Successfully");
		System.out.println("========== 11KV FAULT GRID VERIFIED AFTER FAULTY EQUIPMENT REPORTING ==========");
		System.out.println();
	}


	public void verifySequenceOfEvent() {

		System.out.println();
		System.out.println("========== VERIFYING SEQUENCE OF EVENT ==========");

		page.locator("#ctrl139254").click();
		page.waitForTimeout(1000);

		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(2000);

		Locator faultRow=page.locator("tr.jqgrow")
				.filter(new Locator.FilterOptions().setHasText(created11KvFaultId));

		faultRow.waitFor();

		System.out.println("Opening Fault Analysis For Fault ID : "+created11KvFaultId);

		Locator faultAnalysisButton=faultRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
		faultAnalysisButton.click();

		
		page.locator("#modalIframe").waitFor();
		page.waitForTimeout(3000);
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		System.out.println();
		System.out.println("========== VERIFYING SEQUENCE OF EVENT ==========");
		Locator sequenceHeader=popupFrame.locator("li.list-group-item.outer-ul").nth(1);
		sequenceHeader.waitFor();
		sequenceHeader.click();
		page.waitForTimeout(2000);
		Locator events=popupFrame.locator("ul.collapse.show li.liactive span[id^='ctrl']:visible");

		Assert.assertTrue(events.count()>0,"No Sequence Of Event Found");

		System.out.println("Total Events : "+events.count());

		boolean outageCreated=false;
		boolean faultyEquipmentReported=false;

		for(int i=0;i<events.count();i++){

			String event=events.nth(i).innerText().trim();

			System.out.println(event);

			if(event.contains("OUTAGE CREATED")){
				outageCreated=true;
			}

			if(event.contains("FAULTY EQUIPMENT REPORTED")){
				faultyEquipmentReported=true;
			}
		}

		Assert.assertTrue(outageCreated,"OUTAGE CREATED event not found");
		Assert.assertTrue(faultyEquipmentReported,"FAULTY EQUIPMENT REPORTED event not found");

		System.out.println("========== SEQUENCE OF EVENT VERIFIED ==========");
		System.out.println();
		}

	
	
	
	public void closeOutageToMaintainTestIndependence() {
		System.out.println();
		System.out.println("==========CLOSING  OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
		
	page.waitForTimeout(2000);
		
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11KV Fault Grid");
		page.locator("[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(1000);
		
		
		Locator latestRow=page.locator("tr.jqgrow").first();
		Locator complaintAnalysisButton=latestRow.locator("input[value='Fault Analysis']");
		complaintAnalysisButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		System.out.println("Opening Complaint Analysis");
		complaintAnalysisButton.click();
		page.waitForTimeout(5000);
		
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(
				new Locator.WaitForOptions().setTimeout(10000)
				);
		popupFrame.locator("#ctrl135672").selectOption("Close*");
		
		popupFrame.locator("#ctrl145811").waitFor();
		popupFrame.locator("#ctrl145811").selectOption("Transformer");
		popupFrame.locator("#ctrl133854").click();
	
		System.out.println(" Outage Closed Successfully");
		
		System.out.println("==========CLOSED 11 OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
		System.out.println();}

	
}
