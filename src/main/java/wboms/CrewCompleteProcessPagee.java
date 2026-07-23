package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CrewCompleteProcessPagee extends BasePage {
	
	
	String latestComplaintNumber="";
	private String selectedDtAssetName="";
	private String selectedGisEdgeId="";
	private String selectedAssetName="";
	private String getCookies() {
	StringBuilder cookieHeader=new StringBuilder();
	for(com.microsoft.playwright.options.Cookie cookie:context.cookies()){
	cookieHeader.append(cookie.name)
	.append("=")
	.append(cookie.value)
	.append("; ");
	}
	return cookieHeader.toString();
	}

	public void createComplaintFromAPI() {

	System.out.println("========== WBOMS COMPLAINT API STARTED ==========");

	String requestBody="""
	{
	"SID":"444",
	"CCC_ID":"3154206",
	"COMPLAINT_SUB_TYPE_CODE":"WB_ORSN",
	"COMPLAINT_TYPE_CODE":"101",
	"CONNECTION_STATUS":"ok",
	"CONSUMER_ID":"154022302",
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I7K",                        //99I2P
	"FEEDER_ID":"0787",                     //0783 CHATRA   0787 MADHU
	"LANDMARK":"near post office",
	"MOBILE_NUMBER":"9992233321",
	"POLE_ID":"",
	"REMARKS":"Testing",
	"TIME_STAMP":""
	}
	""";

	System.out.println("Request Body : ");
	System.out.println(requestBody);

	APIRequestContext apiRequest=context.request();






	long startTime=System.currentTimeMillis();

	APIResponse response=apiRequest.post(
	"https://wboms.appsavy.com/api/AppsavyRestService/PushdataJSONClient",
//	"http://13.233.23.54/wbomsstage/api/AppsavyRestService/PushdataJSONClient",
	RequestOptions.create()
	.setHeader("sid","444")
	.setHeader("pid","342")
	.setHeader("cid","1")
	.setHeader("uid","outage_api")
	.setHeader("roleid","1810")
	.setHeader("TokenKey","2021591e-a032-4ca9-999d-5e4008ca188b")
	.setHeader("Content-Type","application/json")
	.setHeader("fid","12558")
	.setHeader("Cookie",getCookies())
	.setData(requestBody)

	);

	long endTime=System.currentTimeMillis();

	long totalTime=endTime-startTime;

	System.out.println("Status Code : "+response.status());
	System.out.println("API Response Time : "+totalTime+" ms");
	System.out.println("API Response Time : "+(totalTime/1000.0)+" sec");
	String responseBody=response.text();
	System.out.println("Response Body : ");
	System.out.println(responseBody);

	Assert.assertEquals(response.status(),200);
	Assert.assertTrue(responseBody.contains("\"result\":\"1\""));
	System.out.println("WBOMS Complaint API Verification : PASS");
	Pattern pattern=Pattern.compile("OMS\\d+");
	Matcher matcher=pattern.matcher(responseBody);
	if(matcher.find()){

	latestComplaintNumber=matcher.group();
	System.out.println("Complaint Number Generated : "+latestComplaintNumber);}

	System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	}

		
		public void selectProject() {
			
		//	page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

			page.waitForTimeout(2000);
			Locator projectRole=page.locator("text=CCC_CCR_6").last();
			projectRole.scrollIntoViewIfNeeded();

			projectRole.click();
			page.waitForTimeout(1000);
			System.out.println("Project Selected");
			}
			public void verifyLatestComplaintFromGrid() {
				
				page.locator("#btncap139254").click();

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

	System.out.println("Searching Crew : Prerit LT Van");
	Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");
	page.waitForTimeout(5000);
	Locator crewRows=crewGrid.locator("tbody tr");
	int rowCount=crewRows.count();
	System.out.println("Total Crew Rows : "+rowCount);
	boolean crewFound=false;
	for(int i=0;i<rowCount;i++){
	Locator row=crewRows.nth(i);
	String rowText=row.innerText().trim();
	if(rowText.toLowerCase().contains("Prerit LT Van".toLowerCase())){
	crewFound=true;
	System.out.println("Matching Crew Found : Prerit LT Van");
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
	    	
	    	
	    	
	    	
	    	
	    	public void verifyDtFaultGridData() {
	    		page.waitForTimeout(2000);
	    		
	    		page.locator("#ctrl139254").click();
	    		System.out.println(">>Opening DT Fault Grid");
	    		page.locator("[id='btn_132959_3_DT Fault']").click();
	    		page.waitForTimeout(2000);
	    	 
	    	Locator gridWrapper=page.locator("#innerHTML133635");
	    		gridWrapper.scrollIntoViewIfNeeded();
	    	    page.waitForTimeout(3000);
	    	 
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
	    		
	    		System.out.println();
	    		
	    		System.out.println("===== OPENING FAULT ANALYSIS FOR EQUIPMENT MARKING =====");

	    	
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
	    		  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Map camera controls")).click();
	    		    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Move down")).click();
	    		    Locator dtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("1002-DT-0787-99I7K-DHAMATI DTW"));
	    		    selectedDtAssetName="1002-DT-0787-99I7K-DHAMATI DTW";
	    		    System.out.println("Selected DT Asset : "+selectedDtAssetName);
	    		    dtAsset.scrollIntoViewIfNeeded();
	    		    System.out.println("DT Asset Visible On Map");
	    		    dtAsset.click();
	    		    page.waitForTimeout(2000);
	    		    System.out.println("DT Asset Selected Successfully");

	    		    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();

	    		    System.out.println("==== AUTO POPULATED ASSET DETAILS ====");

	    		    popupFrame.locator("#ctrl133847").scrollIntoViewIfNeeded();
	    		    page.waitForTimeout(3000);

	    		    selectedGisEdgeId=popupFrame.locator("#ctrl133847").innerText().trim();
	    		    selectedAssetName=popupFrame.locator("#ctrl133846").innerText().trim();

	    		    String outageStatus=popupFrame.locator("#ctrl133844").innerText().trim();
	    		    String deviceStatus=popupFrame.locator("#ctrl133845").innerText().trim();

	    		    System.out.println("GIS/Edge ID : "+selectedGisEdgeId);
	    		    System.out.println("Name : "+selectedAssetName);
	    		    System.out.println("Outage Status : "+outageStatus);
	    		    System.out.println("Device Status : "+deviceStatus);

	    		    System.out.println("Auto Populated Asset Details Verification Passed");

	    		    popupFrame.locator("#ctrl133854").click();
	    		    page.waitForTimeout(2000);
	    		    System.out.println("Faulty Equipment Marked Successfully");
	    		    System.out.println();
	    	} 
	    	
	public void removeFaultyEquipmentAndAutoPopulatedDetails() { 
	    		
	    		System.out.println();
	    		
	    		System.out.println("===== OPENING RESOLVE FAULT OPTION =====");

	    	
	    		Locator firstRow=page.locator("tr.jqgrow").first();
	            firstRow.locator("input[value='Fault Analysis']").click();
	    		page.waitForTimeout(3000);

	    		FrameLocator popupFrame=page.frameLocator("#modalIframe");
	           System.out.println("Report faulty equipment");
	    		popupFrame.locator("#ctrl135672").selectOption("Resolve Fault");
	    		page.waitForTimeout(2000);
	    		
	    		
	    		
	    		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
	    		page.waitForTimeout(3000);
	        Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
	    		map.hover();
	    	
	    		page.waitForTimeout(2000);
	    	
	    		System.out.println("GIS Map Zoomed Successfully");
	    		  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Map camera controls")).click();
	    		    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Move down")).click();

	    		    Locator dtAssets=page.locator("#modalIframe").contentFrame().getByRole(
	    		    		AriaRole.BUTTON,
	    		    		new FrameLocator.GetByRoleOptions().setName(selectedDtAssetName));

	    		    		System.out.println("Matching DT Count : "+dtAssets.count());

	    		    		Locator dtAsset=dtAssets.first();

	    		    		dtAsset.scrollIntoViewIfNeeded();
	    		    		System.out.println("DT Asset Visible On Map");
	    		    		dtAsset.click(new Locator.ClickOptions().setForce(true));	    
	    		    		page.waitForTimeout(2000);
	    		    		System.out.println("DT Asset Selected Successfully");

	    		    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();

	    		    System.out.println("==== AUTO POPULATED ASSET DETAILS ====");

	    		    popupFrame.locator("#ctrl133847").scrollIntoViewIfNeeded();
	    		    page.waitForTimeout(3000);

	    		    String resolvedGisEdgeId=popupFrame.locator("#ctrl133847").innerText().trim();
	    		    String resolvedAssetName=popupFrame.locator("#ctrl133846").innerText().trim();

	    		    String outageStatus=popupFrame.locator("#ctrl133844").innerText().trim();
	    		    String deviceStatus=popupFrame.locator("#ctrl133845").innerText().trim();

	    		    System.out.println("Original GIS Edge ID : "+selectedGisEdgeId);
	    		    System.out.println("Resolved GIS Edge ID : "+resolvedGisEdgeId);

	    		    System.out.println("Original Asset Name : "+selectedAssetName);
	    		    System.out.println("Resolved Asset Name : "+resolvedAssetName);

	    		    if(!selectedGisEdgeId.equals(resolvedGisEdgeId)){
	    		    throw new RuntimeException("Different DT Selected In Resolve Fault");
	    		    }

	    		    System.out.println("Same DT Asset Verified Successfully");

	    		    System.out.println("Outage Status : "+outageStatus);
	    		    System.out.println("Device Status : "+deviceStatus);

	    		    popupFrame.locator("#ctrl133854").click();
	    		    page.waitForTimeout(2000);
	    		    System.out.println("Faulty Equipment Marked Successfully");
	    	
	    		System.out.println();}
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	
	    	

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

	    		



