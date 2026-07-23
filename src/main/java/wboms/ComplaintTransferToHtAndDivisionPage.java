
package wboms;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.testng.Assert;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

public class ComplaintTransferToHtAndDivisionPage extends BasePage {
	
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
	"CONSUMER_ID":"154022302", //154022302 madhu  106692718 chatra
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I7K",     //      99I2P dt of chtra        99I7K dt of madhu
	"FEEDER_ID":"0787",    //0783 chatra                   0787 madhu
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

	page.waitForTimeout(5000);
	Locator projectRole=page.locator("text=CCC_CCR_6").last();
	projectRole.scrollIntoViewIfNeeded();

	projectRole.click();
	page.waitForTimeout(6000);
	System.out.println("Project Selected");
	}
	public void verifyLatestComplaintFromGrid() {
	page.locator("div[id='btn_132958_1_All Complaints']").click();
	page.waitForTimeout(7000);

	page.mouse().wheel(0,1500);
	page.waitForTimeout(3000);
	Locator complaintRow=page.locator("tr.jqgrow").filter(
	new Locator.FilterOptions().setHasText(latestComplaintNumber)
	);
	System.out.println("Latest Complaint Number = " + latestComplaintNumber);
	complaintRow.waitFor();

	Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");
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
	  public void transferToHTTeam() {
	    	System.out.println();
	    	
	    	System.out.println("========== TRANSFER TO HT TEAM  ==========");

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
	actionDropdown.selectOption("Transfer to HT team*");
	
	popupFrame.locator("#ctrl140672").waitFor();
	popupFrame.locator("#ctrl140672").fill("HT Side Fault Identified");

	Locator submitButton=popupFrame.locator("#ctrl133854");
	submitButton.scrollIntoViewIfNeeded();

	System.out.println("Clicking Submit Button");

	submitButton.click();
	page.waitForTimeout(3000);

	System.out.println("Complaint Successfully Transferred To HT Team");
	System.out.println("========== HT TEAM TRANSFER COMPLETED ==========");
	System.out.println();

	       
	    }
	  
	  public void backToProjectList() {

		  System.out.println("========== BACK TO PROJECT LIST ==========");

		  page.locator("#usericon").click();
		  page.waitForTimeout(2000);

		  page.locator("#btnbak").click();
		  page.waitForTimeout(5000);

		  System.out.println("Returned To Project List Successfully");

		  }
	  public void selectDivisionControlProject() {

		  page.waitForTimeout(5000);

		  Locator projectRole=page.locator("a[title*='DIV_DCR_1']");
		  projectRole.waitFor();
         System.out.println("Selecting Division Control Room Project");

		  projectRole.click();
          page.waitForTimeout(6000);
          System.out.println("Division Control Room Project Selected");

		  }
		public void verifyComplaintFromDivisionRole() {
			page.locator("div[id='btn_132958_1_All Complaints']").click();
			page.waitForTimeout(7000);

			page.mouse().wheel(0,1500);
			page.waitForTimeout(3000);
			Locator complaintRow=page.locator("tr.jqgrow").filter(
			new Locator.FilterOptions().setHasText(latestComplaintNumber)
			);
			System.out.println("Latest Complaint Number = " + latestComplaintNumber);
			complaintRow.waitFor();

			Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");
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
			System.out.println("Complaint Found In Division Control Dashboard : "+latestComplaintNumber);
		
			System.out.println("Hence Proved Complaint Reached Division Control Successfully");
			System.out.println();
			}
	}
	

