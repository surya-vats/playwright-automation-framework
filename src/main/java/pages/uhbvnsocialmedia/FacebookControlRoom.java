package pages.uhbvnsocialmedia;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.testng.Assert;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class FacebookControlRoom extends SocialMediaGridPage {

    private static final String POST_FIELD_ID = "ctrl18558_";
    private static final String SELECT_BUTTON_FIELD_ID = "button_18565_";
    // Codegen-confirmed: Facebook's action dropdown id differs from Twitter's (#ctrl104838).
    // ignoreLastPendingPost() already used this correctly - selectRandomAction() didn't.
    private static final String ACTION_DROPDOWN_FIELD_ID = "ctrl104852";
    private static final String REMARKS_FIELD_ID = "ctrl104851";
    private static final String TEMPLATE_GRID_ID = "tbl104850";

    public FacebookControlRoom() {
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

    public void navigateToFacebookControlRoom() {
        System.out.println("Opening side menu...");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();
        System.out.println("Side menu opened.");

        System.out.println("Navigating to Social Media section...");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Social Media ")).click();
        System.out.println("Social Media section opened.");

        System.out.println("Selecting Facebook Control Room...");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Facebook Control Room")).click();
        System.out.println("Facebook Control Room opened.");
    }

    public void verifyPendingCountIsAvailable() {
        System.out.println("Verifying 'Total Pending Count' is visible on Facebook Control Room...");

        Locator pendingCountLabel = page.getByText("Total Pending Count");
        pendingCountLabel.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        Assert.assertTrue(pendingCountLabel.isVisible(), "'Total Pending Count' label not visible on Facebook Control Room");

        pendingCountLabel.click();
        System.out.println("Clicked on 'Total Pending Count' label.");

        String containerText = pendingCountLabel.locator("xpath=..").textContent();
        String normalizedText = containerText.trim().replaceAll("\\s+", " ");
        System.out.println("Raw container text: [" + normalizedText + "]");

        Matcher matcher = Pattern.compile("\\d+").matcher(normalizedText);
        Assert.assertTrue(matcher.find(), "Could not find a numeric pending count near 'Total Pending Count' label");
        System.out.println("Total Pending Post on Facebook Control Room: " + matcher.group());
    }

    // Delegates entirely to the shared implementation in SocialMediaGridPage - the
    // presence + scroll check is now identical to Twitter's, defined once.
    public void verifyPostsArePresent() {
        System.out.println("Verifying Facebook posts are present...");
        super.verifyPostsArePresent();
        System.out.println("Posts verified successfully.");
    }

    // TODO: "New Facebook Requests" is a guess based on TC_160's wording, NOT confirmed
    // against the live button label. Inspect the actual button text before trusting this.
    public void verifyRefreshFacebookRequestsOption() {
        refreshAndVerifyPostsPresent("Refresh");
    }

    public int getTotalPendingCount() {
        Locator countLabel = page.locator("#ctrl118818");
        countLabel.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return Integer.parseInt(countLabel.innerText().trim());
    }

    public void ignoreLastPendingPost(String remarks) {
        // Select button uses a row-index suffix (not a unique tweet id) — take the last one after scrolling
        selectLastPost();

        page.locator("#" + ACTION_DROPDOWN_FIELD_ID).selectOption("Ignore");
        System.out.println("Selected action: Ignore");

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race — same pattern already used for WBOMS onceDialog handlers
        }

        Locator remarksField = page.locator("#" + REMARKS_FIELD_ID);
        remarksField.click();
        remarksField.fill(remarks);
        System.out.println("Filled remarks: " + remarks);

        page.onceDialog(Dialog::dismiss);
        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit")).click();
        } catch (PlaywrightException e) {
            // dialog timing race
        }
    }

    public void openTemplateSection() {
        page.getByText("Template", new Page.GetByTextOptions().setExact(true)).click();
    }

    public void switchReplyLanguage(String language) {
        // language: "English" or "Hindi"
        page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(language)).check();
        System.out.println("Switched reply language to: " + language);
        waitForGridRefresh();
    }



    public int getListedTemplateCount() {
        Locator templateHeading = page.locator(".ui-jqgrid-title")
                .filter(new Locator.FilterOptions().setHasText("Template"));
        templateHeading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        // Confirmed via DevTools inspection: template grid's real id is tbl104850
        // (th ids "tbl104850_ID" / "tbl104850_TEMPLATE") - direct id match, no ancestor guessing.
        Locator templateRows = page.locator("#" + TEMPLATE_GRID_ID + " tr.jqgrow");
        templateRows.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        int count = templateRows.count();
        System.out.println("Templates listed: " + count);
        return count;
    }

    public void selectAction(String actionLabel) {
        selectLastPost();

        Locator actionDropdown = page.locator("#" + ACTION_DROPDOWN_FIELD_ID);
        actionDropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        Locator realOption = actionDropdown.locator("option:not(:text-is('--Select--'))").first();
        try {
            realOption.waitFor(new Locator.WaitForOptions().setTimeout(10000));
        } catch (PlaywrightException e) {
            System.out.println("No real options appeared in #" + ACTION_DROPDOWN_FIELD_ID + " within 10s.");
        }

        actionDropdown.selectOption(new SelectOption().setLabel(actionLabel));
        System.out.println("Selected action: " + actionLabel);
    }
    public void waitForGridRefresh() {
        Locator overlays = page.locator(".jqgrid-overlay, .loading");
        int count = overlays.count();

        for (int i = 0; i < count; i++) {
            try {
                overlays.nth(i).waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(5000));
            } catch (PlaywrightException e) {
                // this particular overlay may already be gone or never showed — not fatal
            }
        }
    }
    @Override
    protected String actionDropdownFieldId() {
        return "ctrl104852";
    }
    public void openTemplateSectionIfNeeded() {
        Locator templateGridHeading = page.locator(".ui-jqgrid-title")
                .filter(new Locator.FilterOptions().setHasText("Template"));

        if (templateGridHeading.isVisible()) {
            System.out.println("Template section already open — skipping click.");
            return;
        }

        Locator templateLink = page.getByText("Template", new Page.GetByTextOptions().setExact(true));
        templateLink.click();
        templateGridHeading.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        System.out.println("Opened Template section.");
    }
    public void selectAndApplyFirstTemplate() {
        Locator selectIcon = page.locator("#" + TEMPLATE_GRID_ID + " .fa.fa-hand-o-up").first();
        selectIcon.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        selectIcon.click();
        System.out.println("Selected and applied first listed template.");
    }

    public String submitReplyPost() {
        StringBuilder dialogMessage = new StringBuilder();
        page.onceDialog(dialog -> {
            dialogMessage.append(dialog.message());
            System.out.println("Dialog message: " + dialog.message());
            dialog.accept();  // "Do you want to save data?" -> accept = Yes, actually saves the reply
        });

        try {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Comment")).click();
        } catch (PlaywrightException e) {
            // Dialog timing race — message already captured above, safe to ignore
            System.out.println("Dialog timing race on submit — message already captured: " + dialogMessage);
        }

        return dialogMessage.toString();
    }
 // Same textarea used for "Post/Comment" (fresh posts) and reply remarks — no separate
 // fresh-post panel exists on Facebook Control Room, unlike what Twitter's flow implied.
 public String postFreshPost(String postText) {
     Locator postCommentBox = page.locator("#" + REMARKS_FIELD_ID);
     postCommentBox.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
     postCommentBox.click();
     postCommentBox.fill(postText);
     System.out.println("Filled fresh post text: " + postText);

     StringBuilder dialogMessage = new StringBuilder();
     page.onceDialog(dialog -> {
         dialogMessage.append(dialog.message());
         System.out.println("Dialog message: " + dialog.message());
         dialog.accept(); // confirm/save, per the TC_165 lesson — verify against actual message when run
     });

     try {
         page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Post")).click();
     } catch (PlaywrightException e) {
         System.out.println("Dialog timing race on post — message already captured: " + dialogMessage);
     }

     return dialogMessage.toString();
 }
 
 private static final String[] MEDIA_FIELD_IDS = { "18566", "18561" };

 public boolean scrollUntilMediaPostFound() {
     String combinedSelector = Arrays.stream(MEDIA_FIELD_IDS)
             .map(id -> "a[id^='a_" + id + "_']")
             .collect(Collectors.joining(", "));
     Locator mediaLinks = page.locator(combinedSelector);

     for (int i = 0; i < 20; i++) {
         if (mediaLinks.count() > 0) {
             System.out.println("Found " + mediaLinks.count() + " media link(s) after " + i + " scroll(s).");
             return true;
         }
         page.mouse().wheel(0, 1000);
         page.waitForTimeout(500);
     }
     System.out.println("No media link found after scrolling.");
     return false;
 }

 public boolean verifyAttachmentIsAvailable() {
     String combinedSelector = Arrays.stream(MEDIA_FIELD_IDS)
             .map(id -> "a[id^='a_" + id + "_']")
             .collect(Collectors.joining(", "));
     Locator mediaLinks = page.locator(combinedSelector);
     int count = mediaLinks.count();

     for (int i = 0; i < count; i++) {
         Locator link = mediaLinks.nth(i);
         try {
             Page mediaPopup = page.waitForPopup(() -> link.click());
             mediaPopup.waitForLoadState();

             // Some media links are dead and open a browser error page instead
             // of real content — same issue confirmed on Twitter's version of this test.
             if (mediaPopup.url().startsWith("chrome-error://")) {
                 System.out.println("Media link " + i + " opened a dead popup (chrome-error) — trying next.");
                 mediaPopup.close();
                 continue;
             }

             System.out.println("Media link " + i + " opened a valid popup: " + mediaPopup.url());
             mediaPopup.close();
             return true;
         } catch (PlaywrightException e) {
             System.out.println("Media link " + i + " failed to open a popup — trying next.");
         }
     }
     return false;
 }
}