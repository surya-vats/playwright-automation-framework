package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;

public class LtCrewOutageMultipleComplaintUnmappingAndClosurePage extends BasePage {
	 
	
	String firstComplaintNumber="";
	String secondComplaintNumber="";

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
	"DT_ID":"99I7K",
	"FEEDER_ID":"0787",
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
	Assert.assertFalse(latestComplaintNumber.isEmpty(),
			"Complaint Number Not Generated");

	System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	}

	public void selectProject() {

		page.waitForTimeout(3000);
	Locator projectRole=page.locator("text=CCC_CCR_6").last();
	projectRole.scrollIntoViewIfNeeded();

	projectRole.click();
	page.waitForTimeout(3000);
	System.out.println("Project Selected");
	}
	public void verifyLatestComplaintFromGrid() {
	page.locator("div[id='btn_132958_1_All Complaints']").click();


	page.mouse().wheel(0,1500);
	page.waitForTimeout(3000);
	Locator complaintRow=page.locator("tr.jqgrow").filter(
	new Locator.FilterOptions().setHasText(latestComplaintNumber)
	);
	complaintRow.waitFor();


	Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");
	System.out.println();

	System.out.println("========== SEARCHING LATEST COMPLAINT ==========");
	System.out.println("Feeder : "+visibleCells.nth(0).innerText().trim());
	System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());

	String complaintNumberFromGrid=visibleCells.nth(1).innerText().trim();

	Assert.assertEquals(
	complaintNumberFromGrid,
	latestComplaintNumber,
	"Complaint Number Mismatch");
	
	System.out.println("CRM ID : "+visibleCells.nth(2).innerText().trim());
	System.out.println("Consumer ID : "+visibleCells.nth(3).innerText().trim());
	System.out.println("Complaint Subtype : "+visibleCells.nth(4).innerText().trim());
	System.out.println("Registration Date : "+visibleCells.nth(5).innerText().trim());
	System.out.println("Estimated Time Left : "+visibleCells.nth(6).innerText().trim());
	System.out.println("Fault ID : "+visibleCells.nth(7).innerText().trim());
	String faultType=visibleCells.nth(8).innerText().trim();
	System.out.println("Fault Type : "+faultType);
	Assert.assertEquals(faultType,"Not Assigned","Complaint Already Mapped To Fault");

	String crewName=visibleCells.nth(9).innerText().trim();
	System.out.println("Crew : "+crewName);
	Assert.assertEquals(crewName,"Not Assigned","Crew Should Not Be Assigned Before Allocation");
	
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

	public void createLtOutageFromCrew() {
		System.out.println("========== OUTAGE ANALYSIS STARTED ==========");
		page.locator("#ctrl133464").scrollIntoViewIfNeeded();
		page.locator("#ctrl133464").selectOption("Outage Analysis*");
		page.locator("#ctrl139068").selectOption("Instruction for FRT");
		page.locator("#ctrl133466").fill("Outage Analysis");
		page.locator("#ctrl139062").click();
		page.waitForTimeout(10000);
		
		
		FrameLocator popupFrame=page.frameLocator("#modalIframe");


	popupFrame.locator("#ctrl135672").waitFor();
	popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
	
	popupFrame.locator("#ctrl137954").waitFor();
	popupFrame.locator("#ctrl137954").selectOption("LT");
	popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
	page.waitForTimeout(1000);
    popupFrame.locator("#ctrl137953").waitFor();
	popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");

    popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(1000);
   
	System.out.println("-----DT OUTAGE CREATED SUCCESSFULLY-----");
	}
	public void openLTOutageAndSelectAction() {

		System.out.println();
		System.out.println("========== OPENING DT OUTAGE ==========");

		System.out.println("Opening Outages");
		
		page.locator("#clpsBar").click();
		page.locator("#span1167").click();
		page.waitForTimeout(000);

		page.locator("#a12679").click();

		page.waitForTimeout(1000);
		
		page.locator("#btn_135373_2_Outages").click();
		page.waitForTimeout(3000);

		System.out.println("Opening DT Fault");
		page.getByText("LT Fault").click();
		page.waitForTimeout(3000);

		System.out.println("Opening Latest Outage Action");

		Locator latestRow=page.locator("tr.jqgrow").first();
		Locator actionButton=latestRow.locator("input[value='Action']");

		actionButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		actionButton.click();
		page.waitForTimeout(2000);

		System.out.println("Latest Outage Action Opened Successfully");
		System.out.println("========================================");
		}
	public void multipleComplaintMappingOnLTOutage() {
		System.out.println("========== OUTAGE ANALYSIS STARTED ==========");
		page.locator("#ctrl133464").scrollIntoViewIfNeeded();
		page.locator("#ctrl133464").selectOption("Outage Analysis");
		page.locator("#ctrl139068").selectOption("Instruction for FRT");
		page.locator("#ctrl133466").fill("Outage Analysis");
		page.locator("#ctrl139062").click();
		page.waitForTimeout(10000);
		

	
	FrameLocator popupFrame=page.frameLocator("#modalIframe");

	popupFrame.locator("#ctrl135672").waitFor(
	new Locator.WaitForOptions().setTimeout(10000)
	);

	popupFrame.locator("#ctrl135672").selectOption("Map Complaints");

	popupFrame.locator("#ctrl29789_1").waitFor();
	popupFrame.locator("#ctrl29789_1").check();

	popupFrame.locator("#ctrl29789_2").check();
	popupFrame.locator("#ctrl29789_3").check();

	page.waitForTimeout(2000);

	popupFrame.locator("#ctrl133854").click();

	page.waitForTimeout(1000);

	System.out.println("Complaint Mapped With DT Fault Successfully");


	System.out.println("==========MAPPED COMPLAINT WITH FAULT SUCCESSFULLY==========");
	System.out.println();
	}

	public void logoutfromCrew() {
		System.out.println("Logging out current user");
		page.locator("#usericon").click();
		page.locator("#btnlogout").click();
		//page.locator("img, i, span, div").filter(new Locator.FilterOptions().setHasText("")).last();
		//page.locator("text=Log out").click();
		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		page.waitForTimeout(3000);
		System.out.println("Logout done");}
	
	public void verifyLatestLtFaultGridData() {

		page.locator("#ctrl139254").click();
		System.out.println("========== VERIFYING LATEST LT FAULT GRID DETAILS ==========");

		page.waitForTimeout(3000);
		page.locator("div[id='btn_132959_4_LT Fault']").click();
	

		Locator latestRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=latestRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());

		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		Assert.assertEquals(faultType,"LT","Fault Type Mismatch");

		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());

		String crewName=visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : "+crewName);
		Assert.assertEquals(crewName,"Ankit LT Van","Crew Assignment Mismatch");

		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : "+noOfComplaints);
		Assert.assertEquals(noOfComplaints,"4","All Complaints Not Mapped To LT Outage");

		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		System.out.println();
	}
	
	public void unmapMultipleComplaintsFromLtOutage() {

		System.out.println("========== UNMAPPING MULTIPLE COMPLAINTS FROM LT OUTAGE ==========");
		
		
		

		Locator latestLtFaultRow=page.locator("tr.jqgrow").first();
		latestLtFaultRow.waitFor();
		page.waitForTimeout(3000);
		Locator faultAnalysisButton=latestLtFaultRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		System.out.println("Clicking Fault Analysis Button");
		faultAnalysisButton.click();
		page.waitForTimeout(8000);

		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(15000));
		System.out.println("Fault Analysis Popup Opened");
		popupFrame.locator("#ctrl135672").selectOption("Un-map Complaints");

		
		System.out.println("Selecting All Complaints");
		popupFrame.locator("#ctrl147483").check();
		page.waitForTimeout(1000);

		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(5000);

		System.out.println("========== MULTIPLE COMPLAINTS UNMAPPED SUCCESSFULLY ==========");
		System.out.println();

		}
	
	public void verifyLatestLtFaultGridDataAfterUn_map() {

		page.locator("#ctrl139254").click();
		System.out.println("========== VERIFYING LATEST LT FAULT GRID DETAILS ==========");

		page.waitForTimeout(3000);
		page.locator("div[id='btn_132959_4_LT Fault']").click();
	

		Locator latestRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=latestRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());

		String faultType=visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : "+faultType);
		Assert.assertEquals(faultType,"LT","Fault Type Mismatch");

		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());

		String crewName=visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : "+crewName);
		Assert.assertEquals(crewName,"Ankit LT Van","Crew Assignment Mismatch");

		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : "+noOfComplaints);
		Assert.assertEquals(noOfComplaints,"0","All Complaints Not Mapped To LT Outage");

		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		System.out.println();
	} 
	
	public void closeLtOutageToMaintainTestIndependence() {
	
	
		
		System.out.println("========== ClOSING LT outage ==========");

	Locator latestLtFaultRow=page.locator("tr.jqgrow").first();
	latestLtFaultRow.waitFor();
	page.waitForTimeout(3000);
	Locator faultAnalysisButton=latestLtFaultRow.locator("input[value='Fault Analysis']");
	faultAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	System.out.println("Clicking Fault Analysis Button");
	faultAnalysisButton.click();
	page.waitForTimeout(8000);

	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	popupFrame.locator("#ctrl135672").waitFor(
	new Locator.WaitForOptions().setTimeout(15000));

	System.out.println("Fault Analysis Popup Opened");

	System.out.println("========== VERIFYING SEQUENCE OF EVENT ==========");

	Locator sequenceHeader=popupFrame.locator("li.list-group-item.outer-ul").nth(1);
	sequenceHeader.waitFor();
	sequenceHeader.click();
	page.waitForTimeout(2000);

	Locator events=popupFrame.locator("ul.collapse.show li.liactive span[id^='ctrl']:visible");

	Assert.assertTrue(events.count()>0,"No Sequence Of Event Found");

	System.out.println("Total Events : "+events.count());

	boolean outageCreated=false;
	boolean crewMapped=false;
	boolean mapComplaints=false;
	boolean unmapComplaints=false;

	for(int i=0;i<events.count();i++){

		String event=events.nth(i).innerText().trim();

		System.out.println(event);

		if(event.contains("OUTAGE CREATED")){
			outageCreated=true;
		}

		if(event.contains("CREW MAPPED")){
			crewMapped=true;
		}

		if(event.contains("MAP COMPLAINTS")){
			mapComplaints=true;
		}

		if(event.contains("UNMAP COMPLAINTS")){
			unmapComplaints=true;
		}
	}

	Assert.assertTrue(outageCreated,"OUTAGE CREATED event not found");
	Assert.assertTrue(crewMapped,"CREW MAPPED event not found");
	Assert.assertTrue(mapComplaints,"MAP COMPLAINTS event not found");
	Assert.assertTrue(unmapComplaints,"UNMAP COMPLAINTS event not found");

	System.out.println("========== SEQUENCE OF EVENT VERIFIED ==========");

	popupFrame.locator("#ctrl135672").selectOption("Close*");

	popupFrame.locator("#ctrl145811").waitFor();
	popupFrame.locator("#ctrl145811").selectOption("Transformer");

	popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(5000);

	System.out.println("========== LT OUTAGE CLOSED SUCCESSFULLY ==========");
	}

}
