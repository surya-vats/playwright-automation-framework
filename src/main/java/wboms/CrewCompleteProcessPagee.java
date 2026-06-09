package wboms;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CrewCompleteProcessPagee extends BasePage {
	
	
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
	    
	    public void startCrewCompleteProcess() {
	    	System.out.println("========== CREW ACTION PROCESS STARTED ==========");
	    	logoutCurrentUser();
	    	loginWithCrewAndSelctProject();


	    	openTotalComplaintsAndSelectAction();
	    	 performCrewAction("Acknowledged by Crew"); 
	    	 page.waitForTimeout(3000);
	    	 
	    	 openTotalComplaintsAndSelectAction();
	    	 performCrewAction("Crew is in Route");
	    	 page.waitForTimeout(3000);
	    	 
	    	 openTotalComplaintsAndSelectAction();
	    	 performCrewAction("Arrived at Location");
	    	 page.waitForTimeout(3000);

	    	openTotalComplaintsAndSelectAction();
	    	performCrewAction("In Progress");

	    	openTotalComplaintsAndSelectAction();
	    	performOutageAnalysis() ;




	    	System.out.println("========== CREW ACTION  PROCESS COMPLETED ==========");
	    	System.out.println();

	    	}


	    	public void logoutCurrentUser() {
	    	System.out.println("Logging out current user");
	    	page.locator("#usericon").click();
	    	page.locator("#btnlogout").click();
	    	//page.locator("img, i, span, div").filter(new Locator.FilterOptions().setHasText("")).last();
	    	//page.locator("text=Log out").click();
	    	page.waitForLoadState(LoadState.DOMCONTENTLOADED);
	    	page.waitForTimeout(3000);
	    	System.out.println("Logout done");
	    	}
	    	public void loginWithCrewAndSelctProject() {
	    	System.out.println("Login with Crew User");
	    	page.locator("input[placeholder='UserID']").fill("9992233324");
	    	page.locator("input[placeholder='Password']").fill("Testing@123");
	    	page.locator("#btnlogin").click();
	    	page.waitForLoadState(LoadState.NETWORKIDLE);
	    	page.waitForTimeout(3000);
	    	System.out.println("Crew Login Done");
	    	page.locator("#divinnerDiv0 a").click();// role selection
	    	page.waitForTimeout(3000);
	    	page.locator("#divcfoot339").click();//wfm
	    	page.waitForTimeout(3000);
	    	System.out.println("WFM Project Selected");
	    	}

	    	public void openTotalComplaintsAndSelectAction() {

	    	page.locator("text=Total Complaints").click();
	    	page.waitForTimeout(3000);
	    	System.out.println();
	    	System.out.println("Opening Latest Complaint Action");
	    	Locator latestRow=page.locator("tr.jqgrow").first();
	    	Locator actionButton=latestRow.locator("input[value='Action']");
	    	actionButton.scrollIntoViewIfNeeded();
	    	page.waitForTimeout(2000);
	    	actionButton.click();
	    	page.waitForTimeout(4000);
	    	System.out.println("Latest Complaint Action Opened");
	    	}
	    	public void performCrewAction(String actionValue) {
	    	System.out.println("Performing Action : " + actionValue);
	    	page.locator("#ctrl133464").scrollIntoViewIfNeeded();
	    	page.locator("#ctrl133464").selectOption(actionValue);
	    	page.locator("#ctrl139068").selectOption("Instruction for FRT");
	    	page.locator("#ctrl133466").fill(actionValue);
	    	page.waitForTimeout(2000);
	    	page.locator("#ctrl133468").click();
	    	page.locator("text=Total Complaints").waitFor(new Locator.WaitForOptions().setTimeout(10000));
	    	System.out.println(actionValue + " Completed");
	    	System.out.println();
	    	}


	    	public void performOutageAnalysis() {
	    		System.out.println("========== OUTAGE ANALYSIS STARTED ==========");
	    		page.locator("#ctrl133464").scrollIntoViewIfNeeded();
	    		page.locator("#ctrl133464").selectOption("Outage Analysis*");
	    		page.locator("#ctrl139068").selectOption("Instruction for FRT");
	    		page.locator("#ctrl133466").fill("Outage Analysis");
	    		page.locator("#ctrl139062").click();
	    		page.waitForTimeout(10000);
	    		
	    		
	    		FrameLocator popupFrame=page.frameLocator("#modalIframe");

	    	System.out.println("Finding Remarks Grid");
	    	Locator remarksGrid=popupFrame.locator("div.ui-jqgrid").filter(new Locator.FilterOptions().setHasText("Remarks History")).last();
	    	remarksGrid.waitFor(new Locator.WaitForOptions().setTimeout(20000));
	    	System.out.println("Remarks Grid Found");
	    	remarksGrid.scrollIntoViewIfNeeded();
	    	page.waitForTimeout(3000);
	    	Locator gridScroll=remarksGrid.locator(".ui-jqgrid-bdiv");
	    	gridScroll.evaluate("el=>el.scrollTop=el.scrollHeight");
	    	page.waitForTimeout(2000);
	    	Locator rows=remarksGrid.locator("table.ui-jqgrid-btable tbody tr");
	    	int count=rows.count();
	    	System.out.println("Total Rows : "+count);
	    	for(int i=0;i<count;i++){
	    	String rowText=rows.nth(i).innerText();
	    	System.out.println("Row "+(i+1)+" : "+rowText);
	    	}
	    	popupFrame.locator("#ctrl135672").waitFor();
	    	popupFrame.locator("#ctrl135672").selectOption("Close*");
	    	popupFrame.locator("#ctrl145811").selectOption("Overhead Line - Tree Fault");
	    	page.waitForTimeout(2000);
	    	popupFrame.locator("#ctrl133854").click();
	    	page.waitForTimeout(5000);
	    	}

	    	public void complaintConsumerSideIssueFlow() {
	    		
	    		System.out.println("========== CREW ACTION CONSUMER SIDE ISSUE ==========");
	    		logoutCurrentUser();
	    		loginWithCrewAndSelctProject();
	    		openTotalComplaintsAndSelectAction();
	    		

	    		page.locator("#ctrl133464").scrollIntoViewIfNeeded();
	    		page.locator("#ctrl133464").selectOption("Consumer Side Issue*");
	    		
	    		page.locator("#ctrl146682").scrollIntoViewIfNeeded();
	    		page.locator("#ctrl146682").selectOption("Fuse");
	    		
	    		page.locator("#ctrl139068").selectOption("Instruction for FRT");
	    		page.locator("#ctrl133466").fill("Consumer Side Issue");
	    		
	    		page.waitForTimeout(2000);
	    		page.locator("#ctrl133468").click();

	    		System.out.println();
	    		
	    		
	    		
	    		
	    		
	    	}
	    		
	    	}

	    		



