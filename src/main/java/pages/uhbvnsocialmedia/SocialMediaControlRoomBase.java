package pages.uhbvnsocialmedia;
import java.util.regex.Pattern;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import uhbvn.BasePage;
import org.testng.Assert;

public class SocialMediaControlRoomBase extends BasePage {

    public SocialMediaControlRoomBase() {
        super();
    }

    public void selectRole() {
        System.out.println("➡️  Selecting 'Social Media Control Room' role...");
        page.getByText(Pattern.compile("Social Media Control Room", Pattern.CASE_INSENSITIVE))
            .click();
        System.out.println("✅ Role option clicked.");
    }

    public void verifyLoggedInRole(String expectedRoleId) {
        System.out.println("➡️  Opening role/user dropdown to verify logged-in role...");
        page.locator(".dropdown-toggle").first().click();

        String actualRoleText = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName(expectedRoleId)
        ).textContent();
        System.out.println("🔍 Raw text found: [" + actualRoleText + "]");

        // textContent() picks up nested element text (e.g. " DM") — normalize it
        String normalizedText = actualRoleText.trim().replaceAll("\\s+", " ");
        System.out.println("🔍 Normalized text: [" + normalizedText + "]");

        Assert.assertTrue(
                normalizedText.contains(expectedRoleId),
                "Logged-in role/user ID does not match expected value. Found: [" + normalizedText + "]"
        );
        System.out.println("✅ Role verified successfully - Logged in as: " + normalizedText);

        page.locator(".dropdown-toggle").first().click();
        System.out.println("➡️  Dropdown closed.");
    }
}
    // Add common methods for social media control room pages here