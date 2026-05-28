package microserviceautomation;
import java.util.Arrays;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected APIRequestContext request;

    @BeforeClass
    public void setUp() {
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
        request = context.request();

        page.navigate("http://172.30.0.63/");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.locator("input[placeholder='UserID']")
            .type("9992233321", new Locator.TypeOptions().setDelay(100));
        page.locator("input[placeholder='Password']")
            .type("Ankitmehta@123", new Locator.TypeOptions().setDelay(100));

        page.locator("#btnlogin").click();

        page.waitForLoadState(LoadState.NETWORKIDLE);

        System.out.println("Login done, URL : " + page.url());

       
    }

    @AfterClass
    public void tearDown() {
        context.close();
        browser.close();
        playwright.close();
    }
}