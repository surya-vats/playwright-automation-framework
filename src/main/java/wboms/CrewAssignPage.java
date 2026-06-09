package wboms;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;

public class CrewAssignPage extends BasePage {
	
	
	public void createComplaintFromMockService() {
		System.out.println();
		System.out.println("========== COMPLAINT FLOW STARTED ==========");
		//page.navigate("http://65.0.24.184/WBOMS/MockServices");
		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("Mock Service Opened");

		page.locator("#serviceSelect").selectOption("CRM Complaint");
		System.out.println("CRM Complaint Selected");
		page.locator("[name='Consumer_ID']").fill("106692718");
		page.locator("[name='Consumer_Name']").fill("ankit mehta");
		page.locator("[name='Mobile_Number']").fill("9992233321");
		page.locator("[name='DT_ID']").fill("99I2P");
		page.locator("[name='Feeder_ID']").fill("0783");
		page.locator("[name='Remarks']").fill("testing");
		page.locator("[name='Landmark']").fill("near hisar");
		page.locator("[name='CRM_ID']").fill("CRM101");
		page.locator("[name='Complaint_Type_Code']").fill("101");
		page.locator("[name='Complaint_Sub_Type_Code']").fill("WB_ORSN");
		page.locator("[name='CCC_ID']").fill("3154206");
		System.out.println("Complaint Details Filled");
		Locator simulateButton=page.locator("#submitbutton");
		simulateButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);

		simulateButton.click();
		System.out.println("Simulate Button Clicked");
		page.waitForTimeout(5000);

		System.out.println("========== COMPLAINT FLOW COMPLETED ==========");
		System.out.println();
	}
		
		public void selectProject() { 
			
			page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

			page.waitForTimeout(2000);
			Locator projectRole=page.locator("text=CCC_CCR_6").last();
			projectRole.scrollIntoViewIfNeeded();

			projectRole.click();
			page.waitForTimeout(4000);
			System.out.println("Project Selected");
			}
			public void verifyLatestComplaintFromGrid() {
			page.locator("div[id='btn_132958_1_All Complaints']").click();
			page.waitForTimeout(3000);

			page.mouse().wheel(0,1500);
			page.waitForTimeout(3000);
			Locator latestRow=page.locator("tr.jqgrow").first();
			latestRow.waitFor();
			Locator visibleCells=latestRow.locator("td:not([style*='display:none'])");
			System.out.println();

			System.out.println("========== SEARCHING LATEST COMPLAINT ==========");
			System.out.println("Feeder : "+visibleCells.nth(0).innerText().trim());
			System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());
			System.out.println("CRM ID : "+visibleCells.nth(2).innerText().trim());
			System.out.println("Consumer ID : "+visibleCells.nth(3).innerText().trim());
			System.out.println("Complaint Subtype : "+visibleCells.nth(4).innerText().trim());
			System.out.println("Registration Date : "+visibleCells.nth(5).innerText().trim());
			System.out.println("Estimated Time Left : "+visibleCells.nth(6).innerText().trim());
			System.out.println("Fault ID : "+visibleCells.nth(7).innerText().trim());
			System.out.println("Fault Type : "+visibleCells.nth(8).innerText().trim());
			System.out.println("Crew : "+visibleCells.nth(9).innerText().trim());
			System.out.println("DT Name : "+visibleCells.nth(10).innerText().trim());
			System.out.println("Reopen Complaint : "+visibleCells.nth(11).innerText().trim());
			System.out.println("Complaint Analysis : "+visibleCells.nth(12).innerText().trim());
			System.out.println();

			}
	
	
	
	  public void assignCrewToComplaint() {
	    	System.out.println();
	    	
	    	System.out.println("========== ASSIGNING CREW ==========");

	    	Locator latestRow=page.locator("tr.jqgrow").first();
	    	Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
	    	complaintAnalysisButton.scrollIntoViewIfNeeded();
	    	page.waitForTimeout(2000);
	    	System.out.println("Opening Complaint Analysis");
	    	complaintAnalysisButton.click();
	    	page.waitForTimeout(5000);
	    	System.out.println("Complaint Analysis Opened");

	 
	    	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	Locator actionDropdown=popupFrame.locator("#ctrl135672");
	actionDropdown.waitFor();
	actionDropdown.selectOption("Allocate VAN");

	        // ===== CREW GRID =====

	System.out.println("Searching Crew : Sandeep LT Van");
	Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");
	page.waitForTimeout(5000);
	Locator crewRows=crewGrid.locator("tbody tr");
	int rowCount=crewRows.count();
	System.out.println("Total Crew Rows : "+rowCount);
	boolean crewFound=false;
	for(int i=0;i<rowCount;i++){
	Locator row=crewRows.nth(i);
	String rowText=row.innerText().trim();
	if(rowText.toLowerCase().contains("Sandeep LT Van".toLowerCase())){
	crewFound=true;
	System.out.println("Matching Crew Found : Sandeep LT Van");
	Locator selectButton=row.locator("input[value='Select']");
	selectButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	selectButton.click(new Locator.ClickOptions().setForce(true));
	page.waitForTimeout(3000);
	System.out.println("Crew Selected Successfully");
	break;
	}
	}
	if(!crewFound){
	System.out.println("Crew NOT Found In Crew Grid");
	}
	page.waitForTimeout(3000);
	Locator submitButton=popupFrame.locator("#ctrl133854");
	submitButton.scrollIntoViewIfNeeded();

	System.out.println("Clicking Submit Button");

	submitButton.click();
	page.waitForTimeout(3000);


	System.out.println("Crew Assigned Successfully");

	        System.out.println("========== CREW ASSIGNMENT COMPLETED ==========");
	    }
	    
	    
	    public void changeCrewToComplaint() {
	    	System.out.println();
	    	
	    	System.out.println("========== CHANGING CREW ==========");

	    	Locator latestRow=page.locator("tr.jqgrow").first();
	    	Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
	    	complaintAnalysisButton.scrollIntoViewIfNeeded();
	    	page.waitForTimeout(2000);
	    	System.out.println("Opening Complaint Analysis");
	    	complaintAnalysisButton.click();
	    	page.waitForTimeout(5000);
	    	System.out.println("Complaint Analysis Opened");

	 
	    	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	Locator actionDropdown=popupFrame.locator("#ctrl135672");
	actionDropdown.waitFor();
	actionDropdown.selectOption("Change VAN");

	        // ===== CREW GRID =====

	System.out.println("Searching Crew : Ankit LT Van");
	Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");
	page.waitForTimeout(5000);
	Locator crewRows=crewGrid.locator("tbody tr");
	int rowCount=crewRows.count();
	System.out.println("Total Crew Rows : "+rowCount);
	boolean crewFound=false;
	for(int i=0;i<rowCount;i++){
	Locator row=crewRows.nth(i);
	String rowText=row.innerText().trim();
	if(rowText.toLowerCase().contains("Ankit LT Van".toLowerCase())){
	crewFound=true;
	System.out.println("Matching Crew Found : Ankit LT Van");
	Locator selectButton=row.locator("input[value='Select']");
	selectButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	selectButton.click(new Locator.ClickOptions().setForce(true));
	page.waitForTimeout(3000);
	System.out.println("Crew Changed Successfully");
	break;
	}
	}
	if(!crewFound){
	System.out.println("Crew NOT Found In Crew Grid");
	}
	page.waitForTimeout(3000);
	Locator submitButton=popupFrame.locator("#ctrl133854");
	submitButton.scrollIntoViewIfNeeded();

	System.out.println("Clicking Submit Button");

	submitButton.click();
	page.waitForTimeout(3000);


	System.out.println("Crew Changed Successfully");

	        System.out.println("========== CREW CHANGED FLOW COMPLETED ==========");
	        System.out.println();

	    } 
	}


