package uhbvn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.Locator;

public class CommercialComplaintActionPage extends BasePage {
	
	public String commercialComplaintNumber;
	
	
	
	public void selectProjectAndRole() {

		page.waitForLoadState();

		
		page.locator("a[title='bsk_panchkula,1618']").click();

		page.waitForLoadState();
		page.waitForTimeout(2000);

		System.out.println("Role Selected");
	}
	
	public void openComplaintRegistrationPage() {

		System.out.println();
		System.out.println("========== OPENING COMPLAINT REGISTRATION PAGE ==========");

		// Menu
		page.locator("#clpsBar").click();
		System.out.println("Menu Opened");
		page.waitForTimeout(1000);

		// Complaint Menu
		page.locator("#span980").click();
		page.waitForTimeout(1000);

		// Complaint Registration
		page.locator("#a10178").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Complaint Registration Page Opened");
	}
	public void registerCommercialComplaintAndStoreComplaintNumber() {

		System.out.println();
		System.out.println("========== REGISTERING COMMERCIAL COMPLAINT ==========");

		// Complaint Type
		page.locator("#ctrl104329").selectOption("Meter Complaints");
		page.waitForTimeout(1000);

		// Complaint Sub Type
		page.locator("#ctrl104328").selectOption("Inspect and Check correctness");
		page.waitForTimeout(1000);

		// Mobile Number
		page.locator("#ctrl109491").fill("9992233321");
		page.locator("#ctrl109490").click();
		page.waitForTimeout(3000);

		// Consumer
		Locator house200 = page.locator("td[title='House No 200 to 400 Sector 27'] label.clickableLabel");
		Locator awho = page.locator("td[title='AWHO Society Sector 27'] label.clickableLabel");

		if (house200.isVisible()) {

			house200.click();
			System.out.println("Selected : House No 200 to 400 Sector 27");

		} else if (awho.isVisible()) {

			awho.click();
			System.out.println("Selected : AWHO Society Sector 27");

		} else {

			Assert.fail("No Consumer Found.");

		}

		page.waitForTimeout(2000);

		// Remarks
		page.locator("#ctrl104367").scrollIntoViewIfNeeded();
		page.locator("#ctrl104367").fill("Automation Testing - Commercial Complaint");

		LoginPage.alertMessage = "";

		// Submit
		page.locator("#ctrl104369").click();
		page.waitForTimeout(4000);

		Matcher matcher = Pattern.compile("(UM\\d+)").matcher(LoginPage.alertMessage);
		Assert.assertTrue(matcher.find(), "Commercial Complaint Number not found in alert message.");

		commercialComplaintNumber = matcher.group();

		System.out.println("Commercial Complaint Number : " + commercialComplaintNumber);
		System.out.println("Commercial Complaint Registered Successfully.");
	}
	
	public void backToRoleSelection() {

		System.out.println();
		System.out.println("========== BACK TO ROLE SELECTION ==========");

		page.locator("#usericon").click();
		page.waitForTimeout(1000);

		page.locator("#btnbak").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Role Selection Page Opened Successfully.");
	}

	
	public void selectConcernedAeRole() {

		System.out.println();
		System.out.println("========== SELECTING CONCERNED AE ROLE ==========");

		page.locator("a[title='SUB_AE_1013,1602']").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Concerned AE Role Selected Successfully.");
	}
	
	public void openActionOnComplintPage() {

		System.out.println();
		System.out.println("========== OPENING COMPLAINT REGISTRATION PAGE ==========");

		// Menu
		page.locator("#clpsBar").click();
		System.out.println("Menu Opened");
		page.waitForTimeout(1000);

		// Complaint Menu
		page.locator("#span980").click();
		page.waitForTimeout(1000);

		// Complaint Registration
		page.locator("#a10185").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Complaint Registration Page Opened");
	}
	
	public void openRegisteredCommercialComplaint() {

		System.out.println();
		System.out.println("========== OPENING REGISTERED COMMERCIAL COMPLAINT ==========");

		// Meter Complaints Tile
		page.locator("div[id='btn_129749_1_Meter Complaints']").click();
		page.waitForTimeout(3000);

		// Grid
		Locator complaintGrid = page.locator("div[id='gview_tbl104342']");
		complaintGrid.scrollIntoViewIfNeeded();
		page.waitForTimeout(1000);

		// Verify Complaint Present
		Locator complaintRow = page.locator("td[title='" + commercialComplaintNumber + "']");
		Assert.assertTrue(complaintRow.isVisible(),
				"Commercial Complaint not found : " + commercialComplaintNumber);

		System.out.println("Commercial Complaint Found : " + commercialComplaintNumber);

		// Click Hand Icon of Same Row
		Locator openIcon = page.locator(
				"//td[@title='" + commercialComplaintNumber
				+ "']/preceding-sibling::td//span[contains(@class,'fa-hand-o-up')]");

		// Scroll to Hand Icon
		openIcon.scrollIntoViewIfNeeded();
		page.waitForTimeout(1000);

		// Click Hand Icon
		openIcon.click();
		System.out.println("Hand Icon Clicked.");

		// Wait for Complaint Details to Load
		page.locator("#ctrl104312").waitFor();
		page.waitForTimeout(3000);

		System.out.println("Commercial Complaint Opened Successfully.");
	}
	
	public void verifyComplaintDetails(String expectedComplaintNo,
            String expectedConsumerName,
            String expectedMobile,
            String expectedAccountNumber,
            String expectedArea) {

System.out.println();
System.out.println("========== VERIFYING COMPLAINT DETAILS ==========");

//Scroll to Complaint Number
page.locator("#ctrl104312").scrollIntoViewIfNeeded();
page.waitForTimeout(1500);

Assert.assertEquals(page.locator("#ctrl104312").textContent().trim(),
expectedComplaintNo,
"Complaint Number mismatch.");

Assert.assertEquals(page.locator("#ctrl104319").textContent().trim(),
expectedConsumerName,
"Consumer Name mismatch.");

Assert.assertEquals(page.locator("#ctrl104307").textContent().trim(),
expectedMobile,
"Consumer Mobile mismatch.");

Assert.assertEquals(page.locator("#ctrl104310").textContent().trim(),
expectedAccountNumber,
"Account Number mismatch.");

Assert.assertEquals(page.locator("#ctrl109454").textContent().trim(),
expectedArea,
"Area mismatch.");

System.out.println("Complaint details verified successfully.");
}
	
	
}
