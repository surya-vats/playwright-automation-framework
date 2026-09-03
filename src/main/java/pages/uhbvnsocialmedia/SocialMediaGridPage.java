package pages.uhbvnsocialmedia;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.function.BooleanSupplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;
/**
 * Template Method pattern: this class owns the ALGORITHM (how to verify a post
 * grid is in descending order, how to scroll and re-check), while each concrete
 * subclass (TwitterControlRoom, FacebookControlRoom) only supplies the two things
 * that actually differ between platforms - the field ids.
 *
 * This is what closes off the whole class of bugs we kept hitting: a hardcoded
 * ctrl18523_ leaking from Twitter into Facebook's methods is no longer possible,
 * because there is only ONE copy of this logic, parameterized by an abstract method.
 */
public abstract class SocialMediaGridPage extends SocialMediaControlRoomBase {

    protected SocialMediaGridPage() {
        super();
    }

    /** Each subclass returns its own CONFIRMED field id prefix, e.g. "ctrl18523_". */
    protected abstract String postFieldId();

    /** Each subclass returns its own CONFIRMED select-button field id prefix. */
    protected abstract String selectButtonFieldId();

    protected Locator postLocator() {
        return page.locator(".listingRowOuter:has(label[id^='" + postFieldId() + "']) .listingRow.bdr");
    }

    protected Locator postLabelLocator() {
        return page.locator("label[id^='" + postFieldId() + "']");
    }

    protected Locator selectButtonLocator() {
        return page.locator("input[id^='" + selectButtonFieldId() + "']");
    }

    protected Locator scrollContainer() {
        return page.locator(".infinite-scroll-component:has(label[id^='" + postFieldId() + "'])").first();
    }

    /**
     * The "scroll to load more, then wait" sequence that showed up ~6 separate times
     * across TwitterControlRoom (ignoreLastPendingTweet, selectAction, selectRandomAction,
     * verifyAllPostsAreTweetsNotDM, verifyAllTweetsMatchFilterDate, ...) - one copy now,
     * reused by every method (and by Facebook) instead of re-typing the same three lines.
     */
    protected void scrollToLoadAll() {
        scrollContainer().evaluate("el => el.scrollTop = el.scrollHeight");
        page.waitForTimeout(1000);
    }

    /** Scroll to load everything, then click the LAST select button - the "act on the oldest loaded row" pattern. */
    protected void selectLastPost() {
        scrollToLoadAll();
        Locator selectButtons = selectButtonLocator();
        selectButtons.last().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        selectButtons.last().click();
    }

    /** Canonical "at least one post is present, and scrolling doesn't lose any" check - shared by Twitter and Facebook. */
    public void verifyPostsArePresent() {
        Locator labels = postLabelLocator();
        labels.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        int countBeforeScroll = labels.count();
        Assert.assertTrue(countBeforeScroll >= 1, "No posts found");

        scrollToLoadAll();

        Assert.assertTrue(labels.count() >= countBeforeScroll,
                "Post count dropped after scrolling — infinite scroll may be broken");
    }

    public void verifyPostsDescendingOrder() {
        Locator postRows = postLocator();
        postRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        List<LocalDateTime> firstThree = extractClosingDates(postRows, 3);
        assertDescending(firstThree, "before scroll");

        Locator listContainer = scrollContainer();
        listContainer.evaluate("el => el.scrollTop = el.scrollHeight");

        // Polling wait instead of a fixed sleep: waits only as long as actually needed
        // (up to the timeout), instead of always eating a flat 1000ms whether or not
        // new rows have loaded yet.
        int countBeforeWait = postRows.count();
        waitUntil(() -> postRows.count() > countBeforeWait, Duration.ofSeconds(5));

        int rowsAfterScroll = Math.min(postRows.count(), 10);
        List<LocalDateTime> afterScroll = extractClosingDates(postRows, rowsAfterScroll);
        assertDescending(afterScroll, "after scroll");

        System.out.println("verifyPostsDescendingOrder: order held for " + afterScroll.size() + " rows after scroll");
    }

    public void selectFirstPost() {
        Locator selectButtons = page.locator("input[id^='" + selectButtonFieldId() + "']");
        selectButtons.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        selectButtons.first().click();
        System.out.println("selectFirstPost: clicked select on the topmost row");
    }

    private List<LocalDateTime> extractClosingDates(Locator rows, int count) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH);
        Pattern datePattern = Pattern.compile("\\d{2}-[A-Za-z]{3}-\\d{4}\\s+\\d{2}:\\d{2}:\\d{2}");

        List<LocalDateTime> dates = new ArrayList<>();
        int limit = Math.min(count, rows.count());
        for (int i = 0; i < limit; i++) {
            String rowText = rows.nth(i).innerText();
            System.out.println("🔍 Row " + i + " raw text: [" + rowText.replaceAll("\\s+", " ").trim() + "]");
            Matcher matcher = datePattern.matcher(rowText);
            Assert.assertTrue(matcher.find(), "Post/Closing Date not found in row " + i);
            dates.add(LocalDateTime.parse(matcher.group(), formatter));
        }
        return dates;
    }

    private void assertDescending(List<LocalDateTime> dates, String stage) {
        for (int i = 0; i < dates.size() - 1; i++) {
            Assert.assertTrue(!dates.get(i).isBefore(dates.get(i + 1)),
                    "Posts not in descending order (" + stage + ") at position " + i);
        }
    }

    /**
     * Generic polling helper: re-checks `condition` every 200ms until it's true or
     * `timeout` elapses. Using a BooleanSupplier (a functional interface - takes no
     * args, returns boolean) means any caller can pass a lambda without this class
     * needing to know what's being checked.
     */
    protected void waitUntil(BooleanSupplier condition, Duration timeout) {
        long deadline = System.currentTimeMillis() + timeout.toMillis();
        while (System.currentTimeMillis() < deadline) {
            if (condition.getAsBoolean()) return;
            page.waitForTimeout(200);
        }
        // Don't fail here - let the caller's own assertions report the real problem;
        // this just stops waiting once the timeout is spent.
    }
    /** Chat history / conversation trail panel - generic selectors, not tied to Twitter or Facebook field ids. */
    public void verifyConversationTrailPresent() {
        Locator conversationHeading = page.locator(".ui-jqgrid-title")
                .filter(new Locator.FilterOptions().setHasText("Conversation"));

        conversationHeading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        Locator conversationRows = page.locator("table[id^='tbl'] tr.jqgrow");
        conversationRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        Assert.assertTrue(conversationRows.count() >= 1,
                "No chat history rows found in Conversation grid for this user");
    }
    
    protected void refreshAndVerifyPostsPresent(String newItemsButtonLabel) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(newItemsButtonLabel)).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();

     // Grid re-renders after Refresh - the old rows detach and new ones take a
     // moment to mount, so poll instead of checking count() once immediately.
     waitUntil(() -> postLabelLocator().count() >= 1, Duration.ofSeconds(5));

     int countAfterRefresh = postLabelLocator().count();
     Assert.assertTrue(countAfterRefresh >= 1, "Grid is empty after refresh — refresh may not be working");
    }
    
    protected int getPendingCount(String countFieldId) {
        Locator countLabel = page.locator("#" + countFieldId);
        countLabel.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return Integer.parseInt(countLabel.innerText().trim());
    }

    protected void performActionOnLastPending(String actionDropdownFieldId, String action, String remarksFieldId, String remarks) {
        selectLastPost();
        page.locator("#" + actionDropdownFieldId).selectOption(action);

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race — same pattern as Twitter's ignoreLastPendingTweet
        }

        Locator remarksField = page.locator("#" + remarksFieldId);
        remarksField.click();
        remarksField.fill(remarks);

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race
        }
    }
 // Each subclass must supply its own action dropdown field id,
 // since Twitter and Facebook use different generated ids for the same control.
 protected abstract String actionDropdownFieldId();

 public String selectRandomAction() {
     // Scroll to load all rows, then select a post before choosing an action
     selectLastPost();

     String dropdownSelector = "#" + actionDropdownFieldId();
     Locator actionDropdown = page.locator(dropdownSelector);

     List<String> options = actionDropdown.locator("option").allTextContents();
     options.removeIf(o -> o.trim().isEmpty());	

     String randomAction = options.get(new Random().nextInt(options.size()));
     System.out.println("Action dropdown resolved to: " + dropdownSelector);
     System.out.println("Randomly selected action: " + randomAction);

     actionDropdown.selectOption(new SelectOption().setLabel(randomAction));
     return randomAction;
 }
}