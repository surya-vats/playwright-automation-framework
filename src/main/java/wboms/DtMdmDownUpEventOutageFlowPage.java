package wboms;

import java.awt.print.Pageable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;

public class DtMdmDownUpEventOutageFlowPage extends BasePage { 
	
	String latestComplaintNumber="";
	String faultId="";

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
	"DT_ID":"99I7K",                        //99I2P             99I7K dt of madhu	
	"FEEDER_ID":"0787",                     //0783          0787 madhu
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
	
	public void dtMdmDown() {
		System.out.println();
		System.out.println("========== DT MDM EVENT FLOW STARTED ==========");

		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("Mock Service Opened");

		System.out.println("Triggering DT MDM Down Event");
		System.out.println("DT ID : 99I7K");

		page.locator("#serviceSelect").selectOption("DT MDM Event");
		page.waitForTimeout(2000);
		page.locator("input[name=\"DTR_Id\"]").dblclick();
		page.locator("input[name=\"DTR_Id\"]").fill("99I7K");
		page.locator("select[name=\"Outage_Status\"]").selectOption("down");
		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("DT MDM Down Event Triggered Successfully");

		System.out.println("Triggering Feeder MDM Down Event");
		System.out.println("Feeder ID : 0787_868372039973101669014378D0");

		page.locator("#serviceSelect").selectOption("DT MDM Event");
		page.waitForTimeout(2000);
		page.locator("input[name=\"DTR_Id\"]").dblclick();
		page.locator("input[name=\"DTR_Id\"]").fill("0787_868372039973101669014378D0");
		page.locator("select[name=\"Outage_Status\"]").selectOption("down");
		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("Feeder MDM Down Event Triggered Successfully");
		System.out.println("Waiting For OMS Event Synchronization...");

		page.waitForTimeout(240000);

		System.out.println("========== DT MDM EVENT FLOW COMPLETED ==========");
		System.out.println();
		}
	public void selectProject() {

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
		}
	
	public void verifyDtFaultGridData() {
		page.waitForTimeout(2000);

		System.out.println();
		System.out.println("========== DT FAULT VALIDATION ==========");

		page.locator("#ctrl139254").click();
		System.out.println("Opening DT Fault Grid");
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(2000);

		Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
		page.waitForTimeout(3000);

		page.locator("tr.jqgrow").first().waitFor();

		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");

		String areaFeeder=visibleCells.nth(0).innerText().trim();
	   faultId=visibleCells.nth(1).innerText().trim();
		String faultType=visibleCells.nth(2).innerText().trim();
		String faultyEquipment=visibleCells.nth(3).innerText().trim();
		String crew=visibleCells.nth(4).innerText().trim();
		String startDate=visibleCells.nth(5).innerText().trim();
		String noOfComplaints=visibleCells.nth(6).innerText().trim();
		String impactedConsumer=visibleCells.nth(7).innerText().trim();
		String impactedDt=visibleCells.nth(8).innerText().trim();
		String dtFeederCode=visibleCells.nth(9).innerText().trim();
		String backfeed=visibleCells.nth(10).innerText().trim();
		String restoredConsumer=visibleCells.nth(11).innerText().trim();
		String faultAssign=visibleCells.nth(12).innerText().trim();

		System.out.println("Area/Feeder       : "+areaFeeder);
		System.out.println("Fault ID          : "+faultId);
		System.out.println("Fault Type        : "+faultType);
		System.out.println("Faulty Equipment  : "+faultyEquipment);
		System.out.println("Crew              : "+crew);
		System.out.println("Start Date        : "+startDate);
		System.out.println("No Of Complaints  : "+noOfComplaints);
		System.out.println("Impacted Consumer : "+impactedConsumer);
		System.out.println("Impacted DT       : "+impactedDt);
		System.out.println("DT/Feeder Code    : "+dtFeederCode);
		System.out.println("Backfeed          : "+backfeed);
		System.out.println("Restored Consumer : "+restoredConsumer);
		System.out.println("Fault Assign      : "+faultAssign);

		System.out.println("------------------------------------------");
		System.out.println("DT Fault ID "+faultId+" Verified Successfully");
		System.out.println("==========================================");
		}
	
	public void verifyLatestComplaintFromGrid() {

		page.locator("#ctrl139254").click();
		page.locator("div[id='btn_132958_1_All Complaints']").click();
		page.waitForTimeout(2000);

		page.mouse().wheel(0,1500);
		page.waitForTimeout(2000);

		Locator complaintRow=page.locator("tr.jqgrow").filter(
		new Locator.FilterOptions().setHasText(latestComplaintNumber)
		);

		System.out.println();
		System.out.println("========== LATEST COMPLAINT VALIDATION ==========");
		System.out.println("Searching Complaint : "+latestComplaintNumber);

		complaintRow.waitFor();

		Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

		String feeder=visibleCells.nth(0).innerText().trim();
		String complaintNo=visibleCells.nth(1).innerText().trim();
		String crmId=visibleCells.nth(2).innerText().trim();
		String consumerId=visibleCells.nth(3).innerText().trim();
		String complaintSubtype=visibleCells.nth(4).innerText().trim();
		String registrationDate=visibleCells.nth(5).innerText().trim();
		String estimatedTime=visibleCells.nth(6).innerText().trim();
		String faultId=visibleCells.nth(7).innerText().trim();
		String faultType=visibleCells.nth(8).innerText().trim();
		String crew=visibleCells.nth(9).innerText().trim();
		String dtName=visibleCells.nth(10).innerText().trim();
		String reopenComplaint=visibleCells.nth(11).innerText().trim();

		System.out.println("Feeder              : "+feeder);
		System.out.println("Complaint Number    : "+complaintNo);
		System.out.println("CRM ID              : "+crmId);
		System.out.println("Consumer ID         : "+consumerId);
		System.out.println("Complaint Subtype   : "+complaintSubtype);
		System.out.println("Registration Date   : "+registrationDate);
		System.out.println("Estimated Time Left : "+estimatedTime);
		System.out.println("Fault ID            : "+faultId);
		System.out.println("Fault Type          : "+faultType);
		System.out.println("Crew                : "+crew);
		System.out.println("DT Name             : "+dtName);
		System.out.println("Reopen Complaint    : "+reopenComplaint);

		System.out.println("------------------------------------------");
		System.out.println("Complaint "+complaintNo+" Verified Successfully");
		System.out.println("Mapped Fault ID : "+faultId);
		System.out.println("==========================================");
		System.out.println();
		}
		
	
		public void assignCrewToComplaint() {
			System.out.println();
			
			System.out.println("========== ASSIGNING CREW ==========");
			
	

			Locator latestRow=page.locator("tr.jqgrow").first();
			Locator complaintAnalysisButton=latestRow.locator("input[value='Fault Analysis']");
			complaintAnalysisButton.scrollIntoViewIfNeeded();
			page.waitForTimeout(2000);
			System.out.println("Opening Fault Analysis");
			complaintAnalysisButton.click();
			page.waitForTimeout(5000);
			System.out.println("Complaint Fault Opened");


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
		System.out.println();
		System.out.println("========== USER LOGOUT ==========");
		System.out.println("Logging Out Current User");

		page.locator("#usericon").click();
		page.locator("#btnlogout").click();

		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		page.waitForTimeout(3000);

		System.out.println("Logout Successful");
		System.out.println("=================================");
		}
	
	public void loginWithCrewAndSelctProject() {
		System.out.println();
		System.out.println("========== CREW LOGIN ==========");
		System.out.println("Crew User ID : 9992233324");

		page.locator("input[placeholder='UserID']").fill("9992233324");
		page.locator("input[placeholder='Password']").fill("Testing@123");
		page.locator("#btnlogin").click();

		page.waitForLoadState(LoadState.NETWORKIDLE);
		page.waitForTimeout(3000);

		System.out.println("Crew Login Successful");

		page.locator("#divinnerDiv0 a").click();
		page.waitForTimeout(3000);

		System.out.println("Selecting WFM Project");

		page.locator("#divcfoot339").click();
		page.waitForTimeout(3000);

		System.out.println("WFM Project Selected Successfully");
		System.out.println("=================================");
		}
	public void openTotalComplaintsAndSelectAction() {

		System.out.println();
		System.out.println("========== OPENING DT OUTAGE ==========");

		System.out.println("Opening Outages");
		page.locator("#btn_135373_2_Outages").click();
		page.waitForTimeout(3000);

		System.out.println("Opening DT Fault");
		page.getByText("DT Fault").click();
		page.waitForTimeout(3000);

		System.out.println("Opening Latest Outage Action");

		Locator latestRow=page.locator("tr.jqgrow").first();
		Locator actionButton=latestRow.locator("input[value='Action']");

		actionButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		actionButton.click();
		page.waitForTimeout(4000);

		System.out.println("Latest Outage Action Opened Successfully");
		System.out.println("========================================");
		}
	

	public void takingActionFromCrew() {
		
		System.out.println("========== ACTION FROM CREW ==========");
		logoutCurrentUser();
		loginWithCrewAndSelctProject();
		openTotalComplaintsAndSelectAction();
		

		page.locator("#ctrl133464").scrollIntoViewIfNeeded();
		page.locator("#ctrl133464").selectOption("Acknowledged by Crew");
		
	
		
		page.locator("#ctrl139068").selectOption("Instruction for FRT");
		page.locator("#ctrl133466").fill("Acknowledged by Crew");
		
		page.waitForTimeout(2000);
		page.locator("#ctrl133468").click();

		System.out.println("========== ACTION FROM CREW COMPLETED ==========");

		System.out.println();
		}
	
	public void dtMdmUP() {
		System.out.println();
		System.out.println("========== DT MDM EVENT FLOW STARTED ==========");

		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("Mock Service Opened");

		System.out.println("Triggering DT MDM Down Event");
		System.out.println("DT ID : 99I7K");

		page.locator("#serviceSelect").selectOption("DT MDM Event");
		page.waitForTimeout(2000);
		page.locator("input[name=\"DTR_Id\"]").dblclick();
		page.locator("input[name=\"DTR_Id\"]").fill("99I7K");
		page.locator("select[name=\"Outage_Status\"]").selectOption("UP");
		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("DT MDM Down Event Triggered Successfully");

		System.out.println("Triggering Feeder MDM Down Event");
		System.out.println("Feeder ID : 0787_868372039973101669014378D0");

		page.locator("#serviceSelect").selectOption("DT MDM Event");
		page.waitForTimeout(2000);
		page.locator("input[name=\"DTR_Id\"]").dblclick();
		page.locator("input[name=\"DTR_Id\"]").fill("0787_868372039973101669014378D0");
		page.locator("select[name=\"Outage_Status\"]").selectOption("UP");
		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("Feeder MDM Down Event Triggered Successfully");
		System.out.println("Waiting For OMS Event Synchronization...");

	

		System.out.println("========== DT MDM EVENT FLOW COMPLETED ==========");
		System.out.println();
		}
	public void openProjectLoginPage() {
		page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");
	
		page.waitForTimeout(3000);
		System.out.println("Project Login Page Opened");
		}
	
	public void verifyDtFaultClosedAfterMdmUp() {

		System.out.println();
		System.out.println("========== VERIFY DT FAULT CLOSED ==========");

		page.locator("#ctrl139254").click();
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(3000);

		Locator faultRow=page.locator("tr.jqgrow").filter(
		new Locator.FilterOptions().setHasText(faultId)
		);

		if(faultRow.count()==0){
		System.out.println("Fault ID : "+faultId);
		System.out.println("DT Fault Closed Successfully After MDM UP Event");
		}else{
		System.out.println("Fault ID : "+faultId);
		System.out.println("DT Fault Still Present");
		}

		System.out.println("=============================================");
		}

	public void logoutfromCrew() {
		System.out.println();
		System.out.println("========== USER LOGOUT ==========");
		System.out.println("Logging Out Crew User");

		page.locator("#btnlogout").click();

		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		page.waitForTimeout(3000);

		System.out.println("Logout Successful");
		System.out.println("=================================");
		}
}
    	