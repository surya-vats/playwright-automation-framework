
package wboms;
import org.testng.Assert;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
public class MockServicePage {
	public Playwright playwright;
	public Browser browser;
	public BrowserContext context;
	public Page page;
String consumerId="106692718";
public void completeComplaintFlow() {
playwright=Playwright.create();
browser=playwright.chromium().launch(
new BrowserType.LaunchOptions()
.setHeadless(false)
);
context=browser.newContext(
new Browser.NewContextOptions()
.setViewportSize(1620,740)
);
page=context.newPage();
System.out.println("========== COMPLAINT FLOW STARTED ==========");
//page.navigate("http://65.0.24.184/WBOMS/MockServices");
page.navigate("http://172.30.0.125:5000/MockServices");
page.evaluate("document.body.style.zoom='55%'");
page.waitForLoadState(LoadState.NETWORKIDLE);
System.out.println("Mock Service Opened");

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

System.out.println("========== COMPLAINT FLOW COMPLETED ==========");
System.out.println();
context.close();
browser.close();
playwright.close();

}}