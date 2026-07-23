package wboms;



import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
import io.restassured.response.Response;
 
public class FeederMDMDownEventOutageManagementPage extends BaseTest{

	String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="154265595";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I2P";

	  String feederId="0783";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

	public FeederMDMDownEventOutageManagementPage(Page page ){

		this.page=page;

	}

	 public void createComplaintAPI() throws InterruptedException {

			System.out.println("testing.........");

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

			 System.out.println("API Response Body:");

			    apiResponse.prettyPrint();

	}

	public void CreateDT_outage(String faulttype, String substation, String feeder, String DTname ){	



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

		popupFrame.locator("#ctrl137954").selectOption(faulttype);//fault  type

		popupFrame.locator("#ctrl137955").selectOption(substation);//substaion name

		page.waitForTimeout(3000);

	    popupFrame.locator("#ctrl137953").waitFor();

		popupFrame.locator("#ctrl137953").selectOption(feeder);// feedr name

		page.waitForTimeout(3000);

		popupFrame.locator("#ctrl137952").waitFor();

		popupFrame.locator("#ctrl137952").selectOption(DTname);//DT Name

	    popupFrame.locator("#ctrl133854").click();

		page.waitForTimeout(3000);

		page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//	   page.pause();

		System.out.println("-----DT1 OUTAGE CREATED SUCCESSFULLY-----");

		}

	public void loginWithCCCRole() {

		page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

	}

	public void feederMDMDown() throws InterruptedException{

		System.out.println("testing feeder event");

		Thread.sleep(2000);		

		page.navigate("http://172.30.0.125:5000/MockServices");

	      page.getByLabel("Select Service:").selectOption("FeederMDMEvent");

	      page.locator("input[name=\"Feeder_Id\"]").click();

//	      page.pause();

	      page.locator("input[name=\"Feeder_Id\"]").fill("0783");//change id for feeder change 0783 for chatra feeder

	      page.locator("select[name=\"Outage_Status\"]").selectOption("down");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();

	   Thread.sleep(180000);//waiting 3 mins 

//		page.pause();

	}

	 public void HT_van_AssignmentOnFault() {

		 FrameLocator popupFrame=page.frameLocator("#modalIframe");

//		 page.pause();

		 page.locator("id=btn_132959_2_11KV Fault").click();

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

	 public void loginToWB() {

			page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");
 
		}

	 public void loginWithDivisionControlRoomRole() {

		 page.getByText("DIV_DCR_2[ Division Control").click();

	}

	 public void roleChangetoDivisionControlRoom2() {

		    page.locator("#usericon").click();

		    page.locator("#btnbak").click();

		    page.locator("#divinnerDiv15").click();

		}

}

