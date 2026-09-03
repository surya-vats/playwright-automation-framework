package pages.uhbvnsocialmedia;
import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;
import java.util.regex.Pattern;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.testng.Assert;

public class TwitterControlRoom extends SocialMediaGridPage {

    // Confirmed, working ids - this is the source of truth SocialMediaGridPage's
    // shared methods (postLocator(), postLabelLocator(), scrollContainer(),
    // selectButtonLocator(), etc.) build off of.
    private static final String POST_FIELD_ID = "ctrl18523_";
    private static final String SELECT_BUTTON_FIELD_ID = "button_18516_";

    public TwitterControlRoom() {
        super();
    }

    @Override
    protected String postFieldId() {
        return POST_FIELD_ID;
    }

    @Override
    protected String selectButtonFieldId() {
        return SELECT_BUTTON_FIELD_ID;
    }

    // ===== TC_147: Source of Complaint locators =====
    private Locator complaintNumberField;      // #ctrl104589 — Enter Complaint No
    private Locator complaintSearchTrigger;    // #ctrl104590 — fires alongside the search icon
    private Locator searchComplaintButton;     // .fa.fa-hand-o-up
    private Locator complaintFormLabel;
    private FrameLocator complaintModalFrame;
    private Locator sourceOfComplaintLabel;
    private Locator sourceOfComplaintValue;
    private Locator closeComplaintModalButton;

    public void initSourceOfComplaintLocators() {
        System.out.println("Initializing Source of Complaint locators...");
        complaintNumberField = page.locator("#ctrl104589");
        complaintSearchTrigger = page.locator("#ctrl104590");
        searchComplaintButton = page.locator(".fa.fa-hand-o-up");
        complaintFormLabel = page.locator("#formNameLabel");
        complaintModalFrame = page.frameLocator("#modalIframe");
        sourceOfComplaintValue = complaintModalFrame.locator("#ctrl104638");
        closeComplaintModalButton = page.locator(".fa.fa-close");
        System.out.println("Source of Complaint locators initialized.");
    }

    private Locator mediaIcons; // a[id^='a_19802_']

    public void initMediaLocators() {
        System.out.println("Initializing Media attachment locators...");
        mediaIcons = page.locator("a[id^='a_19802_']");
        System.out.println("Media locators initialized.");
    }

    // ===== TC_149: Attachment upload locators =====
    private Locator attachButton;      // [title="Attach"]
    private Locator attachSourceOption; // .col-sm-6 > a (first) — e.g. "From System"
    private Locator fileInput;         // #ctrl104830

    public void initAttachmentUploadLocators() {
        System.out.println("Initializing attachment upload locators...");
        attachButton = page.getByTitle("Attach");
        attachSourceOption = page.locator(".col-sm-6 > a").first();
        fileInput = page.locator("#ctrl104830");
        System.out.println("Attachment upload locators initialized.");
    }

    // Verifies at least one tweet is present in the Twitter Control Room list.
    // No hardcoded tweet text, count, or row index — just presence.
    // Delegates to the shared implementation in SocialMediaGridPage - kept as its
    // own named method so existing TC_133 calls to verifyTweetsArePresent() don't break.
    public void verifyTweetsArePresent() {
        verifyPostsArePresent();
    }

    // Delegates to the shared Template Method implementation in SocialMediaGridPage.
    public void verifyTweetsDescendingOrder() {
        verifyPostsDescendingOrder();
    }

    // Delegates to the shared row locator - kept as a private alias so every method
    // below that already calls rowsLocator() by name doesn't need touching.
    private Locator rowsLocator() {
        return postLocator();
    }

    public void verifyConversationTrailPresent() {
        Locator conversationHeading = page.locator(".ui-jqgrid-title")
                .filter(new Locator.FilterOptions().setHasText("Conversation"));

        conversationHeading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        assertThat(conversationHeading).isVisible();

        Locator conversationRows = page.locator("table[id^='tbl'] tr.jqgrow");
        conversationRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        Assert.assertTrue(conversationRows.count() >= 1,
                "No chat history rows found in Conversation grid for this user");
    }

    public void verifyRefreshTweetsOption() {
        // Manual test flow: New Tweets, then Refresh
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("New Tweets")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();
        Locator tweetTexts = postLabelLocator();
        tweetTexts.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        int countAfterRefresh = tweetTexts.count();
        Assert.assertTrue(countAfterRefresh >= 1, "Twitter Control Room grid is empty after New Tweets/Refresh — refresh may not be working");
    }

    public void applyTweetDateFilter(String date) {
        Locator tweetDateField = page.locator("#ctrl104812");
        tweetDateField.click();
        tweetDateField.fill(date); // e.g. "10-Jul-2025"
        page.keyboard().press("Escape"); // close calendar overlay if it popped up on focus

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Search")).click();
        System.out.println("Applied Tweet Date filter: " + date);
    }

    public void verifyAllTweetsMatchFilterDate(int day, Month month, int year) {
        Locator rows = rowsLocator(); // reused from TC_135
        rows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        page.waitForTimeout(2000); // let search results settle

        // Scroll to load all matching tweets via infinite scroll, same pattern as TC_133
        scrollToLoadAll();

        int rowCount = rows.count();
        Assert.assertTrue(rowCount >= 1, "No tweets returned for the selected filter date");

        List<LocalDateTime> dates = extractClosingDatesPublic(rows, rowCount); // reused parser from TC_135

        for (int i = 0; i < dates.size(); i++) {
            LocalDateTime d = dates.get(i);
            Assert.assertEquals(d.getDayOfMonth(), day, "Day mismatch in row " + i);
            Assert.assertEquals(d.getMonth(), month, "Month mismatch in row " + i);
            Assert.assertEquals(d.getYear(), year, "Year mismatch in row " + i);
        }
    }

    public void verifyAllPostsAreTweetsNotDM() {
        System.out.println();
        System.out.println("**********  Verifying All Posts Are Tweets (Not DM) STARTED **********");

        Locator typeLabels = page.locator("label[id^='ctrl23915_']");
        typeLabels.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        System.out.println("Type field located, grid has rendered");

        scrollToLoadAll();
        System.out.println("Scrolled to load all lazy-loaded rows");

        int count = typeLabels.count();
        System.out.println("Total rows found for verification: " + count);
        Assert.assertTrue(count >= 1, "No tweets found to verify");

        for (int i = 0; i < count; i++) {
            String typeValue = typeLabels.nth(i).innerText().trim();
            System.out.println("Row " + (i + 1) + " -> Type: " + typeValue);
            Assert.assertEquals(typeValue, "Tweet", "Row " + i + " Type is not 'Tweet' -> " + typeValue);
        }

        System.out.println("✅ All " + count + " rows verified as Type: Tweet (no DMs found)");
        System.out.println("********** Verifying All Posts Are Tweets (Not DM) COMPLETED **********");
        System.out.println();
    }

    public int getTotalPendingCount() {
        Locator countLabel = page.locator("#ctrl118849");
        countLabel.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return Integer.parseInt(countLabel.innerText().trim());
    }

    public void ignoreLastPendingTweet(String remarks) {
        // Select button uses a row-index suffix (not a unique tweet id) — take the last one after scrolling
        selectLastPost();

        page.locator("#ctrl104838").selectOption("Ignore");

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race — same pattern already used for WBOMS onceDialog handlers
        }

        Locator remarksField = page.locator("#ctrl104836");
        remarksField.click();
        remarksField.fill(remarks);

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race
        }
    }

    public void waitForGridRefresh() {
        page.waitForTimeout(2000);
    }

    public void selectAction(String action) {
        // Scroll to load all rows, then select a tweet before choosing an action
        selectLastPost();
        page.locator("#ctrl104838").selectOption(action);
    }

    public int getListedTemplateCount() {
        Locator templateHeading = page.locator(".ui-jqgrid-title")
                .filter(new Locator.FilterOptions().setHasText("Template"));
        templateHeading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        Locator templateRows = page.locator("table[id^='tbl'] tr.jqgrow");
        templateRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return templateRows.count();
    }

    public void openTemplateSection() {
        page.getByText("Template", new Page.GetByTextOptions().setExact(true)).click();
    }

    public String selectRandomAction() {
        // Scroll to load all rows, then select a tweet before choosing an action
        selectLastPost();

        List<String> options = page.locator("#ctrl104838 option").allTextContents();
        options.removeIf(o -> o.trim().isEmpty());
        String randomAction = options.get(new Random().nextInt(options.size()));

        page.locator("#ctrl104838").selectOption(new SelectOption().setLabel(randomAction));
        return randomAction;
    }

    public void switchReplyLanguage(String language) {
        // language: "English" or "Hindi"
        page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(language)).check();
    }

    // Verifies templates are listed against the selected action.
    // No hardcoded template text — presence/count check only.
    public void selectFirstListedTemplate() {
        // No hardcoded template text — just take the first row in the template grid
        Locator templateRows = page.locator("table[id^='tbl'] tr.jqgrow");
        templateRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        templateRows.first().locator("td").nth(1).click(); // Template text column
    }

    public void applySelectedTemplate() {
        page.locator(".fa.fa-hand-o-up").first().click();
    }

    public String submitReplyTweet() {
        StringBuilder dialogMessage = new StringBuilder();
        page.onceDialog(dialog -> {
            dialogMessage.append(dialog.message());
            System.out.println("Dialog message: " + dialog.message());
            dialog.dismiss();
        });
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Reply Tweet")).click();
        } catch (PlaywrightException e) {
            // dialog timing race — same pattern as ignoreLastPendingTweet
        }
        page.waitForTimeout(1500);
        return dialogMessage.toString();
    }

    public void navigateToSearchComplaint() {
        System.out.println("Navigating to Search Complaint...");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Complaint ")).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Search Complaint")).click();
        System.out.println("Search Complaint page loaded.");
    }

    public void searchComplaintByNumber(String complaintNumber) {
        System.out.println("Searching complaint by number: " + complaintNumber);
        complaintNumberField.click();
        complaintNumberField.fill(complaintNumber);
        complaintSearchTrigger.click();
        searchComplaintButton.click();
        System.out.println("Search submitted for complaint: " + complaintNumber);
    }

    public void openComplaintDetailModal() {
        System.out.println("Opening complaint detail modal...");
        complaintFormLabel.click();
        System.out.println("Complaint detail modal opened.");
    }

    public String getSourceOfComplaint() {
        System.out.println("Reading Source of Complaint value from modal...");
        sourceOfComplaintValue.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        String value = sourceOfComplaintValue.textContent().trim();
        System.out.println("Source of Complaint value found: " + value);
        return value;
    }

    public void closeComplaintDetailModal() {
        System.out.println("Closing complaint detail modal...");
        closeComplaintModalButton.click();
        System.out.println("Complaint detail modal closed.");
    }

    // Scrolls the infinite-scroll list and returns true once at least one
    // tweet with a Media icon has loaded. No hardcoded row index/count.
    public boolean scrollUntilMediaTweetFound() {
        int previousCount = 0;
        for (int attempt = 0; attempt < 10; attempt++) {
            int currentCount = mediaIcons.count();
            System.out.println("Media icons found so far: " + currentCount);
            if (currentCount >= 1) {
                return true;
            }
            if (currentCount == previousCount) {
                break; // no new rows loaded, stop scrolling
            }
            previousCount = currentCount;
            scrollToLoadAll();
        }
        return mediaIcons.count() >= 1;
    }

    public boolean verifyAttachmentIsAvailable() {
        int total = mediaIcons.count();
        System.out.println("Total media icons available: " + total);
        Assert.assertTrue(total >= 1, "No tweets with Media attachments found in the list");
        int maxAttempts = Math.min(total, 5); // cap attempts — don't try to verify every tweet if there are hundreds
        System.out.println("Will attempt up to " + maxAttempts + " media icon(s)");
        for (int i = 0; i < maxAttempts; i++) {
            System.out.println("Attempting media icon index: " + i);
            Locator icon = mediaIcons.nth(i);
            try {
                Page popup = page.waitForPopup(() -> icon.click());
                popup.waitForLoadState();
                String popupUrl = popup.url();
                System.out.println("Popup opened with URL: " + popupUrl);

                if (popupUrl.startsWith("chrome-error") || popupUrl.isBlank()) {
                    System.out.println("Popup was a dead/error link, trying next media icon...");
                    popup.close();
                    continue;
                }

                boolean isValidTweetLink = popupUrl.contains("x.com") || popupUrl.contains("twitter.com");
                System.out.println("Popup resolved to a valid tweet link: " + isValidTweetLink);

                popup.close();

                if (isValidTweetLink) {
                    System.out.println("✅ Attachment confirmed accessible for media icon index: " + i);
                    return true;
                }
            } catch (PlaywrightException e) {
                System.out.println("Popup failed for index " + i + ", trying next media icon...");
            }
        }
        return false;
    }

    public void attachFileToReply(String filePath) {
        System.out.println("Attaching file to reply: " + filePath);
        attachButton.click();
        attachSourceOption.click();
        fileInput.setInputFiles(Paths.get(filePath));

        page.onceDialog(dialog -> {
            System.out.println("Dialog message: " + dialog.message());
            dialog.dismiss();
        });
        System.out.println("File attached: " + filePath);
    }

    // Verifies tweets are visible/available in the pending grid — presence check only.
    public void verifyPendingTweetsAreAvailable() {
        System.out.println("Verifying tweets are available in the pending grid...");
        Locator tweetTexts = postLabelLocator();
        tweetTexts.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        int count = tweetTexts.count();
        System.out.println("Tweets found in pending grid: " + count);
        Assert.assertTrue(count >= 1, "No tweets found in the pending tweets grid");

        System.out.println("✅ Tweets confirmed available in pending grid");
    }

    // Verifies the sender's Twitter handle is captured (non-empty) for tweets
    // in the pending grid — presence/format check only, no hardcoded handle values.
    public void verifySenderHandleIsCaptured() {
        System.out.println("Verifying sender Twitter handle is captured...");

        Locator handleLabels = page.locator("div[id^='div23916'] label");
        handleLabels.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        int count = handleLabels.count();
        System.out.println("Handle fields found: " + count);
        Assert.assertTrue(count >= 1, "No Handle fields found in the pending tweets grid");

        int checkLimit = Math.min(count, 5); // cap checks, same pattern as TC_148
        for (int i = 0; i < checkLimit; i++) {
            String handle = handleLabels.nth(i).innerText().trim();
            System.out.println("Row " + i + " Handle: " + handle);
            Assert.assertFalse(handle.isEmpty(), "Handle is empty for row " + i);
        }

        System.out.println("✅ Sender Twitter handle(s) confirmed captured");
    }

    // ===== TC_153: Fresh Tweet locators =====
    private Locator configurationMenuItem;
    private Locator freshTweetTextarea; // #ctrl104836 — Tweet/Reply on Fresh Tweet panel
    private Locator freshTweetButton;

    public void initFreshTweetLocators() {
        System.out.println("Initializing Fresh Tweet locators...");
        configurationMenuItem = page.locator("div").filter(new Locator.FilterOptions().setHasText("Configuration Collapse menu")).nth(1);
        freshTweetTextarea = page.locator("#ctrl104836");
        freshTweetButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Fresh Tweet"));
        System.out.println("Fresh Tweet locators initialized.");
    }

    public void navigateToFreshTweetPanel() {
        System.out.println("Navigating to Fresh Tweet panel via Configuration menu...");
        configurationMenuItem.click();
        System.out.println("Fresh Tweet panel opened.");
    }

    public String postFreshTweet(String tweetText) {
        System.out.println("Posting fresh tweet: " + tweetText);
        freshTweetTextarea.click();
        freshTweetTextarea.fill(tweetText);

        StringBuilder dialogMessage = new StringBuilder();
        page.onceDialog(dialog -> {
            dialogMessage.append(dialog.message());
            System.out.println("Dialog message: " + dialog.message());
            dialog.dismiss();
        });
        try {
            freshTweetButton.click();
        } catch (PlaywrightException e) {
            // dialog timing race — same pattern as ignoreLastPendingTweet/submitReplyTweet
        }
        page.waitForTimeout(1500);
        System.out.println("Fresh tweet submitted.");
        return dialogMessage.toString();
    }

    // extractClosingDates in the base class is private (an internal step of the
    // Template Method). verifyAllTweetsMatchFilterDate needs the raw dates, so this
    // is a small local re-implementation rather than exposing the base's internals -
    // keeps SocialMediaGridPage's public surface limited to the algorithm's entry points.
    private List<LocalDateTime> extractClosingDatesPublic(Locator rows, int count) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH);
        Pattern datePattern = Pattern.compile("\\d{2}-[A-Za-z]{3}-\\d{4}\\s+\\d{2}:\\d{2}:\\d{2}");

        List<LocalDateTime> dates = new ArrayList<>();
        int limit = Math.min(count, rows.count());
        for (int i = 0; i < limit; i++) {
            String rowText = rows.nth(i).innerText();
            Matcher matcher = datePattern.matcher(rowText);
            Assert.assertTrue(matcher.find(), "Tweet/Closing Date not found in row " + i);
            dates.add(LocalDateTime.parse(matcher.group(), formatter));
        }
        return dates;
    }
    @Override
    protected String actionDropdownFieldId() {
        return "ctrl104838";
    }
}