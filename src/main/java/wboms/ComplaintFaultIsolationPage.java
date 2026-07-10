package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.RequestOptions;

public class ComplaintFaultIsolationPage extends BasePage {
	
	public void selectProject() {

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=DIV_DCR_1").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);  
		System.out.println("Project Selected");
		}
	
	public void elevanKvOutage() {
		System.out.println();
		System.out.println("-----11 OUTAGE CREATION STARTED-----");

	page.locator("#btncap139367").waitFor();	
	page.locator("#btncap139367").click();


		page.waitForSelector("#modalIframe");
		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(
				new Locator.WaitForOptions().setTimeout(10000)
				);
		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
		
		popupFrame.locator("#ctrl137954").waitFor();
		popupFrame.locator("#ctrl137954").selectOption("11 KV");
		popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
		page.waitForTimeout(2000);
	    popupFrame.locator("#ctrl137953").waitFor();
		popupFrame.locator("#ctrl137953").selectOption("CHATRA 11 KV");
		 popupFrame.locator("#ctrl133854").waitFor();
			popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);
	

	   
		System.out.println("-----11 KV OUTAGE CREATED SUCCESSFULLY-----");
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
	"SID":"444",
	"CCC_ID":"3154206",
	"COMPLAINT_SUB_TYPE_CODE":"WB_ORSN",
	"COMPLAINT_TYPE_CODE":"101",
	"CONNECTION_STATUS":"ok",
	"CONSUMER_ID":"154265592",
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I2R",                        //99I2P
	"FEEDER_ID":"0783",                     //0783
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
	
	public void backToProjectList() {
		page.waitForTimeout(2000);

		System.out.println("Clicking User Icon");
		page.locator("#usericon").click();
		page.waitForTimeout(2000);

		System.out.println("Clicking Back To Project List");
		page.locator("#btnbak").click();
		page.waitForTimeout(3000);

		System.out.println("Successfully Navigated To Project List");
	}
	
	public void cccProject() {

		page.waitForTimeout(5000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(6000);
		System.out.println("Project Selected");
		}



	public void verifyLatestComplaintFromGrid() {
		page.reload();
		page.locator("#ctrl139254").click();
	page.locator("div[id='btn_132958_1_All Complaints']").click();
	page.waitForTimeout(3000);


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
	
	public void elevanKvFaultGridData() {
		
		System.out.println();
			System.out.println("========== OPENING 11KV FAULT GRID ==========");
	
		page.waitForTimeout(2000);
		
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11 Fault Grid");
		page.locator("[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(1000);
	 
	Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
	    page.waitForTimeout(1000);
	 
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("11 FAULT GRID DATA");
	 
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
		System.out.println("========== 11KV FAULT GRID DETAILS ==========");
	 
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
		
		System.out.println("==========11KV FAULT GRID DATA READ SUCCESSFULLY==========");

		System.out.println();

		}
	public void isolateFaultFromElevenKv() {
		
		System.out.println();

		System.out.println("========== 11KV FAULT ISOLATION STARTED ==========");

		page.locator("#ctrl139254").click();
		System.out.println("Opening Fault Dashboard");

		page.locator("[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(2000);

		Locator firstRow=page.locator("tr.jqgrow").first();

		System.out.println("Opening Fault Analysis");
		firstRow.locator("input[value='Fault Analysis']").click();
		page.waitForTimeout(3000);

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		System.out.println("Selecting Isolate Fault");
		popupFrame.locator("#ctrl135672").selectOption("Isolate Fault");
		
		
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		page.waitForTimeout(3000);
    Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
		map.hover();
		System.out.println("Zooming In On GIS Map");
	
		System.out.println("GIS Map Zoomed Successfully");

		Locator dtAsset= page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("888-DT-0783-99I2R-PAPILA"));
		dtAsset.scrollIntoViewIfNeeded();
		System.out.println("Total DT Assets Found : "+dtAsset.count());

		dtAsset.click(); 
		page.waitForTimeout(2000);
		System.out.println("DT Asset Selected Successfully");

		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		System.out.println();
				
				
		System.out.println("Clicking Submit");
		popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);

		System.out.println("Fault Isolated Successfully");
		
		System.out.println("==========11KV FAULT ISOLATION COMPLETED==========");
	
		System.out.println();
	}
	
	public void dtFaultGridData() {
		page.waitForTimeout(2000);
		System.out.println();

		System.out.println("========== OPENING DT FAULT GRID ==========");
		
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening DT Fault Grid");
		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(1000);
	 
	Locator gridWrapper=page.locator("#innerHTML133635");
		gridWrapper.scrollIntoViewIfNeeded();
	    page.waitForTimeout(1000);
	 
		page.locator("tr.jqgrow").first().waitFor();
		System.out.println("DT FAULT GRID DATA");
	 
		Locator firstRow=page.locator("tr.jqgrow").first();
		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
		System.out.println("========== DT FAULT GRID DETAILS ==========");
	 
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
		
	
	System.out.println("========== DT FAULT GRID DATA READ SUCCESSFULLY ==========");

	System.out.println();
}
	
	public void closeOutageToMaintainTestIndependence() {
		System.out.println();
		System.out.println("==========CLOSING  OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
		
	page.waitForTimeout(2000);
		
		page.locator("#ctrl139254").click();
		System.out.println(">>Opening 11KV Fault Grid");
		page.locator("[id='btn_132959_2_11KV Fault']").click();	
		page.waitForTimeout(1000);
		
		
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
	
		System.out.println(" Outage Closed Successfully");
		
		System.out.println("==========CLOSED 11 OUTAGE TO MAINTAIN TEST INDEPENDENCE  ==========");
		System.out.println();}

}
