package wboms;




import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.RequestOptions;
import com.microsoft.playwright.options.WaitForSelectorState;
import java.util.ArrayList;
import java.util.List;

public class DtLtMappedUnmappedComplaintClosurePage extends BasePage {
	
	String createdFaultId="";
	String createdLtFaultId="";
	
	List<String> generatedComplaintNumbers = new ArrayList<>();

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
	"CONSUMER_ID":"154022302",            //154022302 madhu  106692718 chatra
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I7K",                 //99I2P dt of chtra        99I7K dt of madhu
	"FEEDER_ID":"0787",              //0783 chatra                   0787 madhu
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
		generatedComplaintNumbers.add(latestComplaintNumber);
		System.out.println("Complaint Number Generated : "+latestComplaintNumber);
	}
		System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	}




public void selectProject() {

page.waitForTimeout(2000);
Locator projectRole=page.locator("text=CCC_CCR_6").last();
projectRole.scrollIntoViewIfNeeded();

projectRole.click();
page.waitForTimeout(4000);
System.out.println("Project Selected"); 
}


public void createDtOutage() {
	System.out.println("-----DT OUTAGE CREATION STARTED-----");
System.out.println();
page.locator("#btncap139367").waitFor();	
page.locator("#btncap139367").click();


	page.waitForSelector("#modalIframe");
	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	popupFrame.locator("#ctrl135672").waitFor(
			new Locator.WaitForOptions().setTimeout(10000)  
			);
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


public void verifyGeneratedComplaintsBeforeUnmapping() {

	page.locator("#btncap139254").click();
	page.locator("div[id='btn_132958_1_All Complaints']").click();
	page.waitForTimeout(3000);

	page.mouse().wheel(0,1500);
	page.waitForTimeout(3000);

	System.out.println("========== VERIFYING GENERATED COMPLAINTS BEFORE UNMAPPING ==========");

	for(String complaintNumber:generatedComplaintNumbers){

		Locator complaintRow=page.locator("tr.jqgrow")
		.filter(new Locator.FilterOptions().setHasText(complaintNumber));

		complaintRow.waitFor();

		Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

		String faultId=visibleCells.nth(7).innerText().trim();

		if(createdFaultId.isEmpty()){
			createdFaultId=faultId;
			System.out.println("Stored Fault ID : "+createdFaultId);
		}

		System.out.println("--------------------------------");
		System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());
		System.out.println("Fault ID : "+faultId);

		String faultType=visibleCells.nth(8).innerText().trim();
		System.out.println("Fault Type : "+faultType);

		String crew=visibleCells.nth(9).innerText().trim();
		System.out.println("Crew : "+crew);

		Assert.assertEquals(faultId,createdFaultId,"All Complaints Should Be Mapped To Same DT Fault");
		Assert.assertEquals(faultType,"DT","Fault Type Mismatch");
		Assert.assertEquals(crew,"Not Assigned","Crew Should Not Be Assigned");
	}

	System.out.println("========== ALL COMPLAINTS VERIFIED ==========");
}
public void verifyDtFaultGridDataBeforeUnmapping() {

	page.waitForTimeout(2000);
	page.locator("#ctrl139254").click();

	System.out.println("========== VERIFYING DT FAULT GRID BEFORE UNMAPPING ==========");

	page.locator("[id='btn_132959_3_DT Fault']").click();
	page.waitForTimeout(2000);

	Locator gridWrapper=page.locator("#innerHTML133635");
	gridWrapper.scrollIntoViewIfNeeded();
	page.waitForTimeout(3000);

	Locator faultRow=page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHasText(createdFaultId));

	faultRow.waitFor();

	Locator visibleCells=faultRow.locator("td:not([style*='display:none'])");

	System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
	System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());

	String faultType=visibleCells.nth(2).innerText().trim();
	System.out.println("Fault Type : "+faultType);
	Assert.assertEquals(faultType,"DT","Fault Type Mismatch");

	System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());

	String crew=visibleCells.nth(4).innerText().trim();
	System.out.println("Crew : "+crew);
	Assert.assertEquals(crew,"Not Assigned","Crew Should Not Be Assigned");

	System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

	int complaintCount=Integer.parseInt(visibleCells.nth(6).innerText().trim());
	System.out.println("No Of Complaints : "+complaintCount);
	Assert.assertEquals(complaintCount,3,"Complaint Count Mismatch");

	System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
	System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
	System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
	System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
	System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
	System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());

	System.out.println("========== DT FAULT GRID VERIFIED SUCCESSFULLY ==========");
}


public void unmapLastComplaintFromDtOutage() {

	System.out.println("========== UNMAPPING COMPLAINT FROM DT OUTAGE ==========");

	Locator faultRow = page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHasText(createdFaultId));

	faultRow.waitFor();
	page.waitForTimeout(2000);

	Locator faultAnalysisButton = faultRow.locator("input[value='Fault Analysis']");
	faultAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	System.out.println("Opening Fault Analysis For Fault ID : " + createdFaultId);
	faultAnalysisButton.click();
	page.waitForTimeout(5000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");
	popupFrame.locator("#ctrl135672").waitFor(
			new Locator.WaitForOptions().setTimeout(15000));

	System.out.println("Fault Analysis Popup Opened");

	popupFrame.locator("#ctrl135672").selectOption("Un-map Complaints");

	page.waitForTimeout(2000);

	Locator checkBoxes = popupFrame.locator("input[id^='ctrl30414_']");

	System.out.println("Total Complaints : " + checkBoxes.count());

	checkBoxes.last().check();

	page.waitForTimeout(1000);

	popupFrame.locator("#ctrl133854").click();

	page.waitForTimeout(3000);

	System.out.println("========== COMPLAINT UNMAPPED SUCCESSFULLY ==========");
	System.out.println();
}

public void verifyDtFaultGridDataAfterUnmapping() {

	page.waitForTimeout(2000);
	page.locator("#ctrl139254").click();

	System.out.println("========== VERIFYING DT FAULT GRID AFTER UNMAPPING ==========");

	page.locator("[id='btn_132959_3_DT Fault']").click();
	page.waitForTimeout(2000);

	Locator gridWrapper=page.locator("#innerHTML133635");
	gridWrapper.scrollIntoViewIfNeeded();
	page.waitForTimeout(3000);

	Locator faultRow=page.locator("tr.jqgrow")
	.filter(new Locator.FilterOptions().setHasText(createdFaultId));

	faultRow.waitFor();

	Locator visibleCells=faultRow.locator("td:not([style*='display:none'])");

	System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
	System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());

	String faultType=visibleCells.nth(2).innerText().trim();
	System.out.println("Fault Type : "+faultType);
	Assert.assertEquals(faultType,"DT");

	System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());

	String crew=visibleCells.nth(4).innerText().trim();
	System.out.println("Crew : "+crew);
	Assert.assertEquals(crew,"Not Assigned");

	System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

	int complaintCount=Integer.parseInt(visibleCells.nth(6).innerText().trim());
	System.out.println("No Of Complaints : "+complaintCount);
	Assert.assertEquals(complaintCount,2,"Complaint Count Should Be 2 After Unmapping");

	System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
	System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
	System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
	System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
	System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
	System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());

	System.out.println("========== DT FAULT GRID VERIFIED AFTER UNMAPPING ==========");
}
public void verifyGeneratedComplaintsAfterUnmapping() {

	page.locator("#btncap139254").click();
	page.waitForTimeout(1000);

	page.locator("div[id='btn_132958_1_All Complaints']").click();
	page.waitForTimeout(3000);

	page.mouse().wheel(0,1500);
	page.waitForTimeout(2000);

	System.out.println();
	System.out.println("========== VERIFYING GENERATED COMPLAINTS AFTER UNMAPPING ==========");

	String unmappedComplaint=generatedComplaintNumbers.get(generatedComplaintNumbers.size()-1);

	for(String complaintNumber:generatedComplaintNumbers){

		Locator complaintRow=page.locator("tr.jqgrow")
		.filter(new Locator.FilterOptions().setHasText(complaintNumber));

		complaintRow.waitFor();

		Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

		System.out.println("------------------------------------------");
		System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());
		System.out.println("CRM ID : "+visibleCells.nth(2).innerText().trim());
		System.out.println("Consumer ID : "+visibleCells.nth(3).innerText().trim());

		String faultType=visibleCells.nth(8).innerText().trim();
		System.out.println("Fault Type : "+faultType);

		System.out.println("Crew : "+visibleCells.nth(9).innerText().trim());
		System.out.println("DT Name : "+visibleCells.nth(10).innerText().trim());

		if(complaintNumber.equals(unmappedComplaint)){
			Assert.assertEquals(faultType,"Not Assigned","Unmapped Complaint Should Be Not Assigned");
			System.out.println("Status : Unmapped");
		}else{
			Assert.assertEquals(faultType,"DT","Remaining Complaint Should Remain Mapped With DT");
			System.out.println("Status : Still Mapped");
		}
	}

	System.out.println();
	System.out.println("========== ALL GENERATED COMPLAINTS VERIFIED SUCCESSFULLY ==========");
}
public void createLtOutageForUnmappedComplaint() {

	System.out.println();
	System.out.println("========== CREATING LT OUTAGE FOR UNMAPPED COMPLAINT ==========");

	String unmappedComplaint = generatedComplaintNumbers.get(generatedComplaintNumbers.size()-1);

	Locator complaintRow = page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHasText(unmappedComplaint));

	complaintRow.waitFor();

	Locator complaintAnalysisButton = complaintRow.locator("input[value='Complaint Analysis']");
	complaintAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	System.out.println("Opening Complaint Analysis For : " + unmappedComplaint);

	complaintAnalysisButton.click();

	page.waitForSelector("#modalIframe");
	page.waitForTimeout(3000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	popupFrame.locator("#ctrl135672").waitFor();

	System.out.println("Selecting Action : Create LT Outage");

	popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");

	popupFrame.locator("#ctrl137954").waitFor();
	popupFrame.locator("#ctrl137954").selectOption("LT");
	
    popupFrame.locator("#ctrl137953").waitFor();
	popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
	page.waitForTimeout(1000);
	
    popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(1000);
   
	System.out.println("-----LT OUTAGE CREATED SUCCESSFULLY-----");

	
}
public void verifyUnmappedComplaintMappedWithLtOutage() {

	page.locator("#btncap139254").click();
	page.waitForTimeout(1000);

	page.locator("div[id='btn_132958_1_All Complaints']").click();
	page.waitForTimeout(3000);

	page.mouse().wheel(0,1500);
	page.waitForTimeout(2000);

	System.out.println();
	System.out.println("========== VERIFYING UNMAPPED COMPLAINT MAPPED WITH LT OUTAGE ==========");

	String unmappedComplaint=generatedComplaintNumbers.get(generatedComplaintNumbers.size()-1);

	Locator complaintRow=page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHasText(unmappedComplaint));

	complaintRow.waitFor();

	Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

	System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());
	System.out.println("Fault ID : "+visibleCells.nth(7).innerText().trim());

	String faultType=visibleCells.nth(8).innerText().trim();
	System.out.println("Fault Type : "+faultType);

	System.out.println("Crew : "+visibleCells.nth(9).innerText().trim());
	System.out.println("DT Name : "+visibleCells.nth(10).innerText().trim());

	Assert.assertEquals(faultType,"LT","Complaint Should Be Mapped With LT Outage");

	System.out.println("========== UNMAPPED COMPLAINT SUCCESSFULLY MAPPED WITH LT OUTAGE ==========");
}

public void closeDtOutageToMaintainTestIndependence() {

	System.out.println();
	System.out.println("========== CLOSING DT OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");

	page.locator("#ctrl139254").click();
	page.waitForTimeout(1000);

	page.locator("div[id='btn_132959_3_DT Fault']").click();
	page.waitForTimeout(3000);

	Locator faultRow=page.locator("tr.jqgrow")
	.filter(new Locator.FilterOptions().setHasText(createdFaultId));

	faultRow.waitFor();

	Locator faultAnalysisButton=faultRow.locator("input[value='Fault Analysis']");
	faultAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);

	System.out.println("Opening Fault Analysis For Fault ID : "+createdFaultId);
	faultAnalysisButton.click();
	page.waitForTimeout(5000);

	FrameLocator popupFrame=page.frameLocator("#modalIframe");

	popupFrame.locator("#ctrl135672").waitFor(
	new Locator.WaitForOptions().setTimeout(10000));

	popupFrame.locator("#ctrl135672").selectOption("Close*");

	popupFrame.locator("#ctrl145811").waitFor();
	popupFrame.locator("#ctrl145811").selectOption("Transformer");

	System.out.println("Closing DT Outage");
	popupFrame.locator("#ctrl133854").click();

	page.waitForTimeout(3000);

	page.waitForSelector("#modal1frame",
	new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));

	page.waitForSelector("#modal1frame",
	new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));

	System.out.println("DT Outage Closed Successfully");
	System.out.println("========== DT OUTAGE CLOSED TO MAINTAIN TEST INDEPENDENCE ==========");
	System.out.println();
}
public void closeLtOutageToMaintainTestIndependence() {

	System.out.println();
	System.out.println("========== CLOSING LT OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");

	page.locator("#ctrl139254").click();
	page.waitForTimeout(1000);

	page.locator("div[id='btn_132959_4_LT Fault']").click();
	page.waitForTimeout(3000);

	Locator latestRow=page.locator("tr.jqgrow").first();
	latestRow.waitFor();

	Locator faultAnalysisButton=latestRow.locator("input[value='Fault Analysis']");
	faultAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);

	System.out.println("Opening Latest LT Fault Analysis");
	faultAnalysisButton.click();
	page.waitForTimeout(5000);

	FrameLocator popupFrame=page.frameLocator("#modalIframe");

	popupFrame.locator("#ctrl135672").waitFor(
	new Locator.WaitForOptions().setTimeout(10000));

	popupFrame.locator("#ctrl135672").selectOption("Close*");

	popupFrame.locator("#ctrl145811").waitFor();
	popupFrame.locator("#ctrl145811").selectOption("Transformer");

	System.out.println("Closing LT Outage");
	popupFrame.locator("#ctrl133854").click();

	page.waitForTimeout(3000);

	page.waitForSelector("#modal1frame",
	new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));

	page.waitForSelector("#modal1frame",
	new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));

	System.out.println("LT Outage Closed Successfully");
	System.out.println("========== LT OUTAGE CLOSED TO MAINTAIN TEST INDEPENDENCE ==========");
	System.out.println();
}}