
package wboms;
import java.util.Arrays;

import org.testng.Assert;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class DtOutageComplaintAutoClosurePage  {



public Playwright playwright;
public Browser browser;
public BrowserContext context;
public Page page;
public APIRequestContext request;


public void launchBrowser() {

    playwright = Playwright.create();
browser = playwright.chromium().launch(
        new BrowserType.LaunchOptions()
        .setHeadless(false)
        .setSlowMo(1000)
        .setArgs(Arrays.asList("--start-maximized"))
    );
context = browser.newContext(
        new Browser.NewContextOptions()
            .setViewportSize(null)

    );
page = context.newPage();

    System.out.println("-----BROWSER LAUNCHED-----");
}

public void loginToWboms() {
page.onDialog(dialog->{
dialog.accept();
});
request=context.request();
page.navigate("https://wboms.appsavy.com/");

page.locator("input[placeholder='UserID']").type("8105949703",new Locator.TypeOptions().setDelay(100));
page.locator("input[placeholder='Password']").type("Kumar@123",new Locator.TypeOptions().setDelay(100));
page.locator("#btnlogin").click();

System.out.println("Login done, URL : " + page.url());
}

public void selectProject() {

page.waitForTimeout(2000);
Locator projectRole=page.locator("text=CCC_CCR_6").last();
projectRole.scrollIntoViewIfNeeded();

projectRole.click();
page.waitForTimeout(4000);
System.out.println("Project Selected");
}

public void readComplaintAndDtFaultCount() {
page.waitForTimeout(5000);
Locator complaintCard=page.locator("div[id*='All Complaints']");
Locator dtFaultCard=page.locator("div[id*='DT Fault']");
String complaintCount=complaintCard.innerText().replaceAll("[^0-9]","").trim();
String dtFaultCount=dtFaultCard.innerText().replaceAll("[^0-9]","").trim();
System.out.println("-----DASHBOARD COUNT DATA-----");
System.out.println("All Complaint Count : "+complaintCount);
System.out.println("DT Fault Count : "+dtFaultCount);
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
	popupFrame.locator("#ctrl137953").selectOption("CHATRA 11 KV");
	page.waitForTimeout(3000);
	popupFrame.locator("#ctrl137952").waitFor();
	popupFrame.locator("#ctrl137952").selectOption("MATH, PAPILA");
    popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(3000);
   
	System.out.println("-----DT OUTAGE CREATED SUCCESSFULLY-----");
}
public void verifyDtFaultGridData() {
	page.waitForTimeout(2000);
	
	page.locator("#ctrl139254").click();
	System.out.println(">>Opening DT Fault Grid");
	page.locator("[id='btn_132959_3_DT Fault']").click();
	page.waitForTimeout(2000);

Locator gridWrapper=page.locator("#innerHTML133635");
	gridWrapper.scrollIntoViewIfNeeded();
    page.waitForTimeout(3000);

	page.locator("tr.jqgrow").first().waitFor();
	System.out.println("DT FAULT GRID DATA");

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
public void openMockServicePage() {

    page.navigate("http://172.30.0.125:5000/MockServices");
     page.evaluate("document.body.style.zoom='55%'");
  page.waitForLoadState(LoadState.NETWORKIDLE);

    System.out.println("Mock Service Opened");
}
public void fillComplaintData() {

page.locator("#serviceSelect").selectOption("CRM Complaint");
System.out.println("CRM Complaint Selected");

page.locator("[name='Consumer_ID']").fill("106692718");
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

System.out.println("Complaint Simulated");
System.out.println();
page.waitForTimeout(5000);}
public void openWbomsPage() {

page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");
page.waitForLoadState(LoadState.NETWORKIDLE);
System.out.println("WBOMS Page Opened");
}
public void closeDtOutage() {
	
	page.locator("div[id*='btn_132959_3_DT Fault']").waitFor();	

	page.locator("div[id*='btn_132959_3_DT'][id*='Fault']").click();
	
	Locator latestRow=page.locator("tr.jqgrow").first();
	Locator complaintAnalysisButton=latestRow.locator("input[value='Fault Analysis']");
	complaintAnalysisButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	System.out.println("Opening Complaint Analysis");
	complaintAnalysisButton.click();
	page.waitForTimeout(5000);
	
	FrameLocator popupFrame=page.frameLocator("#modalIframe");
	popupFrame.locator("#ctrl135672").waitFor(
			new Locator.WaitForOptions().setTimeout(10000)
			);
	popupFrame.locator("#ctrl135672").selectOption("Close*");
	
	popupFrame.locator("#ctrl145811").waitFor();
	popupFrame.locator("#ctrl145811").selectOption("Transformer");
	popupFrame.locator("#ctrl133854").click();
	page.waitForTimeout(3000);
	page.waitForSelector("#modal1frame",
			new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));
	page.waitForSelector("#modal1frame",
			new Page.WaitForSelectorOptions().setState(WaitForSelectorState.DETACHED));
	System.out.println("DT Outage Closed Successfully");
}

	

}


