package uhbvn;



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
public static String alertMessage;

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
page.onDialog(dialog -> {

alertMessage = dialog.message();

System.out.println("Alert Message : " + alertMessage);

dialog.accept();

});
request=context.request();
BasePage.page=page;
BasePage.context=context;
BasePage.request=request;
System.out.println("Browser Launched Successfully");
}

public void login() {

page.navigate("https://chsuat.uhbvn.org.in/");
page.waitForLoadState();
page.waitForTimeout(3000);

//page.locator("#txtUserName").fill("8949140397");
//page.locator("#txtPassword").fill("@Password1#");
page.locator("#txtUserName").fill("9992233321");
page.locator("#txtPassword").fill("Ankit@123");
page.locator("#btnlogin").click();

page.waitForLoadState();
page.waitForTimeout(3000);



BasePage.page=page;
BasePage.context=context;
BasePage.request=request;
System.out.println(" Login Successful");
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