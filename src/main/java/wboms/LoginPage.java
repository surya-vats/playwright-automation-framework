package wboms;

import java.util.Arrays;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LoginPage {

public Playwright playwright;
public Browser browser;
public BrowserContext context;
public Page page;
public APIRequestContext request;

public void launchBrowser() {
playwright=Playwright.create();
browser=playwright.chromium().launch(
new BrowserType.LaunchOptions()
.setHeadless(false)
.setSlowMo(100)
.setArgs(Arrays.asList("--start-maximized"))
);
context=browser.newContext(
new Browser.NewContextOptions()
.setViewportSize(null)
);
page=context.newPage();
page.onDialog(dialog->{ 

dialog.accept();
});
request=context.request();
BasePage.page=page;
BasePage.context=context;
BasePage.request=request;
System.out.println("Browser Launched Successfully");
}

public void login() {

//	page.navigate("http://13.233.23.54/wbomsstage");
//	page.locator("input[placeholder='UserID']").fill("8105949703");
//	page.locator("input[placeholder='Password']").fill("Kumar@123");
page.navigate("https://wboms.appsavy.com/");
page.locator("input[placeholder='UserID']").fill("9155208902");
page.locator("input[placeholder='Password']").fill("Surya@12345");
page.locator("#btnlogin").click();

page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);

BasePage.page=page;
BasePage.context=context;
BasePage.request=request;
System.out.println(" Login Successful");
}
public void verifyLoggedInRole(String expectedRoleId) {
    page.locator(".dropdown-toggle").first().click();

    String actualRoleText = page.getByRole(
            com.microsoft.playwright.options.AriaRole.LINK,
            new Page.GetByRoleOptions().setName(expectedRoleId)
    ).textContent();

    // textContent() picks up nested element text (e.g. " DM") — normalize it
    String normalizedText = actualRoleText.trim().replaceAll("\\s+", " ");

    org.testng.Assert.assertTrue(
            normalizedText.contains(expectedRoleId),
            "Logged-in role/user ID does not match expected value. Found: [" + normalizedText + "]"
    );
  System.out.println("✅ Role verified successfully - Logged in as: " + normalizedText);

    page.locator(".dropdown-toggle").first().click();
}
public void closeBrowser() {
if(context!=null) {
context.close(); 
}
if(browser!=null) {
browser.close();
}
if(playwright!=null) {
playwright.close();
}
System.out.println("Browser Closed Successfully");
}
}