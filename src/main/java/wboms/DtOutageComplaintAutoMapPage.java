package wboms;
import org.testng.Assert;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

public class DtOutageComplaintAutoMapPage {

public Playwright playwright;
public Browser browser;
public BrowserContext context;
public Page page;
public APIRequestContext request;

String consumerId="106692718";

public void completeDtOutageComplaintFlow() {

launchBrowser();
fillComplaintData();


}

public void launchBrowser() {

    playwright = Playwright.create();
browser = playwright.chromium().launch(
        new BrowserType.LaunchOptions()
        .setHeadless(false)
    );
 context = browser.newContext(
        new Browser.NewContextOptions()
        .setViewportSize(1620,740)
    );
page = context.newPage();

    System.out.println("========== BROWSER LAUNCHED ==========");
}
public void openMockServicePage() {

    page.navigate("http://172.30.0.125:5000/MockServices");
     page.evaluate("document.body.style.zoom='55%'");
  page.waitForLoadState(LoadState.NETWORKIDLE);

    System.out.println("Mock Service Opened");
}

public void fillComplaintData() {

page.locator("#serviceSelect").selectOption("CRM Complaint");
System.out.println("CRM Complaint Selected");

page.locator("[name='Consumer_ID']").fill(consumerId);
page.locator("[name='Consumer_Name']").fill("ankit mehta");
page.locator("[name='Mobile_Number']").fill("9992233321");
page.locator("[name='DT_ID']").fill("99I2P");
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


}



public void loginToWboms() {
page.onDialog(dialog->{
System.out.println("Popup : " + dialog.message());
dialog.accept();
});
request=context.request();
page.navigate("https://wboms.appsavy.com/");
page.waitForLoadState(LoadState.DOMCONTENTLOADED);
page.evaluate("document.body.style.zoom='75%'");
page.locator("input[placeholder='UserID']").type("8105949703",new Locator.TypeOptions().setDelay(100));
page.locator("input[placeholder='Password']").type("Kumar@123",new Locator.TypeOptions().setDelay(100));
page.locator("#btnlogin").click();
page.waitForLoadState(LoadState.NETWORKIDLE);
System.out.println("Login done, URL : " + page.url());
}
public void openWbomsPage() {

page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");
page.waitForLoadState(LoadState.NETWORKIDLE);
System.out.println("WBOMS Page Opened");
}
public void selectProject() {

page.waitForTimeout(2000);
Locator projectRole=page.locator("text=CCC_CCR_6").last();
projectRole.scrollIntoViewIfNeeded();

projectRole.click();
page.waitForTimeout(4000);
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

}
public void verifyDtOutageComplaintMapping() {
    System.out.println("Verifying DT Outage Complaint Mapping");
System.out.println();
	
	

	Locator latestRow=page.locator("tr.jqgrow").first();
	Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
	complaintAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	System.out.println("Opening Complaint Analysis");
	complaintAnalysisButton.click();
	page.waitForLoadState();
	page.waitForTimeout(5000);
	
	System.out.println("Complaint Analysis Opened");
	page.waitForSelector("#modalIframe");
	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	popupFrame.locator("#ctrl135672").waitFor(
			new Locator.WaitForOptions().setTimeout(10000)
			);
	popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
	
	popupFrame.locator("#ctrl137954").waitFor();
	popupFrame.locator("#ctrl137954").selectOption("DT");


	popupFrame.locator("#ctrl137953").selectOption("CHATRA 11 KV");
	page.waitForTimeout(3000);
	
	popupFrame.locator("#ctrl137952").waitFor();
	popupFrame.locator("#ctrl137952").selectOption("MATH, PAPILA");


	popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(5000);
   
    System.out.println("DT Outage Complaint Mapping verification completed");
}
public void verifyDtFaultGridData() {
	page.waitForTimeout(2000);
	
	page.locator("#ctrl139254").click();
	System.out.println("Opening DT Fault Grid");
	page.locator("[id='btn_132959_3_DT Fault']").click();
	page.waitForTimeout(2000);

Locator gridWrapper=page.locator("#innerHTML133635");
	gridWrapper.scrollIntoViewIfNeeded();
    page.waitForTimeout(3000);

	page.locator("tr.jqgrow").first().waitFor();
	System.out.println("//DT FAULT GRID DATA//");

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
	}

}

