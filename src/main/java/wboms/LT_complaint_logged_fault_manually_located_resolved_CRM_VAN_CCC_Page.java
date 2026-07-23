package wboms;



import java.util.regex.Pattern;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
public class LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Page extends BaseTest {

	String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="102077009";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I2X";

	  String feederId="0782";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

	public LT_complaint_logged_fault_manually_located_resolved_CRM_VAN_CCC_Page(Page page) {

		this.page=page;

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

	 public void roleChangetoCCCRole() {

		 page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

		   page.locator("id=btn_132958_1_All Complaints").click();


	    }

	 public void allocateCrew_LT_van() throws InterruptedException {

		 page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();

		 Thread.sleep(2000);

	      page.locator("#button_26665_1").click();
 
			 Thread.sleep(2000);

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("8");
 
			 Thread.sleep(2000);

	      page.locator("#modalIframe").contentFrame().locator("#button_27349_19").click();
 
			 Thread.sleep(2000);

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();


	 }

	 public void verify_AllComplint_GridData() {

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

//	    visibleCells.nth(1).innerText().trim();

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

//	    page.pause();

	}

	 public void creatDT_Outage() {		 

		 page.locator("#button_26665_1").click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137954").selectOption("3");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137953").selectOption("078_999999992350781752037730E3");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137952").selectOption("1461");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//	   page.pause();

	 }

	 public void loginLT_van() {

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249845");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();

 
	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249845");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();


	      page.locator("#divinnerDiv0").click();

	      page.getByText("[ CREW ]").click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("WFM WFM")).click();

//	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Total Complaints6$"))).nth(1).click();

	      page.locator("id=btn_135372_7_Total Complaints").click();

	      Locator latestRow=page.locator("tr.jqgrow").first();

	    	Locator actionButton=latestRow.locator("input[value='Action']");

	    	actionButton.scrollIntoViewIfNeeded();

	    	page.waitForTimeout(2000);

	    	actionButton.click();

	      page.locator("#button_26602_1").click();

	      page.locator("#ctrl133464").selectOption("6");

	      page.locator("#ctrl139068").selectOption("0");

	      page.locator("#ctrl139068").selectOption("5");

	      page.locator("#ctrl133466").fill("DT issue");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Save")).click();

//	      page.pause();

	 }

}

 