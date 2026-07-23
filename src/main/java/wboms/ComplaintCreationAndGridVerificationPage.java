package wboms;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

public class ComplaintCreationAndGridVerificationPage extends BasePage {
	
	
	public void createComplaintFromMockService() {
		System.out.println();
		System.out.println("========== COMPLAINT FLOW STARTED ==========");
	//	page.navigate("http://65.0.24.184/WBOMS/MockServices");
		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("Mock Service Opened");

		page.locator("#serviceSelect").selectOption("CRM Complaint");
		System.out.println("CRM Complaint Selected");

		page.locator("[name='Consumer_ID']").fill("106692718");// 154084389 154022302 madhu  106692718 chatra
		page.locator("[name='Consumer_Name']").fill("ankit mehta");
		page.locator("[name='Mobile_Number']").fill("9992233321");
		page.locator("[name='DT_ID']").fill("99I2P");   //  99I6S  99I7K, 99I7L madhu 99I2P chatra
		page.locator("[name='Feeder_ID']").fill("0783");
		page.locator("[name='Remarks']").fill("testing");
		page.locator("[name='Landmark']").fill("near hisar");
		page.locator("[name='CRM_ID']").fill("CRM101");
		page.locator("[name='Complaint_Type_Code']").fill("101");
		page.locator("[name='Complaint_Sub_Type_Code']").fill("WB_ORSN");
		page.locator("[name='CCC_ID']").fill("3154206");

		System.out.println("Complaint Details Filled");

		Locator simulateButton=page.locator("#submitbutton");
		simulateButton.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);
		simulateButton.click();

		System.out.println("Simulate Button Clicked");
		page.waitForTimeout(5000);

		System.out.println("Current URL After Simulate : "+page.url());

		System.out.println("========== COMPLAINT FLOW COMPLETED ==========");
		System.out.println();
		}
	
	public void selectProject() {
		
		//page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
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

		}}
