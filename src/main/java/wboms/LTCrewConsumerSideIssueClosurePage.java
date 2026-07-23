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
public class LTCrewConsumerSideIssueClosurePage extends BasePage {
	
	


	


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
//"http://13.233.23.54/wbomsstage/api/AppsavyRestService/PushdataJSONClient",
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

public void complaintConsumerSideIssueFlow() {
	
	System.out.println("========== CREW ACTION CONSUMER SIDE ISSUE ==========");
	
	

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

public void logoutCrewUser() {
	System.out.println("Logging out Crew user");
	page.locator("#usericon").click();
	page.locator("#btnlogout").click();
	page.waitForLoadState(LoadState.DOMCONTENTLOADED);
	page.waitForTimeout(3000);
	System.out.println("Logout done");
}

public void verifyComplaintClosedAfterConsumerSideIssueClosure() {
page.navigate("https://wboms.appsavy.com/");
page.waitForLoadState(LoadState.DOMCONTENTLOADED);
page.locator("input[placeholder='UserID']").type("9992233321",new Locator.TypeOptions().setDelay(100));
page.locator("input[placeholder='Password']").type("Ankitmehta@123",new Locator.TypeOptions().setDelay(100));
page.locator("#btnlogin").click();
System.out.println("========== VERIFYING COMPLAINT CLOSURE AFTER CONSUMER SIDE ISSUE ACTION ==========");
page.waitForTimeout(3000);
Locator projectRole=page.locator("text=CCC_CCR_6").last();
projectRole.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);
projectRole.click();
page.waitForTimeout(2000);
page.locator("div[id='btn_132958_1_All Complaints']").click();
page.waitForTimeout(3000);
page.mouse().wheel(0,1500);
page.waitForTimeout(3000);
Locator closedComplaint=page.locator("tr.jqgrow").filter(
new Locator.FilterOptions().setHasText(latestComplaintNumber)
);
if(closedComplaint.count()==0){
System.out.println("Complaint Number : "+latestComplaintNumber);
System.out.println("Complaint "+latestComplaintNumber+" Not Found In Active Grid");
System.out.println("YES Complaint "+latestComplaintNumber+" Successfully Closed With Consumer Side Issue Action");
System.out.println();
}else{
System.out.println("Complaint Number : "+latestComplaintNumber);
System.out.println("Complaint "+latestComplaintNumber+" Still Present In Active Grid");
System.out.println("Complaint "+latestComplaintNumber+" NOT Closed With Consumer Side Issue Action");
Assert.fail("Complaint "+latestComplaintNumber+" Still Present In Active Grid After Consumer Side Issue Closure");
}
}}