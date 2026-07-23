package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.testng.Assert;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;

public class ComplaintToOutageCrewSyncPage extends BasePage {
	
	private String faultId;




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
"CONSUMER_ID":"154022302",  //154022302 madhu  106692718 chatra
"CONSUMER_NAME":"ankit mehta",
"CRM_ID":"CRM101",        
"DT_ID":"99I7K",   //99I2P dt of chtra        99I7K dt of madhu
"FEEDER_ID":"0787", //0783 chatra                   0787 madhu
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
	


	page.waitForTimeout(1000);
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
	String complaintNumber=visibleCells.nth(1).innerText().trim();
	System.out.println("Complaint Number : "+complaintNumber);

	Assert.assertEquals(complaintNumber,latestComplaintNumber);
	System.out.println("Complaint Number Matched Between API And Control Room Grid : "+latestComplaintNumber);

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
       	public void verifyComplaintNumberInCrewDashboard() {
       		System.out.println();
       		System.out.println("========== VERIFYING COMPLAINT NUMBER IN CREW DASHBOARD ==========");

       		String consumerGridText=page.locator("text=Consumer Details")
       		.locator("xpath=ancestor::div[contains(@class,'ui-jqgrid-view')]")
       		.innerText();

       		System.out.println("Consumer Grid Data :");
       		System.out.println(consumerGridText);

       		System.out.println("Expected Complaint Number : "+latestComplaintNumber);

       		Assert.assertTrue(
       		consumerGridText.contains(latestComplaintNumber),
       		"Complaint Number Not Found In Consumer Details Grid"
       		);

       		System.out.println("PASS : Complaint Number Found In Consumer Details Grid");
       		System.out.println("========== VERIFIED COMPLAINT NUMBER IN CREW DASHBOARD  SUCCESSFULLY ==========");
       		System.out.println();
       		}
       	
       	public void logoutCrewUser() {

       		System.out.println();
       		System.out.println("========== CREW LOGOUT ==========");

       		page.locator("#usericon").click();
       		page.waitForTimeout(2000);

       		page.locator("#btnlogout").click();
       		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
       		page.waitForTimeout(3000);

       		System.out.println("Crew Logout Done");

       		}
       	public void createDtOutage() {
       	 	System.out.println();
       	    System.out.println("========== Creating DT Outage ==========  ");
      
       	
    	page.locator("div[id='btn_132958_1_All Complaints']").click();
    	

    	page.mouse().wheel(0,1500);
    	page.waitForTimeout(3000);
       		
       		Locator latestRow=page.locator("tr.jqgrow").first();
       		Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
       		complaintAnalysisButton.scrollIntoViewIfNeeded();
       		page.waitForTimeout(2000);
       		System.out.println("Opening Complaint Analysis");
       		complaintAnalysisButton.click();
       		page.waitForLoadState();
       		page.waitForTimeout(5000);
       		
       		System.out.println("Complaint Analysis Opened");
       		page.waitForSelector("#modalIframe");
       		FrameLocator popupFrame=page.frameLocator("#modalIframe");
       		popupFrame.locator("#ctrl135672").waitFor(
       				new Locator.WaitForOptions().setTimeout(10000)
       				);
       		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
       		
       		popupFrame.locator("#ctrl137954").waitFor();
       		popupFrame.locator("#ctrl137954").selectOption("DT");


       	   popupFrame.locator("#ctrl137953").waitFor();
   		popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
   		page.waitForTimeout(3000);
   		popupFrame.locator("#ctrl137952").waitFor();
   		popupFrame.locator("#ctrl137952").selectOption("DHAMATI DTW");
   	    popupFrame.locator("#ctrl133854").click();
   		page.waitForTimeout(3000);
   	   
   		System.out.println("-----DT OUTAGE CREATED SUCCESSFULLY-----");
       	 System.out.println("========== CREATED DT Outage SUCCESSFULLY ==========  ");
      	System.out.println();
       	}
       	
       	public void verifyDtFaultGridData() {
       	 	System.out.println();
       	    System.out.println("========== VERIFING DT FAULT GRID DATA ==========  ");

       		page.waitForTimeout(2000);

       		page.locator("#ctrl139254").click();
       		System.out.println(">>Opening DT Fault Grid");
       		page.locator("[id='btn_132959_3_DT Fault']").click();
       		page.waitForTimeout(2000);

       		Locator gridWrapper=page.locator("#innerHTML133635");
       		gridWrapper.scrollIntoViewIfNeeded();
       		page.waitForTimeout(3000);

       		page.locator("tr.jqgrow").first().waitFor();

       		Locator firstRow=page.locator("tr.jqgrow").first();
       		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");

       		faultId=visibleCells.nth(1).innerText().trim();

       		System.out.println("Stored Fault ID : "+faultId);
       	 System.out.println("========== VERIFIED DT FAULT GRID DATA ==========  ");
       	 	System.out.println();
       		}
       	
       	public void assignCrewToOutage() {
       	  System.out.println("========== CREW ASSIGNMENT STARTED ==========");
       		
       
       	
       		
       		
       		
       		Locator latestRow=page.locator("tr.jqgrow").first();
       		Locator complaintAnalysisButton=latestRow.locator("input[value='Fault Analysis']");
       		complaintAnalysisButton.scrollIntoViewIfNeeded();
       		page.waitForTimeout(2000);
       		System.out.println("Opening Fault Analysis");
       		complaintAnalysisButton.click();
       		page.waitForTimeout(5000);
       		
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
        	     	System.out.println();
        	    }
       	
       	public void verifyOutageMappedInCrewDashboard() {
       		System.out.println("========== VERIFY OUTAGE IN CREW DASHBOARD ==========");

       		page.locator("#btn_135373_2_Outages").waitFor();
       		page.locator("#btn_135373_2_Outages").click();
       		page.waitForTimeout(5000);

       		System.out.println("Current URL : "+page.url());

       		Locator dtFault=page.locator("[id='btn_136250_5_DT Fault']");
       		System.out.println("DT Fault Count : "+dtFault.count());

       		dtFault.waitFor();
       		dtFault.click();
       		page.waitForTimeout(3000);

       		page.locator("#button_26602_1").waitFor();
       		page.locator("#button_26602_1").click();
       		page.waitForTimeout(5000);

       		String outageGridText=page.locator("#gview_tbl149903").innerText();

       		System.out.println("Expected Fault ID : "+faultId);
       		System.out.println("Grid Data : ");
       		System.out.println(outageGridText);

       		Assert.assertTrue(
       		outageGridText.contains(faultId),
       		"Fault ID Not Found In Complaint Counts Grid"
       		);

       		System.out.println("PASS : Fault ID Found In Complaint Counts Grid");
       		System.out.println("========== OUTAGE VERIFICATION COMPLETED ==========");
       		}
       	
    	public void closeDtOutageToMaintainTestIndependence() {
			System.out.println();
			System.out.println("==========CLOSING DT OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
			
		
			
			page.locator("#ctrl133464").waitFor();	

			page.locator("#ctrl133464").selectOption("Outage Analysis");
			page.locator("#ctrl139062").waitFor();
			page.locator("#ctrl139062").click();
			
			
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
		
			System.out.println("DT Outage Closed Successfully");
			
			System.out.println("==========CLOSED DT OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
			System.out.println();}

}