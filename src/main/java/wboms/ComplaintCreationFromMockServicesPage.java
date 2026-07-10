package wboms;



import java.util.List;

import java.util.Map;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import com.microsoft.playwright.options.WaitForSelectorState;
 
 
public class ComplaintCreationFromMockServicesPage extends BaseTest {

	  public ComplaintCreationFromMockServicesPage(Page page) {

	    	this.page=page;

	        // 2. ONLY generate a new number if one hasn't been generated yet	        

	    } 

	public void createComplaintByMockService() {

		createComplaint();		

	}

	public void complaintAnalysis() {

		complaintAnalysis_LT();		

	}

	public void OutageCreation() {

		OutageCreation_LT();		

		page.locator("div[id$='LT Fault']").click();

	}

	public void faultAnalysisAndCloseFault() {

		FaultAnalysisAndCloseFault_LT();

//		page.locator("div[id$='LT Fault']").click();

//		page.pause();

//		numberOfRowInFaultDetailsGrid();		

	}


	 public void  createComplaint(){

		 System.out.println("Complaint Creation...........");

		 page.navigate("http://172.30.0.125:5000/MockServices");

	      page.getByLabel("Select Service:").selectOption("CRMComplaint");

	      page.locator("input[name=\"Consumer_ID\"]").fill("154221038");

	      page.locator("input[name=\"Consumer_ID\"]").click();

	      page.locator("input[name=\"Consumer_Name\"]").click();

	      page.locator("input[name=\"Consumer_Name\"]").fill("Consumer1");

	      page.locator("input[name=\"Mobile_Number\"]").click();

	      page.locator("input[name=\"Mobile_Number\"]").fill("9899249846");

	      page.locator("input[name=\"DT_ID\"]").click();

	      page.locator("input[name=\"DT_ID\"]").fill("99I2X");//99I2X

	      page.locator("input[name=\"Pole_ID\"]").click();

	      page.locator("input[name=\"Pole_ID\"]").fill("P_001");

	      page.locator("input[name=\"Feeder_ID\"]").fill("0782");

	      page.locator("input[name=\"Feeder_ID\"]").click();

	      page.locator("input[name=\"Remarks\"]").fill("testing");

	      page.locator("input[name=\"Remarks\"]").click();

	      page.locator("input[name=\"Landmark\"]").click();

	      page.locator("input[name=\"Landmark\"]").fill("krishna palace");

	      page.locator("input[name=\"CRM_ID\"]").fill("C");

	      page.locator("input[name=\"CRM_ID\"]").click();

	      page.locator("input[name=\"CRM_ID\"]").fill("CRM101");

	      page.locator("input[name=\"Complaint_Type_Code\"]").fill("101");

	      page.locator("input[name=\"Complaint_Type_Code\"]").click();

	      page.locator("input[name=\"CCC_ID\"]").click();

	      page.locator("input[name=\"CCC_ID\"]").fill("3154206");

	      page.locator("input[name=\"Complaint_Sub_Type_Code\"]").fill("WB");

	      page.locator("input[name=\"Complaint_Sub_Type_Code\"]").click();

	      page.locator("input[name=\"Complaint_Sub_Type_Code\"]").fill("WB_ORSN");

	      page.locator("input[name=\"Connection_Status\"]").fill("Done");

	      page.locator("input[name=\"Connection_Status\"]").click();

	      page.locator("input[name=\"Connection_Status\"]").fill("completed");

	      page.evaluate("document.body.style.zoom='0.8'");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();

	}


	 public void  complaintAnalysis_LT() {

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

//	      page.getByText("All Complaints").click();//all complaint cliked

	      page.locator("div[id='btn_132958_1_All Complaints']").click();

	      ///////////////////////////////////////////////////////////////////////////////////////////////////

	 //     page.waitForSelector("table#tbl133636 tr.jqgrow");
 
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

	      ///////////////////////////////////////////////////////////////////////////////////////////////////

//	      page.pause();    


	 }

	 public void  OutageCreation_LT() {

		 ///////////////////////////////////////////////////////////////////

		 page.locator("input[value='Complaint Analysis']").first().click(); 

		    // Setup iframe locator once for cleaner code

		    FrameLocator iframe = page.locator("#modalIframe").contentFrame();

		    iframe.locator("#ctrl135672").selectOption("19");

		    iframe.locator("#ctrl137954").selectOption("4");

		    iframe.locator("#ctrl137953").selectOption("078_999999992350781752037730E3");

		    page.onceDialog(dialog -> {

		        System.out.println(String.format("Dialog message: %s", dialog.message()));

		        dialog.accept();

		    });
 
		    System.out.println("Outage created successfully..........");

		    // 1. Target the button ignoring the icon using a CSS selector

		    Locator submitButton = iframe.locator("button:has-text('Submit')");

		    // 2. Wait for it to be fully visible inside the iframe

		    submitButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		    // 3. Click it

		    submitButton.click();

}

	 public void  FaultAnalysisAndCloseFault_LT() {

		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

		 page.locator("div[id$='LT Fault']").click();

		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Fault Analysis")).first().click();

//		 page.locator("input[value='Complaint Analysis']").first().click();


	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("4");

	      page.locator("#modalIframe").contentFrame().getByText("Equipment Fault").click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("13");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	      /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
 
			 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

	   // Note: We target the main button ID to get the full text, rather than just getByText("0")

          Locator allComplaintsBtn = page.locator("[id=\"btn_132958_1_All\\ Complaints\"]");

          // Wait for it to load

          allComplaintsBtn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

          String rawText1 = allComplaintsBtn.innerText();

          String count1 = rawText1.replaceAll("[^0-9]", "");       // Extract just the number

          String label1 = rawText1.replaceAll("[0-9]", "").trim(); // Extract just the text
 
          System.out.println("All Complaints   : " + count1);

          ////////////////////////////////////////////////////////

          /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

          // Note: We target the main button ID to get the full text, rather than just getByText("0")

          Locator allLT_FaultBtn = page.locator("[id=\"btn_132959_4_LT Fault\"]");

          // Wait for it to load

          allComplaintsBtn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

//          String rawText1 = allComplaintsBtn.innerText();

          String count2 = rawText1.replaceAll("[^0-9]", "");       // Extract just the number

          String label2 = rawText1.replaceAll("[0-9]", "").trim(); // Extract just the text

          System.out.println("All LT Fault   : " + count2);

          ////////////////////////////////////////////////////////


	     System.out.println("Fault closed");

//	      page.pause();

	 }

	 public void  TotalComplaintAndFault() {

		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

	      page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

	      page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");

//	      page.pause();

	 }

 
}
 
 
 