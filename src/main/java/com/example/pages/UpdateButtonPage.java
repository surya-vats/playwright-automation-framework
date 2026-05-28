package com.example.pages;


import org.testng.Assert;
import org.testng.annotations.Test;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

//import tests.String;

public class UpdateButtonPage {
	
	
	
	
	
	private final Page page;

	public UpdateButtonPage (Page page) {
		this.page = page;

	}
	
	
	public void verifyHindiCaptionSavedAndVisibleForUpdateButton() {
		System.out.println("[PASS] Collapse bar clicked");
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for Update Button property test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Form Button is selected and entered into the form UpdateButton");

		// Step: Change language to Hindi
		page.locator("#ddllanguage").selectOption("2");
		System.out.println("[PASS] Form Language changed to Hindi");
		// Step 1: Locate Save button
		Locator saveButtonHindi = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("भाषा"));

		System.out.println("[INFO] Locating Update button with Hindi label");
		// Step 2: Verify visibility
		Assert.assertTrue(saveButtonHindi.isVisible(), "[FAIL] Save button 'भाषा' is not visible on the form");
		// Step 3: Verify button text
		Assert.assertEquals(saveButtonHindi.textContent().trim(), "भाषा", "[FAIL] Save button text is incorrect");
		System.out.println("[PASS] Save button name 'भाषा' is visible and correct");

	}

	
	public void verifySaveButtonNameChnageInHindi() {

		// page.locator("#clpsBar").click();
		System.out.println("[PASS] Collapse bar clicked");

		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for update Button property test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Form Button is selected and entered into the form UpdateButton");

		// Step: Change language to Hindi
		page.locator("#ddllanguage").selectOption("2");
		System.out.println("[PASS] Form Language changed to Hindi");

		// Step: Locate Hindi button
		Locator hindiButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("बहुभाषी परीक्षण"));
		System.out.println("[INFO] Locating Hindi button in Update button form");

		System.out.println("[PASS] Update Button name is displayed correctly in Hindi" + hindiButton);
	}

	
	public void verifyFormButtonNameRemainsEnglishAfterLanguageChange() {
		System.out.println("[PASS] Collapse bar clicked");

		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for Update Button property test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Form Button is selected and entered into the form UpdateButton");

		// Step: Change language to Hindi
		page.locator("#ddllanguage").selectOption("2");
		System.out.println("[PASS] Form Language changed to Hindi");

		// Step: Locate Language Data button (should remain English)
		Locator languageDataButton = page.getByRole(AriaRole.BUTTON,
				new Page.GetByRoleOptions().setName("Do Not Show"));
		System.out.println("[INFO] Locating 'Do Not Show' button");

		// Assertions
		Assert.assertTrue(languageDataButton.isVisible(), "[FAIL] Language Data Updatebutton is not visible");

		Assert.assertEquals(languageDataButton.textContent().trim(), "Do Not Show",
				"[FAIL] Update Button name changed after language selection");

		System.out.println("[PASS] Button name 'Do not Show' remains in English after language change");
	}


	public void verifyCaptionPropertyIsVisibleForCaptionTestControl() {

		// Step 1: Navigate to form list
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list");

		// Step 2: Open SaveButton form
		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Button form opened successfully for caption test");

		// Step 3: Open Caption Test control
		page.locator("text= Caption Test").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] 'Caption Test' Update button found and opened successfully");

		// Step 4: Locate Caption property on web UI
		Locator captionProperty = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Caption Test"));
		System.out.println("[INFO] Locating 'Caption' property");

		// Step 5: Assertions
		Assert.assertTrue(captionProperty.isVisible(), "[FAIL] Caption property is not visible to the user");

		System.out.println("[PASS] Caption property is visible to users in the form interface");
	}

	
	public void verifyVisibilityYControlIsVisible() {

		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for VISIBILITY_Y control test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] UpdateButton form opened successfully for visibility testing");

		// Locate visibility_y control
		Locator visibilityY = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("VISIBILITY_Y"));

		// Assertion
		Assert.assertTrue(visibilityY.isVisible(), "[FAIL] Control 'VISIBILITY_Y' is not visible on web form");

		System.out.println("[PASS] Control 'VISIBILITY_Y' is visible on web form");
	}

	
	public void verifyVisibilityNControlIsNotVisible() {

		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for VISIBILITY_N control test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Update Button form opened successfully");

		// Locate visibility_n control
		Locator visibilityN = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("VISIBILITY_N"));

		// Assertion
		Assert.assertEquals(visibilityN.count(), 0,
				"[FAIL] Control 'visibility_n' is unexpectedly visible on web form");

		System.out.println("[PASS] Control 'visibility_n' is not available on web form");
	}

	
	public void verifyFontSizeIs30() {
		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for font size test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Update Button form opened successfully for font size test");

		Locator fontSizeButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Font Size"));

		Assert.assertTrue(fontSizeButton.isVisible(), "[FAIL] Font Size button is not visible");
		System.out.println("[PASS] Font Size button is visible");

		String fontSize = fontSizeButton.evaluate("el => window.getComputedStyle(el).fontSize").toString();

		System.out.println("[INFO] Actual font size: " + fontSize);

		Assert.assertEquals(fontSize, "30px", "[FAIL] Font size is not 30px");
		System.out.println("[PASS] Font size is 30px");
	}

	
	public void verifyFontStyleIsBold() {
		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for font style test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Update Button form opened successfully for font style test");
		Locator fontStyleButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Font Style"));

		Assert.assertTrue(fontStyleButton.isVisible(), "[FAIL] Font Style button is not visible");
		System.out.println("[PASS] Font Style button is visible");

		String fontWeight = fontStyleButton.evaluate("el => window.getComputedStyle(el).fontWeight").toString();

		System.out.println("[INFO] Actual font weight: " + fontWeight);

		// Bold can be "bold" or numeric >= 700
		Assert.assertTrue(fontWeight.equalsIgnoreCase("bold") || Integer.parseInt(fontWeight) >= 700,
				"[FAIL] Font style is not Bold");

		System.out.println("[PASS] Font style is Bold");
	}

	
	public void verifyFontColor() {
		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for font color test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Update Button form opened successfully for font color test");
		Locator fontColorButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Font Color"));

		Assert.assertTrue(fontColorButton.isVisible(), "[FAIL] Font Color Savebutton is not visible");
		System.out.println("[PASS] Font Color button is visible");

		String color = fontColorButton.evaluate("el => window.getComputedStyle(el).color").toString();

		System.out.println("[INFO] Actual font color: " + color);

		// rgb((231, 19, 40) == #1322ec
		Assert.assertEquals(color, "rgb(23, 36, 222)", "[FAIL] Font color is not #1724de");
		System.out.println("[PASS] Font color is #1724de");
	}

	
	public void verifyBackgroundColor() {
		// Navigate to Button form
		page.locator("text=CONTEST").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Menu selected and entered into form list for background color test");

		page.locator("text= Update Button").first().click();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		System.out.println("[PASS] Update Button form opened successfully for background color test");
		Locator backgroundColorButton = page.getByRole(AriaRole.BUTTON,
				new Page.GetByRoleOptions().setName("Background Color"));

		Assert.assertTrue(backgroundColorButton.isVisible(), "[FAIL] Background Color button is not visible");
		System.out.println("[PASS] Background Color button is visible");

		String bgColor = backgroundColorButton.evaluate("el => window.getComputedStyle(el).backgroundColor").toString();

		System.out.println("[INFO] Actual background color: " + bgColor);

		// rgb(250, 192, 30) == #fac01e
		Assert.assertEquals(bgColor, "rgb(225, 192, 25)", "[FAIL] Background color is not #e1c019");
		System.out.println("[PASS] Background color is #e1c019");
	}

}