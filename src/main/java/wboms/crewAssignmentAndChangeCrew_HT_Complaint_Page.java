package wboms;



import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
 
import java.util.Arrays;

import java.util.List;

import java.util.Map;
 
import org.testng.Assert;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import com.microsoft.playwright.options.KeyboardModifier;
 
public class crewAssignmentAndChangeCrew_HT_Complaint_Page extends BaseTest{

	String latestComplaintNumber="";	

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

	public crewAssignmentAndChangeCrew_HT_Complaint_Page(Page page ){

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

		 latestComplaintNumber=visibleCells.nth(1).innerText().trim();

		 System.out.println("latestComplaintNumber  :"+latestComplaintNumber);

//		retrun latestComplaintNumber;

		}

	public void roleChangetoDivisionControlRoom() {

		   page.getByText("DIV_DCR_1[ Division Control").click();

	        page.locator("[id='btn_132959_2_11KV Fault']").click();

	    }

	public void assignHTCrew1ToComplaint(){

//		page.pause();

		page.locator("#btncap139254").click();

		page.locator("div[id='btn_132958_1_All Complaints']").click();

		page.mouse().wheel(0,2000);

		System.out.println();

		System.out.println("========== ASSIGNING CREW ==========");

//		page.pause();

		Locator complaintRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(latestComplaintNumber));

		complaintRow.waitFor();

		Locator complaintAnalysisButton=complaintRow.locator("input[value='Complaint Analysis']");

		complaintAnalysisButton.scrollIntoViewIfNeeded();

		page.waitForTimeout(2000);

		System.out.println("Opening Complaint Analysis For : "+latestComplaintNumber);

		complaintAnalysisButton.click();

		page.waitForTimeout(5000);

		System.out.println("Complaint Analysis Opened");

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		Locator actionDropdown=popupFrame.locator("#ctrl135672");

		actionDropdown.waitFor();

		actionDropdown.selectOption("Allocate VAN");

//		page.pause();

		System.out.println("Searching Crew : Sandeep HT Van");

	      page.locator("#modalIframe").contentFrame().locator("#button_27349_27").click();

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//	      page.pause();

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

		System.out.println("Matching Crew Found : Sandeep HT  Van");

		Locator selectButton=row.locator("input[value='Select']");

		selectButton.scrollIntoViewIfNeeded();

		page.waitForTimeout(2000);

		selectButton.click(new Locator.ClickOptions().setForce(true));

		page.waitForTimeout(3000);

		System.out.println("Crew Selected Successfully");

		break;

		}

		}
 
		page.locator("div[id='btn_132958_1_All Complaints']").click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

		System.out.println("assignHTCrew1ToComplaint completed");

		assertThat(page.locator("#ctrl26660_1")).containsText("Sandeep HT Van");

		}

	public void assignHTCrew2ToComplaint(){

//		page.pause();

//		page.locator("#btncap139254").click();

		page.locator("div[id='btn_132958_1_All Complaints']").click();

		page.mouse().wheel(0,2000);

		System.out.println();

		System.out.println("========== ASSIGNING CREW ==========");

//		page.pause();

		Locator complaintRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(latestComplaintNumber));

		complaintRow.waitFor();

		Locator complaintAnalysisButton=complaintRow.locator("input[value='Complaint Analysis']");

		complaintAnalysisButton.scrollIntoViewIfNeeded();

		page.waitForTimeout(2000);

		System.out.println("Opening Complaint Analysis For : "+latestComplaintNumber);

		complaintAnalysisButton.click();

		page.waitForTimeout(5000);

		System.out.println("Complaint Analysis Opened");

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		Locator actionDropdown=popupFrame.locator("#ctrl135672");

		actionDropdown.waitFor();

		actionDropdown.selectOption("Allocate VAN");

		page.pause();

		System.out.println("Searching Crew : Sandeep HT Van");

		page.locator("#modalIframe").contentFrame().locator("#button_27349_27").click();

		page.onceDialog(dialog -> {

			System.out.println(String.format("Dialog message: %s", dialog.message()));

			dialog.accept();

		});

		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//	      page.pause();

		Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");

		page.waitForTimeout(5000);

		Locator crewRows=crewGrid.locator("tbody tr");

		int rowCount=crewRows.count();

		page.pause();

		System.out.println("Total Crew Rows : "+rowCount);

		boolean crewFound=false;

		for(int i=0;i<rowCount;i++){

			Locator row=crewRows.nth(i);

			String rowText=row.innerText().trim();

			if(rowText.toLowerCase().contains("Sandeep HT Van".toLowerCase())){

				crewFound=true;

				System.out.println("Matching Crew Found : Sandeep HT  Van");

				Locator selectButton=row.locator("input[value='Select']");

				selectButton.scrollIntoViewIfNeeded();

				page.waitForTimeout(2000);

				selectButton.click(new Locator.ClickOptions().setForce(true));

				page.waitForTimeout(3000);

				System.out.println("Crew Selected Successfully");

				break;

			}

		}

		page.pause();

		page.locator("div[id='btn_132958_1_All Complaints']").click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

		System.out.println("assignHTCrew2ToComplaint completed");

		assertThat(page.locator("#ctrl26660_1")).containsText("Abhishek HT Van");

	}

	public void changeCrewToComplaint(){

		page.pause();

		page.locator("#btncap139254").click();

		page.locator("div[id='btn_132958_1_All Complaints']").click();

		page.mouse().wheel(0,2000);

		System.out.println();

		System.out.println("========== CHANGING CREW ==========");

		Locator complaintRow=page.locator("tr.jqgrow").filter(new Locator.FilterOptions().setHasText(latestComplaintNumber));

		complaintRow.waitFor();

		Locator complaintAnalysisButton=complaintRow.locator("input[value='Complaint Analysis']");

		complaintAnalysisButton.scrollIntoViewIfNeeded();

		page.waitForTimeout(2000);

		System.out.println("Opening Complaint Analysis For : "+latestComplaintNumber);

		complaintAnalysisButton.click();

		page.waitForTimeout(5000);

		System.out.println("Complaint Analysis Opened");

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		Locator actionDropdown=popupFrame.locator("#ctrl135672");

		actionDropdown.waitFor();

		actionDropdown.selectOption("Change VAN");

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

		System.out.println("Crew Changed Successfully");

		break;

		}

		}

		Assert.assertTrue(crewFound,"Crew Not Found : Ankit LT Van");

		Locator submitButton=popupFrame.locator("#ctrl133854");

		submitButton.scrollIntoViewIfNeeded();

		System.out.println("Clicking Submit Button");

		submitButton.click();

		page.waitForTimeout(3000);

		System.out.println("Crew Changed Successfully");

		System.out.println("========== CREW CHANGED FLOW COMPLETED ==========");

		System.out.println();

		}

//	public void verifyLatestComplaintFromGrid() {

//		page.locator("div[id='btn_132958_1_All Complaints']").click();

//		page.waitForTimeout(7000);

//	 

//		page.mouse().wheel(0,1500);

//		page.waitForTimeout(3000);

//		Locator complaintRow=page.locator("tr.jqgrow").filter(

//		new Locator.FilterOptions().setHasText(latestComplaintNumber)

//		);

//		System.out.println("Latest Complaint Number = " + latestComplaintNumber);

//		complaintRow.waitFor();

//	 

//		Locator visibleCells=complaintRow.locator("td:not([style*='display:none'])");

//		System.out.println();

//	 

//		System.out.println("========== SEARCHING LATEST COMPLAINT ==========");

//		System.out.println("Feeder : "+visibleCells.nth(0).innerText().trim());

//		System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());

//		System.out.println("CRM ID : "+visibleCells.nth(2).innerText().trim());

//		System.out.println("Consumer ID : "+visibleCells.nth(3).innerText().trim());

//		System.out.println("Complaint Subtype : "+visibleCells.nth(4).innerText().trim());

//		System.out.println("Registration Date : "+visibleCells.nth(5).innerText().trim());

//		System.out.println("Estimated Time Left : "+visibleCells.nth(6).innerText().trim());

//		System.out.println("Fault ID : "+visibleCells.nth(7).innerText().trim());

//		System.out.println("Fault Type : "+visibleCells.nth(8).innerText().trim());

//		System.out.println("Crew : "+visibleCells.nth(9).innerText().trim());

//		System.out.println("DT Name : "+visibleCells.nth(10).innerText().trim());

//		System.out.println("Reopen Complaint : "+visibleCells.nth(11).innerText().trim());

//		System.out.println("Complaint Analysis : "+visibleCells.nth(12).innerText().trim());

//		System.out.println();

//		}
 
	 public void loginHT_van() {

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249844");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();    

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249845");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Testing@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

//	      

//	        

//	      page.locator("#divinnerDiv0").click();

//	      page.getByText("[ CREW ]").click();

//	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("WFM WFM")).click();

////	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Total Complaints6$"))).nth(1).click();

//	      page.locator("id=btn_135372_7_Total Complaints").click();

//	      Locator latestRow=page.locator("tr.jqgrow").first();

//	    	Locator actionButton=latestRow.locator("input[value='Action']");

//	    	actionButton.scrollIntoViewIfNeeded();

//	    	page.waitForTimeout(2000);

//	    	actionButton.click();

//	    	

//	      page.locator("#button_26602_1").click();

//	      page.locator("#ctrl133464").selectOption("6");

//	      page.locator("#ctrl139068").selectOption("0");

//	      page.locator("#ctrl139068").selectOption("5");

//	      page.locator("#ctrl133466").fill("DT issue");

//	      page.onceDialog(dialog -> {

//	        System.out.println(String.format("Dialog message: %s", dialog.message()));

//	        dialog.accept();

//	      });

//	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Save")).click();

////	      page.pause();

	 }

	 public void login_HT_Van() {
 
	      page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();

//	      page.locator("id=btn_132958_1_All Complaints").click();

 
 
         System.out.println("Extracting data from the grid...");
 
         // 2. Execute a script directly in the browser to map all rows and cells instantly

         // This returns a List of Rows, where each Row is a List of Maps (ColumnName -> CellValue)

         Object result = page.locator("table#tbl133636 tr.jqgrow").evaluateAll("rows => {" +

             "  return rows.map(row => {" +

             "    const cells = Array.from(row.querySelectorAll('td[role=\"gridcell\"]'));" +

             "    return cells.map(cell => {" +

             "      const rawHeader = cell.getAttribute('aria-describedby') || '';" +

             "      /* Clean the header name (e.g., tbl133636_FEEDER -> FEEDER) */" +

             "      const headerName = rawHeader.includes('_') ? rawHeader.substring(rawHeader.indexOf('_') + 1) : 'UNKNOWN';" +

             "      /* Get the value from the title attribute */" +

             "      const cellValue = cell.getAttribute('title') || '[Empty/Blank]';" +

             "      return { column: headerName, value: cellValue };" +

             "    });" +

             "  });" +

             "}");
 
         // 3. Cast the result and print it cleanly to the console

         List<List<Map<String, String>>> gridData = (List<List<Map<String, String>>>) result;

         int rowIndex = 1;

         for (List<Map<String, String>> row : gridData) {

             System.out.println("=========================================");

             System.out.println("--- Data for Row " + rowIndex + " ---");

             System.out.println("=========================================");

             for (Map<String, String> cellData : row) {

                 System.out.println(cellData.get("column") + " : " + cellData.get("value"));

             }

             rowIndex++;

         }

      System.out.println("complaintAnalysis_HT............");

	 }

	 public void loginWithDivisionControlRoomRole() {

		 page.getByText("DIV_DCR_1[ Division Control").click();

	}

 
	}
 
 