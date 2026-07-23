package wboms;


import org.testng.Assert;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
import io.restassured.path.json.JsonPath;

import io.restassured.response.Response;


 
public class HTcomplaintClosureByConsumerSideIssueActionPage extends BaseTest{

	String complaintNumberfromGrid ;

	 String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="156054357";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I9G";

	  String feederId="0783";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

	public HTcomplaintClosureByConsumerSideIssueActionPage(Page page) {

		this.page=page;

	}

	public void createComplaintAPI() throws InterruptedException {

		System.out.println("testing.........");

//		createComplaint();

		Response apiResponse=pushComplaintData(sid, 

                cccId, 

                subTypeCode, 

                typeCode, 

                connectionStatus, 

                consumerId, 

                consumerName, 

                crmId, 

                dtId, 

                feederId, 

                landmark, 

                mobileNumber, 

                poleID, 

                remarks, 

                timeStamp);

	// 2. Print the response body nicely formatted

    System.out.println("API Response Body:");

    apiResponse.prettyPrint();

// 2. Extract the nested JSON string from the main response

    String nestedJsonString = apiResponse.jsonPath().getString("resultmessage");
 
    // 3. Create a NEW JsonPath object to parse that nested string

    JsonPath nestedJsonPath = new JsonPath(nestedJsonString);
 
    // 4. Extract the specific values and store them in your SharedData class

    SharedData.complaintNumber = nestedJsonPath.getString("Unique_ID_OMS");

    // Using .trim() because your API returned " N/A" with a leading space

    SharedData.faultId = nestedJsonPath.getString("Fault_ID").trim();
 
    // Print to verify

    System.out.println("Saved Complaint Number: " + SharedData.complaintNumber);

    System.out.println("Saved Fault ID: " + SharedData.faultId);

    page.waitForTimeout(2000);
 
    // Navigating to the complaints grid

    page.getByText("DIV_DCR_1[ Division Control").click();
 
    page.locator("#ctrl139254").click(); // refresh button
 
    verify_AllComplint_HTGridData();
 
    page.locator("#button_26665_1").scrollIntoViewIfNeeded();

    closeComplaintByConsumerSideIssue();
 
    page.reload();

    page.locator("#ctrl139254").click();

    verify_AllComplint_HTGridData();

    Assert.assertNotEquals(

    		complaintNumberfromGrid,

		    SharedData.complaintNumber

		);

	}

	public void verify_AllComplint_HTGridData() {

		 page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();

	    page.waitForTimeout(2000);
 
	    Locator gridWrapper = page.locator("#innerHTML133636");

	    gridWrapper.scrollIntoViewIfNeeded();
 
	    Locator gridTable = page.locator("#tbl133636");
 
	    // Wait for complaint grid rows

	    Locator firstRow = gridTable.locator("tr.jqgrow").first();

	    firstRow.waitFor();
 
	    Locator visibleCells = firstRow.locator("td:not([style*='display:none'])");
 
	    System.out.println("Complaint Details Grid Data");
 
	    System.out.println("Feeder Code : " + visibleCells.nth(0).innerText().trim());

	    complaintNumberfromGrid=visibleCells.nth(1).innerText().trim();

	    System.out.println("Complanit Number : " + visibleCells.nth(1).innerText().trim());

	    System.out.println("CRM ID : " + visibleCells.nth(2).innerText().trim());

	    System.out.println("Consumer ID : " + visibleCells.nth(3).innerText().trim());

	    System.out.println("Feeder GIS : " + visibleCells.nth(4).innerText().trim());

	    System.out.println("Registration Date : " + visibleCells.nth(5).innerText().trim());

	    System.out.println("Consumer ID : " + visibleCells.nth(6).innerText().trim());

	    System.out.println("DT Name : " + visibleCells.nth(7).innerText().trim());

	    System.out.println("Standard Code :" + visibleCells.nth(8).innerText().trim());

	    System.out.println("Complaint Subtype : " + visibleCells.nth(9).innerText().trim());

	    System.out.println("DT Name: " + visibleCells.nth(10).innerText().trim());
 
	}

	public void closeComplaintByConsumerSideIssue() {

//		 page.getByText("Category--Select--AllReopen").click();

//	      page.locator("#button_26665_1").click();

	      page.locator("#tbl133636 input[id='button_26665_1'][value='Complaint Analysis']").first().click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("31");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("21");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	}


 
}

 