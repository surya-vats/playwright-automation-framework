package uhbvntest.socialmedia;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.uhbvnsocialmedia.FacebookControlRoom;
import pages.uhbvnsocialmedia.TwitterControlRoom;
import uhbvn.LoginPage;

public class FacebookControlRoomTest {
  @Test(priority = 1, description = "TC_155: Verify posts tagged to uhbvnpkl handle are received and logged in CHS")
    public void verifyPostsArePresent() {
        System.out.println();
        System.out.println("********** TC_155 Facebook Control Room Verification STARTED **********");

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();

        FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
        facebookControlRoom.selectRole();
        facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
        facebookControlRoom.navigateToFacebookControlRoom();
        facebookControlRoom.verifyPendingCountIsAvailable();

        login.closeBrowser();

        System.out.println("********** TC_155 Facebook Control Room Verification COMPLETED **********");
        System.out.println();
    }
  @Test(priority = 3, description = "TC_159: Verify chat history trail is maintained for each unique Facebook user")
  public void verifyChatHistoryTrailForUniqueUsers() {
      System.out.println();
      System.out.println("********** TC_159 Chat History Trail for Unique Facebook Users STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();

      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();
          facebookControlRoom.selectFirstPost();
          facebookControlRoom.verifyConversationTrailPresent();
          System.out.println("✅ Chat history trail confirmed for the selected Facebook user");
      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_159 Chat History Trail for Unique Facebook Users COMPLETED **********");
  }
  @Test(priority = 4, description = "TC_160: Verify Refresh Facebook Requests option fetches new/updated Facebook posts")
  public void verifyRefreshFacebookRequestsOption() {
      System.out.println();
      System.out.println("********** TC_160 Refresh Facebook Requests Option STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();

      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();
          facebookControlRoom.verifyRefreshFacebookRequestsOption();
          System.out.println("✅ Refresh Facebook Requests option confirmed working");
      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_160 Refresh Facebook Requests Option COMPLETED **********");
  }
  @Test(priority = 5, description = "TC_162: Verify pending Posts  entry is removed from the grid after an action is taken")
  public void verifyEntryRemovedAfterAction() {
      System.out.println();
      System.out.println("**********  TC_162 Removal After Action STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();
      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
		  facebookControlRoom.selectRole();
		  facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
		  facebookControlRoom.navigateToFacebookControlRoom();

		  int countBefore = facebookControlRoom.getTotalPendingCount();
		  System.out.println("Total Pending Count before action: " + countBefore);
		  facebookControlRoom.ignoreLastPendingPost("please discard this post");
		  facebookControlRoom.waitForGridRefresh();
		  int countAfter = facebookControlRoom.getTotalPendingCount();
		  System.out.println("Total Pending Count after action: " + countAfter);
		  Assert.assertEquals(countAfter, countBefore - 1, "Pending count did not decrease by exactly 1 after action");
	  } finally {
		  login.closeBrowser();
	  }
      System.out.println("********** TC_162	 Removal After Action COMPLETED **********");
      System.out.println();
  }
  
  @Test(priority = 6, description = "TC_164: Verify templates are available in both English and Hindi modes")
  public void verifyTemplatesInEnglishAndHindi() {
      System.out.println();
      System.out.println("**********  TC_164 Template Availability in English and Hindi STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();

          // Templates appear directly once a reply-type action is selected - Facebook has
          // no separate "open Template section" step, unlike what was assumed earlier.
          String action = "Status Update";
          facebookControlRoom.selectAction(action);
          System.out.println("Selected action for template check: " + action);

          facebookControlRoom.switchReplyLanguage("English");
          int englishCount = facebookControlRoom.getListedTemplateCount();
          System.out.println("Templates listed in English: " + englishCount);
          Assert.assertTrue(englishCount >= 1, "No templates found in English mode for action: " + action);

          facebookControlRoom.switchReplyLanguage("Hindi");
          int hindiCount = facebookControlRoom.getListedTemplateCount();
          System.out.println("Templates listed in Hindi: " + hindiCount);
          Assert.assertTrue(hindiCount >= 1, "No templates found in Hindi mode for action: " + action);

          System.out.println("English count: " + englishCount + ", Hindi count: " + hindiCount);
          System.out.println("✅ Templates verified in both English and Hindi for action: " + action);

      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_164 Template Availability in English and Hindi COMPLETED **********");
      System.out.println();
  }
  
  @Test(priority = 7, description = "TC_165: Confirm that responses in both English and Hindi from CHS are pushed on Facebook")
  public void verifyBothLanguageRepliesPushedToFacebook() {
      System.out.println();
      System.out.println("**********  TC_165 Push Both Language Replies STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();

          int countBeforeEnglish = facebookControlRoom.getTotalPendingCount();
          System.out.println("Pending count before English reply: " + countBeforeEnglish);

          facebookControlRoom.selectAction("Status Update");
          // Reply Language defaults to English — no switch needed here
          facebookControlRoom.selectAndApplyFirstTemplate();
          String englishDialogMsg = facebookControlRoom.submitReplyPost();
          System.out.println("English reply dialog: " + englishDialogMsg);

          facebookControlRoom.waitForGridRefresh();
          int countAfterEnglish = facebookControlRoom.getTotalPendingCount();
          System.out.println("Pending count after English reply: " + countAfterEnglish);
          Assert.assertEquals(countAfterEnglish, countBeforeEnglish - 1,
                  "Pending count did not decrease after English reply — reply may not have been pushed");

          int countBeforeHindi = countAfterEnglish;
          facebookControlRoom.selectAction("Status Update");
          facebookControlRoom.switchReplyLanguage("Hindi");
          facebookControlRoom.selectAndApplyFirstTemplate();
          String hindiDialogMsg = facebookControlRoom.submitReplyPost();
          System.out.println("Hindi reply dialog: " + hindiDialogMsg);

          facebookControlRoom.waitForGridRefresh();
          int countAfterHindi = facebookControlRoom.getTotalPendingCount();
          System.out.println("Pending count after Hindi reply: " + countAfterHindi);
          Assert.assertEquals(countAfterHindi, countBeforeHindi - 1,
                  "Pending count did not decrease after Hindi reply — reply may not have been pushed");

          System.out.println("✅ Both English and Hindi replies confirmed pushed to Facebook");

      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_165 Push Both Language Replies COMPLETED **********");
      System.out.println();
  }
  @Test(priority = 8, description = "TC_166: Check if normal post message responses from CHS are correctly pushed through the normal gateway on Facebook")
  public void verifyNormalPostMessageResponsePushed() {
      System.out.println();
      System.out.println("**********  TC_166 Normal Post Message Response STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();

          int countBefore = facebookControlRoom.getTotalPendingCount();
          System.out.println("Pending count before reply: " + countBefore);

          facebookControlRoom.selectAction("Status Update"); // init call happens once inside here
          facebookControlRoom.selectAndApplyFirstTemplate();
          String dialogMsg = facebookControlRoom.submitReplyPost();
          System.out.println("Reply dialog: " + dialogMsg);

          facebookControlRoom.waitForGridRefresh();
          int countAfter = facebookControlRoom.getTotalPendingCount();
          System.out.println("Pending count after reply: " + countAfter);
          Assert.assertEquals(countAfter, countBefore - 1,
                  "Pending count did not decrease after reply — response may not have been pushed through the normal gateway");

          System.out.println("✅ Normal post message response confirmed pushed through the normal gateway");

      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_166 Normal Post Message Response COMPLETED **********");
      System.out.println();
  }
  @Test(priority = 9, description = "TC_175: Check if uploading fresh posts on the DHBVN Facebook page from CHS is functioning properly")
  public void verifyFreshPostUploadOnDHBVNPage() {
      System.out.println();
      System.out.println("**********  TC_175 Fresh Post Upload STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();

          String postText = "hello good morning all of you";
          String dialogMsg = facebookControlRoom.postFreshPost(postText);
          System.out.println("Fresh post dialog: " + dialogMsg);

          Assert.assertFalse(dialogMsg.isEmpty(), "No confirmation dialog appeared after posting fresh post");
          System.out.println("✅ Fresh post flow completed on DHBVN Facebook page");

      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_175 Fresh Post Upload COMPLETED **********");
      System.out.println();
  }
  @Test(priority = 10, description = "TC_170: Verify that all attachments are visible in the CHS system if attached with a Facebook post")
  public void verifyAttachmentVisibilityInCHS() {
      System.out.println();
      System.out.println("**********  TC_170 Attachment Visibility STARTED **********");

      LoginPage login = new LoginPage();
      login.launchBrowser();
      login.login();

      FacebookControlRoom facebookControlRoom = new FacebookControlRoom();
      try {
          facebookControlRoom.selectRole();
          facebookControlRoom.verifyLoggedInRole("Social_Media_Control_Room");
          facebookControlRoom.navigateToFacebookControlRoom();

          boolean mediaPostFound = facebookControlRoom.scrollUntilMediaPostFound();
          Assert.assertTrue(mediaPostFound, "No post with a Media attachment was found after scrolling");

          boolean attachmentVisible = facebookControlRoom.verifyAttachmentIsAvailable();
          Assert.assertTrue(attachmentVisible, "No working media attachment could be opened from any post in the list");

          System.out.println("✅ Attachment visibility confirmed in CHS");

      } finally {
          login.closeBrowser();
      }

      System.out.println("********** TC_170 Attachment Visibility COMPLETED **********");
      System.out.println();
  }
}