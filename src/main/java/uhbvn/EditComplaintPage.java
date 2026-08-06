package uhbvn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.options.SelectOption;

public class EditComplaintPage extends BasePage {
	
	
	String updatedAreaName = "";
	String registrationTimeBeforeEdit = "";
	public String noSupplyComplaintNumber = "";
	public String commercialComplaintNumber = "";
	
	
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

	public void registerComplaintAndStoreComplaintNumber() {

		System.out.println();
		System.out.println("========== REGISTERING COMPLAINT ==========");

		// Complaint Type
		page.locator("#ctrl104329").selectOption("No Supply");
		page.waitForTimeout(1000);

		// Complaint Sub Type
		page.locator("#ctrl104328").selectOption("No Supply");
		page.waitForTimeout(1000);

		// Area
		page.locator("#ctrl104332").selectOption("Individual");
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
		page.locator("#ctrl104367").fill("Automation Testing - Edit Complaint");

		LoginPage.alertMessage = "";

		// Submit
		page.locator("#ctrl104369").click();
		page.waitForTimeout(4000);

		Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
		Assert.assertTrue(matcher.find(), "Complaint Number not found in alert message.");

		noSupplyComplaintNumber = matcher.group();

		System.out.println("Complaint Number : " + noSupplyComplaintNumber);
		System.out.println("Complaint Registered Successfully.");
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

		Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
		Assert.assertTrue(matcher.find(), "Commercial Complaint Number not found in alert message.");

		commercialComplaintNumber = matcher.group();

		System.out.println("Commercial Complaint Number : " + commercialComplaintNumber);
		System.out.println("Commercial Complaint Registered Successfully.");
	}
	
	public void openEditComplaintPage() {

		System.out.println();
		System.out.println("========== OPENING EDIT COMPLAINT PAGE ==========");

		
		
	//	page.reload();
		// Menu
	//	page.locator("#clpsBar").click();

		// Complaint Menu
	//	page.locator("#span980").click();
	//	page.waitForTimeout(1000);

		// Edit Complaint
		page.locator("#a10197").click();

		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Edit Complaint Page Opened Successfully.");
	}
	
	public void searchComplaintByComplaintNumber(String complaintNumber) {

		System.out.println();
		System.out.println("========== SEARCHING COMPLAINT ==========");

		page.locator("#ctrl104469").fill(complaintNumber);
		page.waitForTimeout(500);

		page.locator("#ctrl104471").click();

		page.waitForLoadState();
		page.waitForTimeout(5000);

		String actualComplaintNumber = page.locator("#ctrl104485").textContent().trim();

		Assert.assertEquals(
				actualComplaintNumber,
				complaintNumber,
				"Complaint not found after search.");

		System.out.println("Complaint Found Successfully : " + actualComplaintNumber);
	}
	
	public void storeRegistrationTimeBeforeEdit() {

		System.out.println();
		System.out.println("========== STORING REGISTRATION TIME ==========");

		registrationTimeBeforeEdit = page.locator("#ctrl104502")
				.textContent()
				.trim();

		System.out.println("Registration Time Before Edit : " + registrationTimeBeforeEdit);
	}
	public void verifyRegistrationTimeAfterEdit() {

		System.out.println();
		System.out.println("========== VERIFYING REGISTRATION TIME AFTER EDIT ==========");

		String registrationTimeAfterEdit = page.locator("#ctrl104502")
				.textContent()
				.trim();

		System.out.println("Registration Time Before Edit : " + registrationTimeBeforeEdit);
		System.out.println("Registration Time After Edit  : " + registrationTimeAfterEdit);

		Assert.assertEquals(
				registrationTimeAfterEdit,
				registrationTimeBeforeEdit,
				"Registration Time changed after editing complaint.");

		System.out.println("Registration Time Verified Successfully.");
		System.out.println("TC_92 PASSED");
	}
	public void verifyHierarchyEditingForSupplyComplaint() {

		System.out.println();
		System.out.println("========== TC_85 - VERIFY HIERARCHY EDITING FOR SUPPLY COMPLAINT ==========");

		Locator area = page.locator("#ctrl104556");

		// Old Area
		String oldArea = area.inputValue();
		System.out.println("Old Area Value : " + oldArea);

		if (oldArea.equals("20116")) {

		    // AWHO -> House No 200
		    area.selectOption(new SelectOption().setValue("20117"));

		} else if (oldArea.equals("20117")) {

		    // House No 200 -> AWHO
		    area.selectOption(new SelectOption().setValue("20116"));

		} else {

		    Assert.fail("Unexpected Area Value : " + oldArea);
		}
		

		page.waitForTimeout(1000);

		String newArea = area.inputValue();
		updatedAreaName = area.locator("option:checked").textContent().trim();
		
		

		System.out.println("New Area Value : " + newArea);
		System.out.println("New Area Text : " + updatedAreaName);
		
		area.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);

		// Save
		page.locator("#ctrl108640").scrollIntoViewIfNeeded();
		page.locator("#ctrl108640").click();

		page.waitForLoadState();
		page.waitForTimeout(3000);

		Assert.assertNotEquals(
				oldArea,
				newArea,
				"Area hierarchy was not updated.");

		System.out.println("Hierarchy (Area) Updated Successfully.");
		System.out.println("TC_85 PASSED");
	}
	public void verifyUpdatedAreaInFaultDashboard() {

		System.out.println();
		System.out.println("========== VERIFYING UPDATED AREA IN FAULT DASHBOARD ==========");

		// Dashboard
		page.locator("#span1140").click();
		page.waitForTimeout(1000);

		// Fault Dashboard
		page.locator("#a10195").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		// Pending Complaints
		page.locator("div[id='btn_104476_1_Pending Complaints']").click();
		page.waitForTimeout(3000);
		
		Locator complaintRow = page.locator(
				"//td[@title='" + noSupplyComplaintNumber + "']");

		complaintRow.waitFor(new Locator.WaitForOptions().setTimeout(30000));
		complaintRow.scrollIntoViewIfNeeded();
		page.waitForTimeout(2000);

		System.out.println("Scrolled to Complaint Row : " + noSupplyComplaintNumber);

		String actualArea = page.locator(
				"//td[@title='" + noSupplyComplaintNumber + "']/following-sibling::td[3]/label")
				.textContent().trim();

		Assert.assertEquals(
				actualArea,
				updatedAreaName,
				"Updated Area is not reflected in Fault Dashboard.");

		System.out.println("Updated Area Verified Successfully : " + actualArea);
	}
	
	public void openEditComplaintFromComplaintMenu() {

		System.out.println();
		System.out.println("========== OPENING EDIT COMPLAINT PAGE ==========");

		// Complaint Menu
		page.locator("#span980").click();
		page.waitForTimeout(1000);

		// Edit Complaint
		page.locator("#a10197").click();

		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Edit Complaint Page Opened Successfully.");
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
	
	public void selectOutboundAgentRole() {

		System.out.println();
		System.out.println("========== SELECTING OUTBOUND AGENT ROLE ==========");

		page.locator("a[title='outbound_agent_1,1605']").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Outbound Agent Role Selected Successfully.");
	}
	
	public void openEditComplaintPageAfterRoleSelection() {

		System.out.println();
		System.out.println("========== OPENING EDIT COMPLAINT PAGE ==========");

		// Menu
		page.locator("#clpsBar").click();
		page.waitForTimeout(1000);

		// Complaint Menu
		page.locator("#span980").click();
		page.waitForTimeout(1000);

		// Edit Complaint
		page.locator("#a10197").click();

		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Edit Complaint Page Opened Successfully.");
	}
	
	public void verifyEditComplaintAccessibleForAE() {

		System.out.println();
		System.out.println("========== VERIFYING EDIT COMPLAINT ACCESS FOR AE ==========");

		// Complaint Number
		String actualComplaintNumber = page.locator("#ctrl104485").textContent().trim();

		Assert.assertEquals(
				actualComplaintNumber,
				noSupplyComplaintNumber,
				"Complaint is not accessible for AE.");

		System.out.println("AE can access Edit Complaint successfully.");
		System.out.println("Complaint Number : " + actualComplaintNumber);
	}
	
	public void verifyEditComplaintAccessibleForOutboundAgent() {

		System.out.println();
		System.out.println("========== VERIFYING EDIT COMPLAINT ACCESS FOR OUTBOUND AGENT ==========");

		String actualComplaintNumber = page.locator("#ctrl104485").textContent().trim();

		Assert.assertEquals(
				actualComplaintNumber,
				noSupplyComplaintNumber,
				"Complaint is not accessible for Outbound Agent.");

		System.out.println("Outbound Agent can access Edit Complaint successfully.");
		System.out.println("Complaint Number : " + actualComplaintNumber);
	}
	
	public void verifySaveButtonNotVisibleForCommercialComplaint() {

		System.out.println();
		System.out.println("========== TC_86 - VERIFY COMMERCIAL COMPLAINT IS NOT EDITABLE ==========");

		Locator saveButton = page.locator("#ctrl108640");
		
		page.mouse().wheel(0, 3000);
		page.waitForTimeout(2000);

		System.out.println("Scrolled to bottom of Edit Complaint page.");

		Assert.assertFalse(
				saveButton.isVisible(),
				"Save button is visible for Commercial Complaint.");

		System.out.println("Save button is not visible.");
		System.out.println("Commercial Complaint cannot be edited.");
		System.out.println("TC_86 PASSED");
	}
}
