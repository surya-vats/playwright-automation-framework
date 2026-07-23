package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;

public class ComplaintDashboardValidationPage extends BasePage {
	
	public void selectProject() {

		page.waitForTimeout(5000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(6000);
		System.out.println("Project Selected");
		}
	
	public void readComplaintDashboardCounts() {
		page.waitForTimeout(1000);

		Locator allComplaintsCard=page.locator("div[id*='All Complaints']");
		Locator unassignedComplaintsCard=page.locator("div[id*='Unassigned Complaints']");
		Locator awaitingFaultInfoCard=page.locator("div[id*='Awaiting-Fault Info']");

		String allComplaintsCount=allComplaintsCard.innerText().replaceAll("[^0-9]","").trim();
		String unassignedComplaintsCount=unassignedComplaintsCard.innerText().replaceAll("[^0-9]","").trim();
		String awaitingFaultInfoCount=awaitingFaultInfoCard.innerText().replaceAll("[^0-9]","").trim();
		System.out.println();
		System.out.println("========== COMPLAINT DASHBOARD COUNT ==========");
		System.out.println("All Complaints Count : "+allComplaintsCount);
		System.out.println("Unassigned Complaints Count : "+unassignedComplaintsCount);
		System.out.println("Awaiting Fault Info Count : "+awaitingFaultInfoCount);
		System.out.println("========== COMPLAINT DASHBOARD COUNT READ SUCCESSFULLY ==========");
		System.out.println();
	
		}
	
	String latestComplaintNumber="";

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
	"CONSUMER_ID":"102128628",
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I6B",                        //99I2P
	"FEEDER_ID":"0787",                     //0783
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
	public void refreshDashboard() {
		page.locator("#btncap139254").click();

		
	
		page.waitForTimeout(3000);
		}
	  public void assignCrewToComplaint() {
	    	System.out.println();
	    	
	    	System.out.println("========== ASSIGNING CREW ==========");
	    	
	    	page.locator("div[id*='All Complaints']").click();
	   

	    

	    //	Locator latestRow=page.locator("tr.jqgrow").first();
	    	
	    	Locator latestRow=page.locator("tr.jqgrow").filter(
	    			new Locator.FilterOptions().setHasText(latestComplaintNumber)
	    			);
	    			latestRow.waitFor();

	    			System.out.println("Latest Complaint : "+latestComplaintNumber);
	    			System.out.println("Rows Found : "+latestRow.count());
	    			
	    			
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
	  
	  public void createOutageFromLatestComplaint()		{
		  System.out.println("========== CREATING DT OUTAGE FROM LATEST COMPLAINT ==========");		
		  System.out.println();
		
		  page.locator("div[id*='All Complaints']").click();
		   

		    

	    //	Locator latestRow=page.locator("tr.jqgrow").first();
	    	
	    	Locator latestRow=page.locator("tr.jqgrow").filter(
	    			new Locator.FilterOptions().setHasText(latestComplaintNumber)
	    			);
	    			latestRow.waitFor();

	    			System.out.println("Latest Complaint : "+latestComplaintNumber);
	    			System.out.println("Rows Found : "+latestRow.count());
	    	Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
	    	complaintAnalysisButton.scrollIntoViewIfNeeded();
	    	page.waitForTimeout(2000);
	    	System.out.println("Opening Complaint Analysis"); 
	    	complaintAnalysisButton.click();
	    	page.waitForTimeout(5000);
	    	System.out.println("Complaint Analysis Opened");
	    	
	    	
			FrameLocator popupFrame=page.frameLocator("#modalIframe");
			popupFrame.locator("#ctrl135672").waitFor();
					
			popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
			
			popupFrame.locator("#ctrl137954").waitFor();
			popupFrame.locator("#ctrl137954").selectOption("DT");


			popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
			page.waitForTimeout(3000);
			
			popupFrame.locator("#ctrl137952").waitFor();
			popupFrame.locator("#ctrl137952").selectOption("PUBALI VODAFONE TOWER");


			popupFrame.locator("#ctrl133854").click();
			page.waitForTimeout(5000);
		   
			System.out.println("DT Outage Created Successfully");
			System.out.println("========== DT OUTAGE CREATION COMPLETED ==========");
		}
		public void closeDtOutageToMaintainTestIndependence() {
			System.out.println();
			System.out.println("==========CLOSING DT OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
			
		
			
			page.locator("div[id*='btn_132959_3_DT Fault']").waitFor();	

			page.locator("div[id*='btn_132959_3_DT'][id*='Fault']").click();
			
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
			page.waitForTimeout(3000);
			page.waitForSelector("#modal1frame",
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));
			page.waitForSelector("#modal1frame",
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));
			System.out.println("DT Outage Closed Successfully");
			
			System.out.println("==========CLOSED DT OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
			System.out.println();}

}
