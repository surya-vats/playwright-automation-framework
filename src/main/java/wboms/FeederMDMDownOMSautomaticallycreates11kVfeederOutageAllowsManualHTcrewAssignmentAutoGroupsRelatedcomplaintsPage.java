package wboms;


import java.util.regex.Pattern;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
 
public class FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsPage extends BaseTest{

	String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="154198284";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I0V";//99I2X

	  String feederId="078A";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

	public FeederMDMDownOMSautomaticallycreates11kVfeederOutageAllowsManualHTcrewAssignmentAutoGroupsRelatedcomplaintsPage(Page page ){

		this.page=page;

	}

	public void feederMDMDown() throws InterruptedException{

		System.out.println("testing feeder event");

		Thread.sleep(2000);		

		page.navigate("http://172.30.0.125:5000/MockServices");

	      page.getByLabel("Select Service:").selectOption("FeederMDMEvent");

	      page.locator("input[name=\"Feeder_Id\"]").click();

	      page.locator("input[name=\"Feeder_Id\"]").fill("078A");//change id for feeder change 0783 for chatra feeder

	      page.locator("select[name=\"Outage_Status\"]").selectOption("down");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();

	   Thread.sleep(180000);//waiting 3 mins 

//		page.pause();

	}

	public void createComplaintAPI() throws InterruptedException {

		System.out.println("testing.........");

//		createComplaint();

		pushComplaintData(sid, 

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
 
	}

	 public void roleChangetoDivisionControlRoom() {

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").fill("9");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("UserID").press("Tab");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").fill("Sa");

	      page.getByPlaceholder("UserID").press("Tab");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

		   page.getByText("DIV_DCR_1[ Division Control").click();

	        page.locator("[id='btn_132959_2_11KV Fault']").click();

	    }

	 public void verify_11KVFaultGridData() throws InterruptedException {

			page.waitForTimeout(2000);

			 page.locator("div[id='btn_132959_2_11KV Fault']").click();

//			page.locator("#ctrl139254").click();

			 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

			System.out.println(">>Opening 11 kv Fault Grid");

//			page.locator("[id='btn_132959_3_DT Fault']").click();

			page.waitForTimeout(2000);

		Locator gridWrapper=page.locator("#innerHTML133635");

			gridWrapper.scrollIntoViewIfNeeded();

		    page.waitForTimeout(3000);

//			page.locator("tr.jqgrow").first().waitFor();

			System.out.println("11KV FAULT GRID DATA");

			page.locator("id=btn_132959_2_11KV Fault").click();

//			id="btn_132959_2_11KV Fault"

//		 page.pause();

//			page.pause();

			Thread.sleep(2000);

			Locator firstRow=page.locator("tr.jqgrow").first();

			Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");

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

//			page.pause();

			}

	 public void HT_van_Assignment() {

		 FrameLocator popupFrame=page.frameLocator("#modalIframe");

//		 page.pause();

		 Locator firstRow=page.locator("tr.jqgrow").first();

		 firstRow.locator("input[value='Fault Analysis']").click();

			Locator actionDropdown=popupFrame.locator("#ctrl135672");

			actionDropdown.waitFor();

			actionDropdown.selectOption("Allocate VAN");

			        // ===== CREW GRID =====

			System.out.println("Searching Crew : Sandeep HT Van");

			Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");

			page.waitForTimeout(5000);

			Locator crewRows=crewGrid.locator("tbody tr");

			int rowCount=crewRows.count();

			System.out.println("Total Crew Rows : "+rowCount);

			boolean crewFound=false;

			for(int i=0;i<rowCount;i++){

			Locator row=crewRows.nth(i);

			String rowText=row.innerText().trim();

			if(rowText.toLowerCase().contains("Sandeep HT Van".toLowerCase())){

			crewFound=true;

			System.out.println("Matching Crew Found : Sandeep HT Van");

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

			//////////////////////////////////////////////////to handle the pop up alert

			 page.onceDialog(dialog -> {

			        System.out.println(String.format("Dialog message: %s", dialog.message()));

			        dialog.accept();

			      });

			      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

					//////////////////////////////////////////////////
 
			page.waitForTimeout(3000);


			System.out.println("Crew Assigned Successfully");

//		page.pause();


	  }

	 public void CloseFaultbyHT_van() {

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249844");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();	      
 
	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249844");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();      

 
	      page.locator("#divinnerDiv0").click();

	      page.getByText("[ CREW ]").click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("WFM WFM")).click();


	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Outages1$"))).nth(1).click();

	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^11 KV Fault1$"))).nth(1).click();

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Action")).click();

	      page.locator("#ctrl133464").selectOption("30");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("4");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("14");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	 }

	 public void LoginToOMS() {

		 page.navigate("https://wboms.appsavy.com/");

     page.getByPlaceholder("UserID").click();

     page.getByPlaceholder("UserID").fill("9899249846");

     page.getByPlaceholder("Password").click();

     page.getByPlaceholder("Password").fill("Sandeep@123");

     page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

     }

	 public void verify11kv_OutageCount() {

		 page.getByText("011KV Fault").click();

	      assertThat(page.locator("[id=\"btn_132959_2_11KV\\ Fault\"]")).containsText("0");

	 }

 
}

 