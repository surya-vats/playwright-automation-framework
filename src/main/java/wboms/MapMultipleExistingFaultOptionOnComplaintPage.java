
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
import java.util.ArrayList;
import java.util.List;

public class MapMultipleExistingFaultOptionOnComplaintPage extends BasePage {
	
	
	List<String> complaintNumbers=new ArrayList<>();
	String latestComplaintNumber="";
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
	"CONSUMER_ID":"154022302",      //
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I7K" ,       
	"FEEDER_ID":"0787",//0783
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
		complaintNumbers.add(latestComplaintNumber);
		System.out.println("Complaint Number Generated : "+latestComplaintNumber);
	}

	System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	} 
	
	public void selectProject() {

		page.waitForTimeout(1000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
		}
	public void verifyLatestComplaintsFromGridBeforeMapping() {
		page.locator("div[id='btn_132958_1_All Complaints']").click();
		page.waitForTimeout(1000);
		page.mouse().wheel(0,1500);
		page.waitForTimeout(1000);
		Locator complaintRow=page.locator("tr.jqgrow").filter(
		new Locator.FilterOptions().setHasText(latestComplaintNumber)
		);
		System.out.println("Latest Complaint Number = "+latestComplaintNumber);
		complaintRow.waitFor();
		Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");
		System.out.println();
		System.out.println("========== SEARCHING LATEST COMPLAINT BEFORE MAPPING ==========");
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
		public void verifyDtFaultGridDataBeforeMapping() {
			page.waitForTimeout(2000);
			page.locator("#ctrl139254").click();
			System.out.println(">>Opening DT Fault Grid");
			page.locator("[id='btn_132959_3_DT Fault']").click();
			page.waitForTimeout(2000);
			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.scrollIntoViewIfNeeded();
			page.waitForTimeout(3000);
			page.locator("tr.jqgrow").first().waitFor();
			System.out.println("========== DT FAULT GRID DATA BEFORE MAPPING ==========");
			Locator firstRow=page.locator("tr.jqgrow").first();
			Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");
			System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
			createdFaultId=visibleCells.nth(1).innerText().trim();
			System.out.println("Fault ID : "+createdFaultId);
			String faultType=visibleCells.nth(2).innerText().trim();
			System.out.println("Fault Type : "+faultType);
			
			Assert.assertEquals(faultType,"DT","Fault Type Mismatch");
			System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
			String crewName=visibleCells.nth(4).innerText().trim();
			System.out.println("Crew : "+crewName);
			
			Assert.assertEquals(crewName,"Not Assigned","Crew Already Assigned Before Mapping");
			System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
			String noOfComplaints=visibleCells.nth(6).innerText().trim();
			System.out.println("No Of Complaints : "+noOfComplaints);
			
			Assert.assertEquals(noOfComplaints,"0","Complaint Already Mapped With DT Fault");
			System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
			String impactedDt=visibleCells.nth(8).innerText().trim();
			System.out.println("Impacted DT : "+impactedDt);
			Assert.assertEquals(impactedDt,"1","Impacted DT Count Mismatch");
			System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
			System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
			System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
			System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
			System.out.println();
		}
		
		public void assignCrewToDtOutage() {
			System.out.println();
			System.out.println("========== ASSIGNING CREW TO DT OUTAGE ==========");

		
			Locator faultRow=page.locator("tr.jqgrow").filter(
			new Locator.FilterOptions().setHasText(createdFaultId));
			faultRow.waitFor();

			Locator faultAnalysisButton=faultRow.locator("input[value='Fault Analysis']");
			faultAnalysisButton.scrollIntoViewIfNeeded();
			page.waitForTimeout(2000);

			System.out.println("Opening Fault Analysis For Fault ID : "+createdFaultId);
			faultAnalysisButton.click();
			page.waitForTimeout(5000);

			FrameLocator popupFrame=page.frameLocator("#modalIframe");

			Locator actionDropdown=popupFrame.locator("#ctrl135672");
			actionDropdown.waitFor();
			actionDropdown.selectOption("Allocate VAN");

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

			Assert.assertTrue(crewFound,"Crew Not Found : Ankit LT Van");

			Locator submitButton=popupFrame.locator("#ctrl133854");
			submitButton.scrollIntoViewIfNeeded();

			System.out.println("Clicking Submit Button");
			submitButton.click();
			page.waitForTimeout(3000);

			System.out.println("Crew Assigned Successfully To DT Outage");
			System.out.println("========== CREW ASSIGNMENT TO DT OUTAGE COMPLETED ==========");
			}
		public void mapMultipleComplaintsWithExistingFault() {

			System.out.println();
			System.out.println("========== MAPPING MULTIPLE COMPLAINTS WITH EXISTING FAULT ==========");

			for(String complaintNumber:complaintNumbers){

				page.locator("#ctrl139254").click();
				page.waitForTimeout(2000);

				page.locator("div[id='btn_132958_1_All Complaints']").click();
				page.waitForTimeout(3000);

				page.mouse().wheel(0,1500);
				page.waitForTimeout(2000);

				Locator complaintRow=page.locator("tr.jqgrow").filter(
						new Locator.FilterOptions().setHasText(complaintNumber));

				complaintRow.waitFor();

				System.out.println("--------------------------------------");
				System.out.println("Opening Complaint Analysis : "+complaintNumber);

				Locator complaintAnalysisButton=complaintRow.locator("input[value='Complaint Analysis']");
				complaintAnalysisButton.scrollIntoViewIfNeeded();
				page.waitForTimeout(2000);

				complaintAnalysisButton.click();

				page.waitForTimeout(5000);

				FrameLocator popupFrame=page.frameLocator("#modalIframe");

				popupFrame.locator("#ctrl135672").waitFor(
						new Locator.WaitForOptions().setTimeout(10000));

				popupFrame.locator("#ctrl135672").selectOption("Map Existing Fault");

				Locator faultRow=popupFrame.locator("tr.jqgrow")
						.filter(new Locator.FilterOptions().setHasText(createdFaultId));

				faultRow.waitFor();

				Locator selectButton=faultRow.locator("input[value='Select']");
				selectButton.scrollIntoViewIfNeeded();
				page.waitForTimeout(2000);

				System.out.println("Selecting Existing DT Fault : "+createdFaultId);

				selectButton.click();

				page.waitForTimeout(2000);

				popupFrame.locator("#ctrl133854").click();

				page.waitForTimeout(3000);

				System.out.println("Complaint Mapped Successfully : "+complaintNumber);
			}

			System.out.println("--------------------------------------");
			System.out.println("========== MULTIPLE COMPLAINTS MAPPED WITH EXISTING FAULT ==========");
			System.out.println();
		}
		
		
		public void verifyLatestComplaintsFromGridAfterMapping() {

			page.locator("div[id='btn_132958_1_All Complaints']").click();
			page.waitForTimeout(1000);

			page.mouse().wheel(0,1500);
			page.waitForTimeout(1000);

			System.out.println();
			System.out.println("========== VERIFYING MULTIPLE COMPLAINTS AFTER MAPPING ==========");

			for(String complaintNumber:complaintNumbers){

				Locator complaintRow=page.locator("tr.jqgrow").filter(
						new Locator.FilterOptions().setHasText(complaintNumber));

				complaintRow.waitFor();

				Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

				String actualFaultId=visibleCells.nth(7).innerText().trim();
				String actualFaultType=visibleCells.nth(8).innerText().trim();
				String crewName=visibleCells.nth(9).innerText().trim();

				System.out.println("--------------------------------------");
				System.out.println("Complaint Number : "+complaintNumber);
				System.out.println("Expected Fault ID : "+createdFaultId);
				System.out.println("Actual Fault ID : "+actualFaultId);
				System.out.println("Fault Type : "+actualFaultType);
				System.out.println("Crew : "+crewName);

				Assert.assertEquals(actualFaultId,createdFaultId,"Complaint Is Not Mapped With Expected DT Fault");
				Assert.assertEquals(actualFaultType,"DT","Complaint Fault Type Is Not DT");
				Assert.assertEquals(crewName,"Ankit LT Van","Crew Not Auto Populated");
			}

			System.out.println("--------------------------------------");
			System.out.println("All Complaints Successfully Mapped With Existing DT Fault");
			System.out.println();
		}
		
		public void verifyDtFaultGridDataAfterMapping() {

			page.waitForTimeout(2000);
			page.locator("#ctrl139254").click();

			System.out.println(">>Opening DT Fault Grid");

			page.locator("[id='btn_132959_3_DT Fault']").click();
			page.waitForTimeout(2000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();
			gridWrapper.scrollIntoViewIfNeeded();
			page.waitForTimeout(3000);

			Locator faultRow=page.locator("tr.jqgrow").filter(
					new Locator.FilterOptions().setHasText(createdFaultId));

			faultRow.waitFor();

			System.out.println("========== DT FAULT GRID DATA AFTER MAPPING ==========");

			Locator visibleCells=faultRow.locator("td:not([style*='display:none'])");

			System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());

			String faultId=visibleCells.nth(1).innerText().trim();
			System.out.println("Fault ID : "+faultId);
			Assert.assertEquals(faultId,createdFaultId,"Fault ID Mismatch");

			String faultType=visibleCells.nth(2).innerText().trim();
			System.out.println("Fault Type : "+faultType);
			Assert.assertEquals(faultType,"DT","Fault Type Mismatch");

			System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());

			String crewName=visibleCells.nth(4).innerText().trim();
			System.out.println("Crew : "+crewName);
			Assert.assertEquals(crewName,"Ankit LT Van","Crew Mismatch");

			System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());

			String noOfComplaints=visibleCells.nth(6).innerText().trim();
			System.out.println("No Of Complaints : "+noOfComplaints);
			Assert.assertEquals(noOfComplaints,"3","All Complaints Not Mapped To DT Fault");

			System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
			System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
			System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
			System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
			System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
			System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());

			System.out.println();
		}
		public void closeDtOutageToMaintainTestIndependence() {
			System.out.println();
			System.out.println("========== CLOSING DT OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");

			page.locator("#ctrl139254").click();
			System.out.println(">>Opening DT Fault Grid");
			page.locator("[id='btn_132959_3_DT Fault']").click();
			page.waitForTimeout(2000);

			Locator faultRow=page.locator("tr.jqgrow").filter(
					new Locator.FilterOptions().setHasText(createdFaultId));
			faultRow.waitFor();

			Locator faultAnalysisButton=faultRow.locator("input[value='Fault Analysis']");
			faultAnalysisButton.scrollIntoViewIfNeeded();
			page.waitForTimeout(2000);

			System.out.println("Opening Fault Analysis");
			faultAnalysisButton.click();
			page.waitForTimeout(3000);

			FrameLocator popupFrame=page.frameLocator("#modalIframe");

			popupFrame.locator("#ctrl135672").waitFor(
					new Locator.WaitForOptions().setTimeout(10000));
			popupFrame.locator("#ctrl135672").selectOption("Close*");

			popupFrame.locator("#ctrl145811").waitFor();
			popupFrame.locator("#ctrl145811").selectOption("Transformer");

			popupFrame.locator("#ctrl133854").click();
			page.waitForTimeout(3000);

			System.out.println("DT Outage Closed Successfully");
			System.out.println("========== CLOSED DT OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");
			System.out.println();
		}}
		