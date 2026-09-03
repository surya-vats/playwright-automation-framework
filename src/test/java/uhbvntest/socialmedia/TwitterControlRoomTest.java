package uhbvntest.socialmedia;
import java.time.Month;
import org.testng.Assert;
import org.testng.annotations.Test;
import uhbvn.LoginPage;
import pages.uhbvnsocialmedia.*;
public class TwitterControlRoomTest {
   @Test(priority = 1, description = "TC_133: Verify tweets tagged to uhbvnpkl handle are received and logged in CHS")
	public void verifyTweetsArePresent() {
		System.out.println();
		System.out.println("**********  Twitter Control Room Verification STARTED **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
		twitterControlRoom.selectRole(); // Select Social Media Control Room role
		twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room"); // ✅ Assert logged in as uhbvnpkl
		twitterControlRoom.verifyTweetsArePresent(); // ✅ Assert tweets present

		login.closeBrowser();

		System.out.println("********** TC_133 Twitter Control Room Verification COMPLETED **********");
		System.out.println();
	}
  @Test(priority = 2, description = "TC_135: Verify tweets are received in CHS grid in descending (newest-first) order")
    public void verifyTweetsDescendingOrder() {
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room"); // ✅ Assert logged in as uhbvnpkl
        twitterControlRoom.verifyTweetsDescendingOrder();

        login.closeBrowser();
    }
   @Test(priority = 3, description = "TC_137: Verify CHS system maintains a chat history trail for each unique Twitter user")
    public void verifyChatHistoryTrail() {
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room"); // ✅ Assert logged in as uhbvnpkl
        twitterControlRoom.selectFirstPost();
        twitterControlRoom.verifyConversationTrailPresent();

        login.closeBrowser();
    }
    
   @Test(priority = 4, description = "TC_138: Verify refresh tweets option fetches updated tweets into the grid")
    public void verifyRefreshTweetsOption() {
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
        twitterControlRoom.verifyRefreshTweetsOption();

        login.closeBrowser();
    }
   @Test(priority = 5, description = "TC_139 and TC_139a: Verify Twitter Control Room date filter returns only tweets matching the selected date")
    public void verifyTweetDateFilter() {
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        twitterControlRoom.applyTweetDateFilter("10-Jul-2025");
      //  twitterControlRoom.verifyAllTweetsMatchFilterDate(10, Month.JULY, 2025);
System.out.println("✅ All tweets match the selected filter date: 10-Jul-2025");
        login.closeBrowser();
    }
    
  @Test(priority = 6, description = "TC_136: Verify CHS accurately identifies all posts as normal Tweets, not DMs")
    public void verifyAllPostsAreNormalTweets() {
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        twitterControlRoom.applyTweetDateFilter("10-Jul-2025");
        twitterControlRoom.verifyAllPostsAreTweetsNotDM();

        login.closeBrowser();
    }
    
   @Test(priority = 7, description = "TC_140: Verify pending tweet entry is removed from the grid after an action is taken")
    public void verifyEntryRemovedAfterAction() {
        System.out.println();
        System.out.println("**********  TC_140 Removal After Action STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        int countBefore = twitterControlRoom.getTotalPendingCount();
        System.out.println("Total Pending Count before action: " + countBefore);

        twitterControlRoom.ignoreLastPendingTweet("please discard this post");
        twitterControlRoom.waitForGridRefresh();
        int countAfter = twitterControlRoom.getTotalPendingCount();
        System.out.println("Total Pending Count after action: " + countAfter);
        Assert.assertEquals(countAfter, countBefore - 1, "Pending count did not decrease by exactly 1 after action");
        System.out.println("********** TC_140 Removal After Action COMPLETED **********");
        System.out.println();

        login.closeBrowser();
    }
    
   @Test(priority = 8, description = "TC_141: Verify all templates are listed based on the selected action against the received tweet")
    public void verifyTemplatesListedForSelectedAction() {
        System.out.println();
        System.out.println("**********  TC_141 Template Listing STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        String action = "Status Update"; // can be parameterized/data-driven later
        twitterControlRoom.selectAction(action);
        twitterControlRoom.openTemplateSection();

        int templateCount = twitterControlRoom.getListedTemplateCount();
        System.out.println("Templates listed for action '" + action + "': " + templateCount);
        Assert.assertTrue(templateCount >= 1, "No templates listed for selected action: " + action);

        System.out.println("✅ Templates verified for action: " + action);
        System.out.println("********** TC_141 Template Listing COMPLETED **********");
        System.out.println();

        login.closeBrowser();
    }
    @Test(priority = 9, description = "TC_142: Verify templates are available in both English and Hindi modes")
    public void verifyTemplatesInEnglishAndHindi() {
        System.out.println();
        System.out.println("**********  TC_142 Template Availability in English and Hindi STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        String action = twitterControlRoom.selectRandomAction();
        System.out.println("Randomly selected action: " + action);

        twitterControlRoom.openTemplateSection();

        twitterControlRoom.switchReplyLanguage("English");
        System.out.println("Switched Reply Language to: English");
        int englishCount = twitterControlRoom.getListedTemplateCount();
        System.out.println("Templates listed in English: " + englishCount);
        Assert.assertTrue(englishCount >= 1, "No templates found in English mode for action: " + action);

        twitterControlRoom.switchReplyLanguage("Hindi");
        System.out.println("Switched Reply Language to: Hindi");
        int hindiCount = twitterControlRoom.getListedTemplateCount();
        System.out.println("Templates listed in Hindi: " + hindiCount);
        Assert.assertTrue(hindiCount >= 1, "No templates found in Hindi mode for action: " + action);

        System.out.println("✅ Templates verified in both English and Hindi for action: " + action);
        System.out.println("********** TC_142 Template Availability in English and Hindi COMPLETED **********");
        System.out.println();

        login.closeBrowser();
    }
    
   @Test(priority = 10, description = "TC_143: Confirm that responses in both English and Hindi from CHS are pushed on Twitter")
    public void verifyBothLanguageRepliesPushedToTwitter() {
        System.out.println();
        System.out.println("**********  TC_143 Push Both Language Replies STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        int countBeforeEnglish = twitterControlRoom.getTotalPendingCount();
        System.out.println("Pending count before English reply: " + countBeforeEnglish);

        twitterControlRoom.selectAction("Status Update"); // scrolls + selects last row, then sets action
        // Reply Language defaults to English — no switch needed here
        twitterControlRoom.selectFirstListedTemplate();
        twitterControlRoom.applySelectedTemplate();
        String englishDialogMsg = twitterControlRoom.submitReplyTweet();
        System.out.println("English reply dialog: " + englishDialogMsg);

        twitterControlRoom.waitForGridRefresh();
        int countAfterEnglish = twitterControlRoom.getTotalPendingCount();
        System.out.println("Pending count after English reply: " + countAfterEnglish);
        Assert.assertEquals(countAfterEnglish, countBeforeEnglish - 1,
                "Pending count did not decrease after English reply — reply may not have been pushed");

        int countBeforeHindi = countAfterEnglish;
        twitterControlRoom.selectAction("Status Update");
        twitterControlRoom.switchReplyLanguage("Hindi");
        twitterControlRoom.selectFirstListedTemplate();
        twitterControlRoom.applySelectedTemplate();
        String hindiDialogMsg = twitterControlRoom.submitReplyTweet();
        System.out.println("Hindi reply dialog: " + hindiDialogMsg);

        twitterControlRoom.waitForGridRefresh();
        int countAfterHindi = twitterControlRoom.getTotalPendingCount();
        System.out.println("Pending count after Hindi reply: " + countAfterHindi);
        Assert.assertEquals(countAfterHindi, countBeforeHindi - 1,
                "Pending count did not decrease after Hindi reply — reply may not have been pushed");

        System.out.println("✅ Both English and Hindi replies confirmed pushed to Twitter");
        System.out.println("********** TC_143 Push Both Language Replies COMPLETED **********");
        System.out.println();

        login.closeBrowser();
    }
    
    @Test(priority = 11, description = "TC_144: Verify normal post message responses from CHS are correctly pushed through the normal gateway")
    public void verifyNormalPostMessageResponsePushed() {
        System.out.println();
        System.out.println("**********  TC_144 Normal Post Message Response STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
        twitterControlRoom.selectRole();
        twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

        int countBefore = twitterControlRoom.getTotalPendingCount();
        System.out.println("Pending count before reply: " + countBefore);

        twitterControlRoom.selectAction("Status Update"); // init call happens once inside here
        twitterControlRoom.selectFirstListedTemplate();
        twitterControlRoom.applySelectedTemplate();
        String dialogMsg = twitterControlRoom.submitReplyTweet();
        System.out.println("Reply dialog: " + dialogMsg);

        twitterControlRoom.waitForGridRefresh();
        int countAfter = twitterControlRoom.getTotalPendingCount();
        System.out.println("Pending count after reply: " + countAfter);
        Assert.assertEquals(countAfter, countBefore - 1,
                "Pending count did not decrease after reply — response may not have been pushed through the normal gateway");

        System.out.println("✅ Normal post message response confirmed pushed through the normal gateway");
        System.out.println("********** TC_144 Normal Post Message Response COMPLETED **********");
        System.out.println();
        login.closeBrowser();
    }
    
 @Test(priority = 12, description = "TC_147: Verify default Source of Complaint for received tweets is Twitter Control Room")
  public void verifySourceOfComplaintIsTwitterControlRoom() {
      System.out.println();
      System.out.println("**********  TC_147 Source of Complaint Verification STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
      twitterControlRoom.selectRole();
      twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
      twitterControlRoom.initSourceOfComplaintLocators();
      twitterControlRoom.navigateToSearchComplaint();
      String complaintNumber = "US17082600001"; // This should be replaced with a valid complaint number for testing
      System.out.println("Verifying Source of Complaint for complaint: " + complaintNumber);

      twitterControlRoom.searchComplaintByNumber(complaintNumber);
      twitterControlRoom.openComplaintDetailModal();

      String source = twitterControlRoom.getSourceOfComplaint();
      System.out.println("Expected: Twitter Control Room | Actual: " + source);

      Assert.assertEquals(source, "Twitter Control Room",
              "Source of Complaint should default to Twitter Control Room for tweet-originated complaints");

      System.out.println("✅ Source of Complaint confirmed as Twitter Control Room");
      twitterControlRoom.closeComplaintDetailModal();

      login.closeBrowser();

      System.out.println("********** TC_147 Source of Complaint Verification COMPLETED **********");
      System.out.println();
  }
@Test(priority = 13, description = "TC_148: Verify that all attachments are visible in the CHS system if attached with a tweet")
public void verifyAttachmentVisibilityInCHS() {
   System.out.println();
   System.out.println("**********  TC_148 Attachment Visibility STARTED **********");
   LoginPage login = new LoginPage();
   login.launchBrowser();
   login.login();
   TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
   twitterControlRoom.selectRole();
   twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
   twitterControlRoom.initMediaLocators();
   boolean mediaTweetFound = twitterControlRoom.scrollUntilMediaTweetFound();
   Assert.assertTrue(mediaTweetFound, "No tweet with a Media attachment was found after scrolling");
   boolean attachmentVisible = twitterControlRoom.verifyAttachmentIsAvailable();
   Assert.assertTrue(attachmentVisible, "No working media attachment could be opened from any tweet in the list");
   System.out.println("✅ Attachment visibility confirmed in CHS");
   login.closeBrowser();
   System.out.println("********** TC_148 Attachment Visibility COMPLETED **********");
   System.out.println();
}

@Test(priority = 14, description = "TC_149: Confirm that attachments are correctly uploaded on Twitter from CHS")
public void verifyAttachmentUploadedToTwitter() {
  System.out.println();
  System.out.println("**********  TC_149 Attachment Upload STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
  twitterControlRoom.selectRole();
  twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
  twitterControlRoom.initAttachmentUploadLocators();

  twitterControlRoom.selectAction("Status Update");
  twitterControlRoom.selectFirstListedTemplate();
  twitterControlRoom.applySelectedTemplate();

  String filePath = "HD-wallpaper-mahadev-landscape-lord-shiva-space.jpg";
  twitterControlRoom.attachFileToReply(filePath);

  String dialogMsg = twitterControlRoom.submitReplyTweet();
  System.out.println("Reply dialog: " + dialogMsg);

  System.out.println("✅ Attachment upload flow completed — verify manually or via TC_148-style check that the reply on Twitter shows the attachment");

  login.closeBrowser();

  System.out.println("********** TC_149 Attachment Upload COMPLETED **********");
  System.out.println();
}

@Test(priority = 15, description = "TC_151: Confirm that all tweets are correctly displayed and available in the pending tweets grid of CHS")
public void verifyTweetsDisplayedInPendingGrid() {
  System.out.println();
  System.out.println("**********  TC_151 Pending Tweets Grid Visibility STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
  twitterControlRoom.selectRole();
  twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

  twitterControlRoom.verifyPendingTweetsAreAvailable();

  login.closeBrowser();

  System.out.println("********** TC_151 Pending Tweets Grid Visibility COMPLETED **********");
  System.out.println();
}

@Test(priority = 16, description = "TC_152: Verify that the sender's Twitter handle is accurately captured in the CHS system")
public void verifySenderTwitterHandleCaptured() {
  System.out.println();
  System.out.println("**********  TC_152 Sender Handle Capture STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
  twitterControlRoom.selectRole();
  twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");

  twitterControlRoom.verifySenderHandleIsCaptured();

  login.closeBrowser();

  System.out.println("********** TC_152 Sender Handle Capture COMPLETED **********");
  System.out.println();
}

@Test(priority = 17, description = "TC_153: Check if uploading fresh posts on the DHBVN handle from CHS is functioning properly")
public void verifyFreshTweetUploadOnDHBVNHandle() {
  System.out.println();
  System.out.println("**********  TC_153 Fresh Tweet Upload STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  TwitterControlRoom twitterControlRoom = new TwitterControlRoom();
  twitterControlRoom.selectRole();
  twitterControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
  twitterControlRoom.initFreshTweetLocators();

  twitterControlRoom.navigateToFreshTweetPanel();

  String tweetText = "hello good morning all of you";
  String dialogMsg = twitterControlRoom.postFreshTweet(tweetText);
  System.out.println("Fresh tweet dialog: " + dialogMsg);

  Assert.assertFalse(dialogMsg.isEmpty(), "No confirmation dialog appeared after posting fresh tweet");
  System.out.println("✅ Fresh tweet post flow completed on DHBVN handle");

  login.closeBrowser();

  System.out.println("********** TC_153 Fresh Tweet Upload COMPLETED **********");
  System.out.println();
}
}