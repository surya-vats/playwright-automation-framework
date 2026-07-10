package wboms;



import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.testng.Assert;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
public class LtCccOutageComplaintAutoClosurePage extends BasePage {
	


	String firstComplaintNumber="";
	String secondComplaintNumber="";
	String createdFaultId="";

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
	"FEEDER_ID":"0787",  //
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
public void createLtOutageFromComplaint() { 

System.out.println();
System.out.println("========== CREATE LT OUTAGE ==========");

Locator complaintRow=page.locator("tr.jqgrow").filter(
new Locator.FilterOptions().setHasText(latestComplaintNumber)
);

complaintRow.waitFor();

Locator complaintAnalysisButton=complaintRow.locator("input[value='Complaint Analysis']");
complaintAnalysisButton.scrollIntoViewIfNeeded();

page.waitForTimeout(2000);

System.out.println("Opening Complaint Analysis");

complaintAnalysisButton.click();

page.waitForTimeout(3000);

System.out.println("Complaint Analysis Opened");
FrameLocator popupFrame=page.frameLocator("#modalIframe");
popupFrame.locator("#ctrl135672").waitFor(
		new Locator.WaitForOptions().setTimeout(10000)
		);
popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");

popupFrame.locator("#ctrl137954").waitFor();
popupFrame.locator("#ctrl137954").selectOption("LT");


popupFrame.locator("#ctrl137953").waitFor();
popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");

popupFrame.locator("#ctrl133854").waitFor(
new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
);
popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();



popupFrame.locator("#ctrl133854").click();
//page.waitForSelector("#modalIframe",
//		new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));
//page.waitForSelector("#modalIframe",
//		new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));
System.out.println("OUTAGE CREATED FROM COMPLAINT");
}

public void verifyLatestLtFaultGridData() {
	page.locator("#ctrl139254").click();

System.out.println("========== VERIFYING LATEST LT FAULT GRID DETAILS ==========");

page.waitForTimeout(2000);
page.locator("div[id='btn_132959_4_LT Fault']").click();
page.waitForTimeout(2000);
page.mouse().wheel(0,1500);
Locator latestRow=page.locator("tr.jqgrow").first();
Locator visibleCells=latestRow.locator("td:not([style*='display:none'])");

System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());
System.out.println("Fault Type : "+visibleCells.nth(2).innerText().trim());
System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

String noOfComplaints=visibleCells.nth(6).innerText().trim();
System.out.println("No Of Complaints : "+noOfComplaints);
Assert.assertEquals(noOfComplaints,"1","All Complaints Not Mapped To LT Outage");

System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());

System.out.println();}


public void closeLtOutageFromFaultAnalysis() { 
	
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
popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(15000));
System.out.println("Fault Analysis Popup Opened");
popupFrame.locator("#ctrl135672").selectOption("Close*");
popupFrame.locator("#ctrl145811").waitFor();
popupFrame.locator("#ctrl145811").selectOption("Transformer");
popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
page.waitForTimeout(2000);
popupFrame.locator("#ctrl133854").click();
page.waitForTimeout(5000);
System.out.println("==========LT OUTAGE CLOSED SUCCESSFULLY  ==========");
System.out.println();
}


public void verifyComplaintAutoClosedAfterLtOutageClosure() {
System.out.println("========== VERIFYING COMPLAINT AUTO CLOSED AFTER LT OUTAGE CLOSURE ==========");
page.locator("#ctrl139254").click();
page.waitForTimeout(2000);
page.locator("div[id='btn_132958_1_All Complaints']").click();
page.waitForTimeout(2000);
page.mouse().wheel(0,1500);
page.waitForTimeout(3000);
Locator closedComplaint=page.locator("tr.jqgrow").filter(
new Locator.FilterOptions().setHasText(latestComplaintNumber)
);
if(closedComplaint.count()==0){
System.out.println("Complaint Number : "+latestComplaintNumber);
System.out.println("Complaint "+latestComplaintNumber+" Not Found In Grid");
System.out.println("YES Complaint "+latestComplaintNumber+" Successfully Auto Closed With LT Outage Closure");
System.out.println();
}else{
System.out.println("Complaint Number : "+latestComplaintNumber);
System.out.println("Complaint "+latestComplaintNumber+" Still Present In Grid");
System.out.println("Complaint "+latestComplaintNumber+" NOT Closed");
Assert.fail("Complaint "+latestComplaintNumber+" Still Present In Grid After LT Outage Closure");
}
}



}
