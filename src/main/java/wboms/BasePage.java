package wboms;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BasePage {

protected static Page page;
protected static BrowserContext context;
protected static APIRequestContext request;




protected static String latestComplaintNumber;
public static APIRequestContext apiRequestContext;

public static void initApiContext(Playwright playwright) {
    apiRequestContext = playwright.request().newContext();
}
}