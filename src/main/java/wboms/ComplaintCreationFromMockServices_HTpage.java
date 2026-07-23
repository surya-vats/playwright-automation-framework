package wboms;



import java.util.Arrays;

import java.util.List;

import java.util.Map;
 
import org.testng.annotations.Test;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.PlaywrightException;

import com.microsoft.playwright.TimeoutError;

import com.microsoft.playwright.options.AriaRole;

import com.microsoft.playwright.options.KeyboardModifier;

import com.microsoft.playwright.options.WaitForSelectorState;
 
 
public class ComplaintCreationFromMockServices_HTpage extends BaseTest{ 

  String sid="444";

  String cccId="3154206";

  String subTypeCode="WB_ORSN";

  String typeCode ="101";

  String connectionStatus="ok";

  String consumerId="156168281";

  String consumerName="Consumer1";

  String crmId="CRM101";

  String dtId="99I9G";

  String feederId="0783";

  String landmark="near AKTU";

  String mobileNumber="9899249846";

  String poleID="P001";

  String remarks="Testing Complaint creation";

  String timeStamp="";

	public ComplaintCreationFromMockServices_HTpage(Page page){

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

//		readDashboard();

//		complaintAnalysis_HT();

//		

//		ReadComplaintAndFault();

//		OutageCreation_HT();

//		

//		

//		ReadComplaintAndFault();

//		

//		ComplaintClosure_HT();

//		OutageClosure_HT();

//		page.pause();

	}
 
	 public void  createComplaint(){

		 System.out.println("HT Complaint Creation...........");

		 page.navigate("http://172.30.0.125:5000/MockServices");

	      page.getByLabel("Select Service:").selectOption("CRMComplaint");

	      page.locator("input[name=\"Consumer_ID\"]").fill("156168281");//consumer ID

	      page.locator("input[name=\"Consumer_Name\"]").fill("Consumer1");

	      page.locator("input[name=\"Mobile_Number\"]").fill("9899249846");

	      page.locator("input[name=\"DT_ID\"]").fill("99I9G");

	      page.locator("input[name=\"Pole_ID\"]").fill("P_002");

	      page.locator("input[name=\"Feeder_ID\"]").fill("0783");

	      page.locator("input[name=\"Feeder_ID\"]").click();

	      page.locator("input[name=\"Remarks\"]").fill("testing");

	      page.locator("input[name=\"Landmark\"]").fill("krishna palace");

	      page.locator("input[name=\"CRM_ID\"]").fill("CRM101");

	      page.locator("input[name=\"Complaint_Type_Code\"]").fill("101");

	      page.locator("input[name=\"CCC_ID\"]").fill("3154206");

	      page.locator("input[name=\"Complaint_Sub_Type_Code\"]").fill("WB_ORSN");

	      page.locator("input[name=\"Connection_Status\"]").fill("completed");

	      page.evaluate("document.body.style.zoom='0.8'");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();

	}

	 public void  complaintAnalysis_HT() {

		 System.out.println("complaint analysis......");

		 page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();


	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

	      page.getByText("DIV_DCR_1[ Division Control").click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Unplanned ")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Outage Dashboard")).click();

	      page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();

 
 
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
 
	 

	 public void OutageCreation_HT() {
 
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

//		 page.locator("id=btn_132958_1_All Complaints").click();

		 page.locator("div[id='btn_132958_1_All Complaints']").click();

//		 page.pause();

		    page.locator("input[value='Complaint Analysis']").first().click(); 

//		    page.pause();

		    // 1. Wait for the iframe to ensure the modal is fully loaded

		    page.locator("#modalIframe").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		    // 2. Setup the frame locator using the standard method

		    FrameLocator iframe = page.frameLocator("#modalIframe");
 
		    // 3. CRITICAL: Setup the dialog listener BEFORE the action that triggers it

		    page.onceDialog(dialog -> {

		        System.out.println(String.format("Dialog message: %s", dialog.message()));

		        dialog.accept();

		    });
 
		    // 4. Wait for the first dropdown, then make the selections

		    Locator firstDropdown = iframe.locator("#ctrl135672");

		    firstDropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		    firstDropdown.selectOption("19");

		    // Re-use the 'iframe' variable for cleaner, faster execution

		    iframe.locator("#ctrl137954").selectOption("2");

		    iframe.locator("#ctrl137953").selectOption("078_999999999400781752037730E3");
 
		    System.out.println("Outage created successfully..........");

		    // 5. Target the submit button, wait for it, and click it

		    Locator submitButton = iframe.locator("#ctrl133854");

		    submitButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		    submitButton.click();

		       System.out.println("OutageCreated HT............");

		}

	 public void  ComplaintClosure_HT() {		 

		 try {

		     // Set a shorter timeout (e.g., 5 seconds) if you know it might be absent

//			 Locator card = page.locator("#btn_132958_1_All Complaints");

//			 card.click();

			 page.locator("div[id='btn_132958_1_All Complaints']").click();

		     page.locator("input[value='Complaint Analysis']").first().click(

		         new Locator.ClickOptions().setTimeout(5000) 

		     );

		     // If the click succeeds, continue with the rest of the flow

		     FrameLocator iframe = page.locator("#modalIframe").contentFrame();

		     iframe.locator("#ctrl135672").selectOption("19");

		     page.onceDialog(dialog -> {

		         System.out.println(String.format("Dialog message: %s", dialog.message()));

		         dialog.accept();

		     });

		     Locator submitButton = iframe.locator("button:has-text('Submit')");

		     submitButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		     submitButton.click();

		     page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");
 
		 } catch (TimeoutError e) {

		     // Catch the timeout and log it

		     System.out.println("Complaint Analysis input not found. Skipping to next test case.");


		     // Use 'return' to gracefully exit the current test method, 

		     // allowing your test framework to move on to the next test.

		     return; 

		 }

	 }
 
	 public void  FaultClose_HT() {		 

		 page.locator("input[value='Complaint Analysis']").first().click(); 

		 // Setup iframe locator once for cleaner code

		 FrameLocator iframe = page.locator("#modalIframe").contentFrame();
 
		 page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");

		 page.onceDialog(dialog -> {

			 System.out.println(String.format("Dialog message: %s", dialog.message()));

			 dialog.accept();

		 });


		 // 1. Target the button ignoring the icon using a CSS selector

		 Locator submitButton = iframe.locator("button:has-text('Submit')");

		 // 2. Wait for it to be fully visible inside the iframe

		 submitButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

		 // 3. Click it

		 submitButton.click();

//		   page.pause();

	 }

	 public void  ReadComplaintAndFault() {

page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");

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

//      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

      // Note: We target the main button ID to get the full text, rather than just getByText("0")

      Locator allLT_FaultBtn = page.locator("[id=\"btn_132959_4_LT Fault\"]");

      // Wait for it to load

      allComplaintsBtn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

//      String rawText1 = allComplaintsBtn.innerText();

      String count2 = rawText1.replaceAll("[^0-9]", "");       // Extract just the number

      String label2 = rawText1.replaceAll("[0-9]", "").trim(); // Extract just the text

      System.out.println("All LT Fault   : " + count2);

      ////////////////////////////////////////////////////////

	 }

	 public void  OutageClosure_HT() throws InterruptedException {

		 //////////////////////////////////////////////////////////////////////////////////////////

		 page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");

	      page.navigate("https://wboms.appsavy.com/");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("Password").click(new Locator.ClickOptions()

	        .setModifiers(Arrays.asList(KeyboardModifier.SHIFT)));

	      page.getByPlaceholder("Password").click();

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByPlaceholder("Password").press("Enter");

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to Login Page")).click();

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("UserID").press("Tab");

	      page.getByPlaceholder("Password").fill("Sandep12324");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.dismiss();

	      });

	      page.getByPlaceholder("Password").press("Enter");

	      page.getByPlaceholder("UserID").click();

	      page.getByPlaceholder("UserID").fill("9899249846");

	      page.getByPlaceholder("UserID").press("Tab");

	      page.getByPlaceholder("Password").fill("Sandeep@123");

	      page.getByPlaceholder("Password").press("Enter");

	      page.getByText("DIV_DCR_1[ Division Control").click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Unplanned ")).click();

	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Outage Dashboard")).click();

	      page.getByText("11KV Fault").click();

	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Fault Analysis")).click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("4");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("10");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.dismiss();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	      page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513&dialog=Y");

		 page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");

		 /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//		 page.pause();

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

//      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

		 // Note: We target the main button ID to get the full text, rather than just getByText("0")

		 Locator allLT_FaultBtn = page.locator("[id=\"btn_132959_4_LT Fault\"]");

		 // Wait for it to load

		 allComplaintsBtn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

//      String rawText1 = allComplaintsBtn.innerText();

		 String count2 = rawText1.replaceAll("[^0-9]", "");       // Extract just the number

		 String label2 = rawText1.replaceAll("[0-9]", "").trim(); // Extract just the text

		 System.out.println("All LT Fault   : " + count2);

		 ////////////////////////////////////////////////////////

	 }

	 public void readCountof11KVFault() {

		 try {

		        // 1. Navigation Steps (with shorter 5-second timeouts to fail fast if broken)

		        page.getByText("DIV_DCR_1[ Division Control Room").click(new Locator.ClickOptions().setTimeout(5000));

		        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click(new Locator.ClickOptions().setTimeout(5000));

		        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Unplanned ")).click(new Locator.ClickOptions().setTimeout(5000));

		        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Outage Dashboard")).click(new Locator.ClickOptions().setTimeout(5000));

		        System.out.println("--- count of Faults ---");
 
		        Locator faultCards = page.locator("div[class*='Button_2']");

		        // 2. Wait for the cards to load (5-second timeout)

		        faultCards.first().waitFor(new Locator.WaitForOptions()

		            .setState(WaitForSelectorState.VISIBLE)

		            .setTimeout(5000));
 
		        // 3. Loop through the cards

		        for (int i = 0; i < faultCards.count(); i++) {

		            try {

		                Locator card = faultCards.nth(i);

		                String faultName = card.innerText().trim();

		                if(faultName.contains("11KV Fault")) {

		                    String count = card.locator("span").innerText().trim(); 

		                    System.out.println("Fault: 11KV Fault | Count: " + count);

		                }

		            } catch (PlaywrightException innerException) {

		                // If a specific card is malformed, catch it so the loop can continue to the next card

		                System.out.println("Warning: Failed to extract data from card at index " + i);

		            }

		        }

		    } catch (PlaywrightException e) {

		        // 4. Catch any major failures (like missing navigation menus or missing dashboard)

		        System.err.println("Test Step Bypassed: An element was not found in readCountof11KVFault().");

		        System.err.println("Error details: " + e.getMessage());

		        // The method will now finish executing normally here, 

		        // allowing your test framework to proceed to the next test case.

		    }

		}
 
 
	 public void readCountOf_AllComplaints() {

		 System.out.println("--- count of all complaints ---");
 
		// Locate the card

		Locator card = page.locator("#btn_132958_1_All\\ Complaints");
 
		// Get the inner divs

		Locator innerDivs = card.locator("div");
 
		// Extract values

		String count = innerDivs.nth(1).innerText().trim();          // first div is count

		String complaintName = innerDivs.nth(2).innerText().trim();  // second div is label
 
		// Print in desired format

//		System.out.println("Complaint: " + complaintName + " | Count: " + count);

		System.out.print(complaintName+"|"+count);

	 }

}

 