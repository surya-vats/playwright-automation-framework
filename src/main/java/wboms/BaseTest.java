package wboms;



import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
 
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;
 
public class BaseTest {
    // 1. Declare variables here so ALL methods and child classes can see them
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    private static final String ENDPOINT = "https://wboms.appsavy.com/api/AppsavyRestService/PushdataJSONClient";

 
 
    @BeforeClass
    public void setUp() {
        // 2. Initialize the variables WITHOUT a 'try' block
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        		.setHeadless(false)
     		.setSlowMo(1000)
        		);
        context = browser.newContext();
        page = context.newPage();
        // 3. Perform Login
        page.navigate("https://wboms.appsavy.com/");
        page.getByPlaceholder("UserID").click();
        page.getByPlaceholder("UserID").fill("9899249846");
        page.getByPlaceholder("Password").click();
        page.getByPlaceholder("Password").fill("Sandeep@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();
//        page.pause();
    }

 
    
 
 
        /**
         * Sends a POST request using a Map to handle all variables dynamically.
         */
        public static Response pushComplaintData(
                String sid, String cccId, String subTypeCode, String typeCode, 
                String connectionStatus, String consumerId, String consumerName, 
                String crmId, String dtId, String feederId, String landmark, 
                String mobileNumber, String poleId, String remarks, String timeStamp) {
 
            // 1. Map all parameters cleanly
            Map<String, String> payload = new HashMap<>();
            payload.put("SID", sid);
            payload.put("CCC_ID", cccId);
            payload.put("COMPLAINT_SUB_TYPE_CODE", subTypeCode);
            payload.put("COMPLAINT_TYPE_CODE", typeCode);
            payload.put("CONNECTION_STATUS", connectionStatus);
            payload.put("CONSUMER_ID", consumerId);
            payload.put("CONSUMER_NAME", consumerName);
            payload.put("CRM_ID", crmId);
            payload.put("DT_ID", dtId);
            payload.put("FEEDER_ID", feederId);
            payload.put("LANDMARK", landmark);
            payload.put("MOBILE_NUMBER", mobileNumber);
            payload.put("POLE_ID", poleId);
            payload.put("REMARKS", remarks);
            payload.put("TIME_STAMP", timeStamp);
 
            // 2. Pass the Map directly to the body
            return RestAssured.given()
                    .header("sid", "444")
                    .header("pid", "342")
                    .header("cid", "1")
                    .header("uid", "outage_api")
                    .header("roleid", "1810")
                    .header("TokenKey", "2021591e-a032-4ca9-999d-5e4008ca188b")
                    .header("Content-Type", "application/json")
                    .header("fid", "12558")
                    .header("Cookie", ".AspNetCore.Antiforgery.bwdfnOLx874=CfDJ8Drem_FwHixFhnLEv9Tcly9qNUPllOJqAfKUYBrl1Enr2RgFqUPRdiji17xpTOSBYXaUbCcgW5PfBLz_4mLaJjU0oeUIW6uf2o5rg4rjnWFHE1rJX897UXe3K8IIemJJpv3w9K9OXZw8VldNUmNSUTM; XSRF-TOKEN=CfDJ8Drem_FwHixFhnLEv9Tcly9ZKQRpObbBxv58dh3sJmyLGTyqB5_YqmjTlYaxnm8P-bh3dm4F_twc3TrzXWerua56edbj2aztDxsdCDYlJ_w7g4oYexQljWHK50OK45BjDUszwJTXHP4Gw4bJgOPgdL8")
                    .body(payload) // Rest Assured automatically converts this to JSON!
                    .when()
                    .post(ENDPOINT)
                    .then()
                    .extract().response();
        }

    @AfterClass
    public void tearDown() {
        // 4. Properly close everything down after all tests finish
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}