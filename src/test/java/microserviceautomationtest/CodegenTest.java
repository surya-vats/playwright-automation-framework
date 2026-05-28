package microserviceautomationtest;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;
import java.nio.file.Paths;

public class CodegenTest {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        .setHeadless(false));
      BrowserContext context = browser.newContext();
      Page page = context.newPage();
     
      page.navigate("http://172.30.0.63/");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("UserID")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("UserID")).fill("9992233321");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("CapsLock");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("A");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("CapsLock");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("Ankitmehta@123");
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Kesco EOL App KESCO EOL APP")).click();
      page.getByText("TG2_2[ TG2 ]").click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Check Meter Installation")).click();
      page.locator("#button_25924_10").click();
      page.locator("#ctrl129544").selectOption("Yes");
      page.locator("#ctrl128224").selectOption("Normal");
      page.locator("#ctrl128294").selectOption("For Less Than/Equal To 4 KW");
      page.locator("#ctrl128744").click();
      page.locator("#ctrl128744").fill("1");
      System.out.println("Scrolling To Main Meter Label");
      page.locator("#lblCap128231").scrollIntoViewIfNeeded();
      page.waitForTimeout(3000);

      System.out.println("Uploading Main Meter Image 1");

      FileChooser mainChooser=page.waitForFileChooser(() -> {
      page.locator("#btnAttach128231").click();
      page.waitForTimeout(2000);
      page.locator("#divicons128231 .fa-picture-o").click();
      });

      mainChooser.setFiles(Paths.get("C:\\Users\\DELL\\Music\\Screenshot 2025-12-04 160411.png"));

      page.waitForTimeout(5000);

      System.out.println("Main Meter Image 1 Uploaded");

      System.out.println("Scrolling To Check Meter Label");
      page.locator("#lblCap128460").scrollIntoViewIfNeeded();
      page.waitForTimeout(3000);

      System.out.println("Uploading Check Meter Image 1");

      FileChooser checkChooser=page.waitForFileChooser(() -> {
      page.locator("#btnAttach128460").click();
      page.waitForTimeout(2000);
      page.locator("#divicons128460 .fa-picture-o").click();
      });

      checkChooser.setFiles(Paths.get("C:\\Users\\DELL\\Music\\Screenshot 2025-12-04 160411.png"));

      page.waitForTimeout(5000);

      System.out.println("Check Meter Image 1 Uploaded");

      page.onDialog(dialog -> {
      System.out.println("SAVE POPUP : " + dialog.message());
      dialog.accept();
      });

      System.out.println("Scrolling To Save Button");
      page.mouse().wheel(0,4000);
      page.waitForTimeout(3000);

      System.out.println("Clicking Save Button");
      page.locator("#ctrl128582").click(new Locator.ClickOptions().setForce(true));

      page.waitForTimeout(5000);
  }}
}