package wbomstest;
import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.Planned_Outage_Dashboard_Page;
import com.api.ComplaintApiHelper;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;

import org.testng.Assert;
import com.microsoft.playwright.APIRequestContext;
public class Planned_Outage_Dashboard_Test {
	@Test(priority = 1, description = "TC_001 and TC_002 Validate Planned outage requests are received in real-time in the Planned Outage module From WFM Module")
	public void validatePlannedOutageOnDashboard() {
		System.out.println();
		System.out.println("**********  Planned Outage Dashboard Verification STARTED **********");
		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole(); // Scroll then select role
		// outage.debugPrintAllLinks(); // ✅ Debug: Print all links to verify correct
		// page load
		outage.navigateToOutageModule(); // Click Outage na v link
		outage.verifyPendingForApprovalCount(); // ✅ Assert count >= 1
		outage.clickActionOnPendingRequest(); // Click Action

		System.out.println("********** TC_001 and TC_002   Planned Outage Dashboard Verification COMPLETED **********");
		System.out.println();
	}

	@Test(priority = 2, description = "TC_003 - Ensure Work Order type filter is available on Planned Outage Dashboard and activities are filtered correctly")
	public void validateWorkOrderTypeFilter() throws InterruptedException {
		System.out.println();
		System.out.println("**********  TC_003 Work Order Type Filter Test STARTED **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole();
		outage.navigateToOutageModule();

		// TC_003 - Open Work Order Type dropdown
		// TC_003 - Open Work Order Type dropdown
		outage.initTC003Locators(); // ✅ Just init locators, no dropdown click here

		// Select each type one by one and search
		String[] workOrderTypes = { "Breakdown Restoration", "Preventive Maintenance", "New Erection Work" };

		for (String type : workOrderTypes) {
			System.out.println("--------------------------------------------");
			System.out.println("Testing Work Order Type: " + type);
			outage.selectWorkOrderTypeAndSearch(type);
		}

		System.out.println("--------------------------------------------");
		System.out.println("**********  TC_003 Work Order Type Filter Test COMPLETED ✅ **********");
		System.out.println();
	}

	@Test(priority = 3, description = "TC_004 - Ensure Voltage type filter is available on Planned Outage Dashboard and activities filtered correctly by voltage level")
	public void validateVoltageTypeFilter() throws InterruptedException {
		System.out.println();
		System.out.println("**********  TC_004 Voltage Type Filter Test STARTED **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole();
		outage.navigateToOutageModule();

		// ✅ Just init locators, no dropdown click here
		outage.initTC004Locators();

		// Select each voltage type one by one and search
		String[] voltageTypes = { "DT", "11 KV", "33 KV", "Select All" };

		for (String voltage : voltageTypes) {
			System.out.println("--------------------------------------------");
			System.out.println("Testing Voltage Type: " + voltage);
			outage.selectVoltageTypeAndSearch(voltage);
		}

		System.out.println("--------------------------------------------");
		System.out.println("**********  TC_004 Voltage Type Filter Test COMPLETED ✅ **********");
		System.out.println();
	}

	@Test(priority = 4, description = "TC_005 - Validate all activities for which shutdown requests are pending are displayed under Pending for Approval section")
	public void validatePendingForApprovalSection() {
		System.out.println();
		System.out.println("**********  TC_005 Pending For Approval Section Test STARTED **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole();
		outage.navigateToOutageModule();

		// ✅ Verify activities are displayed under Pending for Approval
		outage.verifyPendingForApprovalCount();

		System.out.println("**********  TC_005 Pending For Approval Section Test COMPLETED ✅ **********");
		System.out.println();
	}

	@Test(priority = 5, description = "TC_006 - Validate that the route node point data is correctly captured in the planned outage request, along with current status and expected status")
	public void validateRouteNodePointData() {
		System.out.println();
		System.out.println("**********  TC_006 Route Node Point Data Test STARTED **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole();
		outage.navigateToOutageModule();

		// ✅ Click View Map for the activity and verify route node point data
		outage.clickViewMapButton();
		outage.verifyRouteNodePointData();
		outage.closeMapModal();

		System.out.println("**********  TC_006 Route Node Point Data Test COMPLETED ✅ **********");
		System.out.println();
	}

	@Test(priority = 6, description = "TC_007 - Validate On Selection of View Map button  work area and shutdown details are visble on the map")
	public void ValidateOnMapButton() {
		System.out.println();
		System.out.println(
				"**********  TC_007 Validate On Selection of View Map button  work area and shutdown details are visble on the map started **********");

		// Launch browser and login
		LoginPage login = new LoginPage();
		login.launchBrowser();
		login.login();

		// Page flow
		Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
		outage.scrollAndSelectRole();
		outage.navigateToOutageModule();

		// ✅ Click View Map for the activity and verify route node point data

		outage.clickViewMapButtonTC007();
		outage.getSubstationNameFromMap();

		outage.closeMapModalTC007();

		System.out.println(
				"**********  TC_007 Validate On Selection of View Map button  work area and shutdown details are visble on the map completed **********");
		System.out.println();
	}

   @Test(priority = 7, description = "TC_009 - Validate that only authorized officer AE-Tech, D-Tech, DM can take action on pending outage requests")
    public void validateOfficerActionOnPendingOutage() {
        System.out.println();
        System.out.println("**********  TC_009 Officer Action On Pending Outage Test STARTED **********");
 
        // Launch browser and login once - all three roles are switched within the same session
        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.login();
 
        Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
 
        // ── DM officer action ───────────────────────────────────────────────
        System.out.println("--------------------------------------------");
        System.out.println("Validating DM officer action on pending outage");
        outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
        outage.navigateToOutageModule();
        outage.openConfigurationMenu();
        outage.scrollToElement("#button_29457_2"); // Scroll to DM action button
        outage.clickOfficerActionButton("#button_29457_1");
        outage.selectActionType("3");
 	
        // CAUTION: codegen recorded a direct page.navigate() to this detailed outage form
        // using session-specific tokens (timestamp + encoded division/outage IDs) baked into
        // the query string. Confirm with a fresh recording whether this is really a full
        // navigate or a postback before relying on this URL long-term.
        // outage.page.navigate("<form URL captured from codegen — see prior recording>");
 
        outage.setOutageStartDateTime("17", "5:40 PM");
        outage.setOutageEndDateTime("17", "10:50 PM");
        outage.validateOutageTime();
//        outage.saveOfficerAction();
// 
//        outage.navigateHome();

        outage.scrollToElement("#homeicon"); // Scroll to DM action button
        outage.clickOfficerActionButton("#homeicon"); // Click home icon to refresh and verify action saved
        System.out.println("DM action validated ✅");

     outage.goBackToProjectList();
    outage.clickBackLink();

        // ── AE-Tech officer action ──────────────────────────────────────────
        System.out.println("--------------------------------------------");
        System.out.println("Validating AE-Tech officer action on pending outage");
        
        outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_AE_TECH);
        outage.navigateToOutageModule();
        outage.clickOfficerActionButton("#button_29457_2");
        outage.selectActionType("2");
        outage.selectReasonCode("2");
        outage.saveOfficerAction();
 
        outage.navigateHome();
        outage.goBackToProjectList();
        outage.clickBackLink();
        System.out.println("AE-Tech action validated ✅");
 
        // ── D-Tech (DE Tech) officer action ─────────────────────────────────
        System.out.println("--------------------------------------------");
        System.out.println("Validating D-Tech officer action on pending outage");
        outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DE_TECH);
        outage.navigateToOutageModule();
        outage.clickOfficerActionButton("#button_29457_1");
        outage.selectActionType("1");
        outage.selectReasonCode("2");
        outage.saveOfficerAction();
 
        // Same dynamic-URL caution as the DM flow above.
        // outage.page.navigate("<confirmation form URL captured from codegen — see prior recording>");
        outage.navigateHome();
        System.out.println("D-Tech action validated ✅");
 
        System.out.println("**********  TC_009 Officer Action On Pending Outage Test COMPLETED ✅ **********");
        System.out.println();
    }
    
@Test(priority = 8, description = "TC_010 - Validate that if an officer discards any planned outage request, the requested activity should be cancelled and associated data is removed from the dashboard.")
   public void validateOfficerDiscardPendingOutage() {
       System.out.println();
       System.out.println("**********  TC_010 Officer Action to discard Pending Outage Test STARTED **********");

       // Launch browser and login once - all three roles are switched within the same session
       LoginPage login = new LoginPage();
       login.launchBrowser();
       login.login();
     //  login.verifyLoggedInRole("9155208902"); 

       Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

       // ── DM officer action ───────────────────────────────────────────────
       System.out.println("--------------------------------------------");
       System.out.println("Validating DM officer action on pending outage");
       outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
       outage.navigateToOutageModule();
       outage.openConfigurationMenu();
       outage.scrollToElement("#button_29457_1"); // Scroll to DM action button
       outage.clickOfficerActionButton("#button_29457_1");
       outage.selectActionType("1");
       outage.scrollToElement("#homeicon"); // Scroll to DM action button
       outage.clickOfficerActionButton("#homeicon"); // Click home icon to refresh and verify action saved
       System.out.println("Discard action get validated ✅");
       
   }

@Test(priority = 9, description = "TC_011 - Validate that selecting \"merge with existing\" option shows active scheduled outages from the same")
public void validateOfficerMapPendingOutage() {
    System.out.println();
    System.out.println("**********  TC_011 Officer Action selecting \"merge with existing\" option shows Test STARTED **********");

    // Launch browser and login once - all three roles are switched within the same session
    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();
   // login.verifyLoggedInRole("9155208902"); 

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    // ── DM officer action ───────────────────────────────────────────────
    System.out.println("--------------------------------------------");
    System.out.println("Validating DM officer action on pending outage");
    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902"); 
    outage.openConfigurationMenu();
    outage.scrollToElement("#button_29457_1"); // Scroll to DM action button
    outage.clickOfficerActionButton("#button_29457_1");
    outage.selectActionType("2");
    outage.scrollToElement("#homeicon"); // Scroll to DM action button
    outage.clickOfficerActionButton("#homeicon"); // Click home icon to refresh and verify action saved
    System.out.println("merge with existing fa get validated ✅");
    
}
@Test(priority = 10, description = "TC_012 - Validate that If Network validations are not met the error message should be displayed ")
public void validateErrormessageDisplayed() {
    System.out.println();
    System.out.println("**********  TC_012 Officer Action merged with existing fault show error Test STARTED **********");

    // Launch browser and login once - all three roles are switched within the same session
    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();
  

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    // ── DM officer action ───────────────────────────────────────────────
    System.out.println("--------------------------------------------");
    System.out.println("Validating DM officer margin with existing fault on pending outage");
    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902"); 
    outage.openConfigurationMenu();
    outage.verifyPendingForApprovalCount();
    outage.scrollToElement("#button_29457_1"); // Scroll to DM action button
    outage.clickOfficerActionButton("#button_29457_1");
    outage.selectActionType("2");
    outage.scrollToElement("#homeicon"); // Scroll to DM action button
    outage.clickOfficerActionButton("#homeicon"); // Click home icon to refresh and verify action saved
    System.out.println("merge with existing fa get validated ✅");
    
}
@Test(priority = 11, description = "TC_013 - Validate that when mapping an outage in Existing Outage, the scheduling details are adopted from the existing outage.")
public void validateSchedulingDetailsAdoptedOnMapping() {
    System.out.println();
    System.out.println("**********  TC_013 Mapping with Existing Outage - Time Slot Adoption Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    // ── DM role - Map with Existing Outage ──────────────────────────────
    System.out.println("--------------------------------------------");
    System.out.println("Validating time slot adoption on mapping with existing outage (DM role)");
    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");
    outage.openConfigurationMenu();

    // ── Capture time slot of the existing outage BEFORE mapping ─────────
    outage.scrollToElement("#button_29457_1");
    String timeSlotBefore = outage.getExistingOutageTimeSlot();
    System.out.println("Existing outage time slot (before mapping): " + timeSlotBefore);

    // ── Perform officer action - select 'Map with Existing Outage' ───────
    outage.clickOfficerActionButton("#button_29457_1");
    outage.selectActionType("3");

    // ── Capture time slot of the new activity AFTER mapping ─────────────
    String timeSlotAfter = outage.getNewActivityTimeSlotAfterMapping();
    System.out.println("New activity time slot (after mapping): " + timeSlotAfter);

    // ── Assert time slots match ──────────────────────────────────────────
    org.testng.Assert.assertEquals(timeSlotAfter, timeSlotBefore,
            "Time slot of new activity does not match the existing outage time slot");
    System.out.println("✅ Time slot adoption validated - New activity adopted time slot: " + timeSlotAfter);

    // ── Navigate home to close session cleanly ───────────────────────────
    outage.scrollToElement("#homeicon");
    outage.clickOfficerActionButton("#homeicon");

    System.out.println("**********  TC_013 PASSED **********");
}
@Test(priority = 12, description = "TC_014 - Validate that scheduling a fresh outage with invalid date/time range shows a validation error dialog")
public void validateScheduleNewOutageErrorDialog() {
    System.out.println();
    System.out.println("**********  TC_014 Schedule New Outage - Validation Error Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    System.out.println("--------------------------------------------");
    System.out.println("Validating Schedule New Outage error dialog (DM role)");

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");
    outage.openConfigurationMenu();
    outage.verifyPendingForApprovalCount();

    outage.scrollToElement("#button_29457_1");
    outage.clickOfficerActionButton("#button_29457_1");

    // Select "Schedule New Outage" from action dropdown (option 3)
    outage.selectScheduleNewOutage();

    // CAUTION: page.navigate() with session-specific query string captured by codegen is fragile.
    // Uncomment and update only after confirming the URL pattern is stable across sessions.
    // outage.page.navigate("<schedule new outage form URL — see codegen recording>");

    // Enter invalid date/time: End date same as Start, but triggers validation error
    // Start: 22nd June, 12:00 AM
    outage.selectStartDate("22");
    outage.selectStartTime("12:00 AM");

    // End: 22nd June, 1:50 AM — same date triggers validation error dialog
    outage.selectEndDate("22");
    outage.selectEndTime("1:50 AM");

    // Click Validate Time — expect error dialog to appear and be dismissed
    outage.verifyValidationErrorDialog();

    System.out.println("**********  TC_014 PASSED ✅ - Validation error dialog appeared as expected **********");
    System.out.println();
}
@Test(priority = 13, description = "TC_015 - Validate that scheduling a fresh outage with current/backdate time slot shows a validation error dialog")
public void validateScheduleNewOutageBackdateError() {
    System.out.println();
    System.out.println("**********  TC_015 Schedule New Outage - Backdate/Current Time Slot Error Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    System.out.println("--------------------------------------------");
    System.out.println("Validating Schedule New Outage backdate error dialog (DM role)");

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");
    outage.openConfigurationMenu();
    outage.verifyPendingForApprovalCount();

    outage.scrollToElement("#button_29457_1");//
    outage.clickOfficerActionButton("#button_29457_1");

    // Select "Schedule New Outage" from action dropdown (option 3)
    outage.selectScheduleNewOutage();

    // CAUTION: session-specific navigate URL commented out — same as TC_014
    // outage.page.navigate("<schedule new outage form URL — see codegen recording>");

    // Enter backdate/current time slot — past or current date triggers validation error
    // Start: 22nd June (past date), 12:00 AM
    outage.selectStartDate("22");
    outage.selectStartTime("12:00 AM");

    // End: 22nd June, 1:50 AM — both in past/current, triggers backdate error dialog
    outage.selectEndDate("22");
    outage.selectEndTime("1:50 AM");

    // Click Validate Time — expect backdate/current slot error dialog
    outage.verifyValidationErrorDialog();

    System.out.println("**********  TC_015 PASSED ✅ - Backdate/Current time slot error dialog appeared as expected **********");
    System.out.println();
}

@Test(priority = 14, description = "TC_017 - Validate that the user has the option to enter the new switching sequence on Scheduled Planned Outage Page")
public void validateEditSwitchingSequenceOption() {
    System.out.println();
    System.out.println("**********  TC_017 Edit Switching Sequence Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    outage.navigateToScheduledShutdowns();
    outage.clickScheduledOutageActionButton();

    // ✅ Core assertion: Edit Switching Sequence option is available
    outage.selectEditSwitchingSequenceOption();

    outage.clickEditSwitchingSequenceButton();
    outage.enterNewSwitchingSequence("new switch plan for automation");

    System.out.println("**********  TC_017 PASSED ✅ - Edit Switching Sequence flow completed **********");
    System.out.println();
}

@Test(priority = 15, description = "TC_019 - Validate after the activity has been scheduled, the activity moves to the Confirmation Overdue section")
public void validateActivityMovesToConfirmationOverdue() {
    System.out.println();
    System.out.println("**********  TC_019 Confirmation Overdue Section Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ✅ Core assertion: scheduled activity is present under Confirmation Overdue
    outage.verifyConfirmationOverdueSection();

    // Optional: confirm it's the expected activity by opening its details
    outage.openConfirmationOverdueActivityDetails();

    System.out.println("**********  TC_019 PASSED ✅ - Activity found under Confirmation Overdue section **********");
    System.out.println();
}
@Test(priority = 16, description = "TC_020 - Validate Switching Sequence can be changed for the activity pending in Confirmation Overdue section")
public void validateEditSwitchingSequenceFromConfirmationOverdue() {
    System.out.println();
    System.out.println("**********  TC_020 Edit Switching Sequence from Confirmation Overdue Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // Navigate to Confirmation Overdue and confirm activity is present
    outage.verifyConfirmationOverdueSection();

    // ✅ Core assertion + flow: Edit Switching Sequence option available and editable
    outage.selectEditSwitchingSequenceFromOverdue();
    outage.editExistingSwitchingSequence("edited switch plan");

    outage.finishSwitchingSequenceEdit();

    System.out.println("**********  TC_020 PASSED ✅ - Switching sequence successfully edited from Confirmation Overdue **********");
    System.out.println();
}

 @Test(priority = 17, description = "TC_021 - Validate when activity in Confirmed Planned Outage (Scheduled Shutdowns) is discarded, it moves to Pending for Approval")
public void validateDiscardFromScheduledShutdownsMovesToPendingApproval() {
    System.out.println();
    System.out.println("**********  TC_021 Discard Scheduled Outage - Verify Pending for Approval Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Step 1: Open Scheduled Shutdowns, select first outage, capture feeder name ──
    outage.clickScheduledShutdownsCard();
    String feederName = outage.selectFirstScheduledOutageAndCaptureFeeder();
    System.out.println("Feeder to be discarded: " + feederName);

    // ── Step 2: Discard the selected outage ────────────────────────────────────────
    outage.clickActionOnScheduledOutage();
    outage.selectDiscardOption();
    outage.saveDiscardAction();
    System.out.println("Outage discarded ✅");

    // ── Step 3: Verify discarded feeder appears in Pending for Approval ───────────
    outage.verifyDiscardedFeederInPendingApproval(feederName);

    System.out.println("**********  TC_021 PASSED ✅ - Discarded activity found in Pending for Approval **********");
    System.out.println();
}


@Test(priority = 18, description = "TC_023 - Validate if an outage is planned for tomorrow it appears under the Tomorrow Outages section with correct shutdown date")
public void validateTomorrowOutagesSection() {
    System.out.println();
    System.out.println("**********  TC_023 Tomorrow Outages Section Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Step 1: Click Tomorrow Outages card ────────────────────────────────
    outage.clickTomorrowOutagesCard();

    // ── Step 2: Select first activity and scroll to shutdown date/time ─────
    outage.selectFirstTomorrowOutageActivity();

    // ── Step 3: Assert shutdown start time is tomorrow's date ──────────────
    outage.verifyShutdownDateIsTomorrow();

    System.out.println("**********  TC_023 PASSED ✅ - Tomorrow's outage found with correct shutdown date **********");
    System.out.println();
}

@Test(priority = 19, description = "TC_024 - Validate that a confirmed shutdown activity moves from Confirmation Overdue to Scheduled-Not Started section")
public void validateConfirmedActivityMovesToScheduledNotStarted() {
    System.out.println();
    System.out.println("**********  TC_024 Confirmation Overdue → Scheduled-Not Started Test STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Step 1: Open Confirmation Overdue, capture feeder name ─────────
    String feederName = outage.clickConfirmationOverdueCardAndCaptureFeeder();

    // ── Step 2: Confirm the activity and save ───────────────────────────
    outage.clickConfirmationOverdueActionButton();
    outage.confirmOutageAndSave();

    // ── Step 3: Verify it now appears in Scheduled-Not Started ─────────
    outage.verifyFeederInScheduledNotStarted(feederName);

    System.out.println("**********  TC_024 PASSED ✅ - Confirmed activity found in Scheduled-Not Started **********");
    System.out.println();
}

@Test(priority = 20, description = "TC_025 - Validate that a shutdown activity available under Scheduled Planned Outage section can still be rescheduled")
public void validateRescheduleOptionForScheduledOutage() {
  System.out.println();
  System.out.println("**********  TC_025 Reschedule Option Test STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

  outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
  outage.navigateToOutageModule();
  login.verifyLoggedInRole("9155208902");

  // ── Step 1: Open Scheduled Shutdowns, select first outage, capture feeder name ──
  outage.clickScheduledShutdownsCard();
  String feederName = outage.selectFirstScheduledOutageAndCaptureFeeder();
  System.out.println("Feeder to be rescheduled: " + feederName);

  // ── Step 2: Click Action, verify Reschedule option is available ────────────
  outage.clickActionOnScheduledOutage();
  outage.verifyRescheduleOptionAvailable();

  // ── Step 3: Select Reschedule and save new date/time ────────────────────────
  outage.rescheduleShutdownActivity();
  
  System.out.println("Outage discarded ✅");
  System.out.println("**********  TC_025 PASSED ✅ - Reschedule option validated and executed **********");
  System.out.println();
}

@Test(priority = 20, description = "TC_026 - Validate that a Reschdule option should be avialable in Sschdule Planned outage section")
public void validateTommarowOutageConfirmation() {
  System.out.println();
  System.out.println("**********  TC_026 Reschedule Option Test STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

  outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
  outage.navigateToOutageModule();
  login.verifyLoggedInRole("9155208902");

  // ── Step 1: Open Scheduled Shutdowns, select first outage, capture feeder name ──
  outage.clickScheduledShutdownsCard();
  String feederName = outage.selectFirstScheduledOutageAndCaptureFeeder();
  System.out.println("Feeder to be rescheduled: " + feederName);

  // ── Step 2: Click Action, verify Reschedule option is available ────────────
  outage.clickActionOnScheduledOutage();
  outage.verifyRescheduleOptionAvailable();

  // ── Step 3: Select Reschedule and save new date/time ────────────────────────
  outage.rescheduleShutdownActivity();
  
  System.out.println("Outage discarded ✅");
  System.out.println("**********  TC_026 PASSED ✅ - Reschedule option validated and executed **********");
  System.out.println();
}


@Test(priority = 21, description = "TC_029 - Validate when the shutdown activity time has started, the activity moves to Time Started (Pending for Validation) section")
public void validateActivityMovesToTimeStartedSection() {
  System.out.println();
  System.out.println("**********  TC_029 Time Started (Pending for Validation) Test STARTED **********");
  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
  outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
  outage.navigateToOutageModule();
  login.verifyLoggedInRole("9155208902");
  // ── Step 1: Click card, verify card count matches listed activities ────
  outage.clickTimeStartedCardAndVerifyCount();
  // ── Step 2: Verify Shutdown Start Time on first activity is today ──────
  outage.verifyShutdownStartTimeIsToday();
  outage.navigateHome();
  System.out.println("**********  TC_029 PASSED ✅ - Activity found in Time Started (Pending for Validation) with correct date **********");
  System.out.println();
}

@Test(priority = 22, description = "TC_030 - Validate officer can only view the activity once it has moved to Time Started (Pending for Validation) section, no other action can be taken")
public void validateOfficerCanOnlyViewTimeStartedActivity() {
  System.out.println();
  System.out.println("**********  TC_030 Officer View-Only Access Test STARTED **********");

  LoginPage login = new LoginPage();
  login.launchBrowser();
  login.login();

  Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

  outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
  outage.navigateToOutageModule();
  login.verifyLoggedInRole("9155208902");

  // ── Core assertion: only View option available, no other actions ──────
  outage.verifyOnlyViewAvailableForTimeStartedActivity();

  System.out.println("**********  TC_030 PASSED ✅ - Officer can only view activity, no other action available **********");
  System.out.println();
}

@Test(priority = 23, description = "TC_035 - Validate once the switch plan is approved by the SSO, the shutdown activity can be viewed by the Officer and moves towards ongoing planned outage under desired voltage level")
public void validateActivityMovesToOngoingAfterSSOApproval() {
    System.out.println();
    System.out.println("**********  TC_035 SSO Approval - Activity Moves to Ongoing STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Core action + assertion: activity moves to Ongoing after SSO approval ──
    outage.approveSwitchPlanAndVerifyMovedToOngoing();

    System.out.println("**********  TC_035 PASSED ✅ - Activity moved to Ongoing Planned Outage after SSO approval **********");
    System.out.println();
}
@Test(priority = 24, description = "TC_039 - Validate that remaining time is displayed for each scheduled outage under 'Scheduled Not Started' section on selecting Shutdown Action button")
public void validateRemainingTimeDisplayedForScheduledNotStarted() {
    System.out.println();
    System.out.println("**********  TC_039 Scheduled Not Started - Remaining Time Display STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Core action + assertion: remaining time shown for Scheduled Not Started activity ──
    outage.verifyRemainingTimeDisplayedForScheduledNotStarted();

    System.out.println("**********  TC_039 PASSED ✅ - Remaining time displayed for Scheduled Not Started activity **********");
    System.out.println();
}

@Test(priority = 26, description = "TC_043 - Validate clearance cannot be given by AE-Tech, DE-Tech, DM, SSO until all activities mapped with the shutdown are marked completed by the field team")
public void validateClearanceBlockedUntilActivitiesClosed() {
    System.out.println();
    System.out.println("**********  TC_043 Clearance Blocked Before Closure STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Core action + assertion: clearance blocked, error dialog shown ──
    outage.attemptClearanceBeforeAllActivitiesClosed();

    System.out.println("**********  TC_043 PASSED ✅ - Clearance correctly blocked until activities closed **********");
    System.out.println();
}

@Test(priority = 26, description = "TC_044 - Validate restoration cannot be given by AE-Tech or DE-Tech, only SSO has authority to restore the Planned Outage activity")
public void validateRestorationBlockedForUnauthorizedRole() {
    System.out.println();
    System.out.println("**********  TC_044 Restoration Blocked - Unauthorized Role STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Core action + assertion: restoration blocked, authorization error shown ──
    outage.attemptRestorationAsUnauthorizedRole();

    System.out.println("**********  TC_044 PASSED ✅ - Restoration correctly blocked for unauthorized role **********");
    System.out.println();
}

@Test(priority = 27, description = "TC_045 - Validate at the time of clearance, incremental remarks entered by crew are available on Clearance screen to all concerning officers and SSO, including timestamps")
public void validateIncrementalCrewRemarksWithTimestamp() {
    System.out.println();
    System.out.println("**********  TC_045 Incremental Crew Remarks With Timestamp STARTED **********");

    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();

    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Core action + assertion: crew remarks with timestamp visible on Clearance screen ──
    outage.verifyCrewRemarksWithTimestampOnClearanceScreen();

    System.out.println("**********  TC_045 PASSED ✅ - Crew remarks with timestamp are visible on Clearance screen **********");
    System.out.println();
   
}

@Test(priority = 28, description = "TC_048 - Validate consumer complaints in impacted area are auto-grouped with Planned Outage by OMS")
public void validateComplaintAutoGroupingWithShutdown() {
    System.out.println();
    System.out.println("**********  TC_048 Complaint Auto-Grouping With Shutdown Test STARTED **********");

    // ── Step 1: Register complaint via API (no login needed for this call) ──
    Playwright playwright = Playwright.create();
    APIRequestContext apiRequestContext = playwright.request().newContext();

    APIResponse response = ComplaintApiHelper.registerComplaint(apiRequestContext, "0786", "105607835");
    Assert.assertEquals(response.status(), 200, "Complaint API call failed");

    JsonObject outer = JsonParser.parseString(response.text()).getAsJsonObject();
    Assert.assertEquals(outer.get("result").getAsString(), "1", "Complaint registration failed");

    String complaintId = ComplaintApiHelper.extractComplaintId(response);
    System.out.println("Registered complaint ID: " + complaintId);

    // ── Step 2: Login as DM and navigate to shutdown grid ──
    LoginPage login = new LoginPage();
    login.launchBrowser();
    login.login();

    Planned_Outage_Dashboard_Page outage = new Planned_Outage_Dashboard_Page();
    outage.scrollAndSelectRole(Planned_Outage_Dashboard_Page.ROLE_DM);
    outage.navigateToOutageModule();
    login.verifyLoggedInRole("9155208902");

    // ── Step 3: Click 11 KV Shutdown card, scroll grid, open complaint list ──
    outage.click11KVShutdownCard();
    outage.scrollToShutdownGrid();
    outage.clickComplaintCountForFeeder("KUTHIPARA 11 KV");
    // ── Step 4: Verify API-registered complaint appears in grouped list ──
    boolean found = outage.verifyComplaintPresent(complaintId);
    Assert.assertTrue(found, "API-registered complaint " + complaintId + " not found in shutdown's grouped complaints");

    apiRequestContext.dispose();
    playwright.close();

    System.out.println("**********  TC_048 PASSED ✅ - Complaint auto-grouped with shutdown as expected **********");
    System.out.println();
}
}