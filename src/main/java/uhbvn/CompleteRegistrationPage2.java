package uhbvn;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CompleteRegistrationPage2 extends BasePage {
	public static String complaintType = "";
	
	String complaintNumber = "";
	
	public void selectProjectAndRole() {

		page.waitForLoadState();
	

		page.locator("a[title='bsk_panchkula,1618']").click();

		page.waitForLoadState();
		page.waitForTimeout(2000);

		System.out.println("Role Selected");
		}
	
	 

public void openComplaintRegistrationPage() {

page.locator("#clpsBar").click();
System.out.println("Menu Opened");

page.waitForTimeout(1000);

page.locator("#span980").click();
System.out.println("Complaint Menu Opened");

page.waitForTimeout(1000);

page.locator("#a10178").click();
System.out.println("Complaint Registration Page Opened");

page.waitForLoadState();
page.waitForTimeout(1000);
}

public void registerComplaintAndStoreComplaintNumber(
        String complaintType,
        String complaintSubType,
        String mobileNumber,
        String complaintName) {

System.out.println();
System.out.println("========== REGISTERING " + complaintName.toUpperCase() + " COMPLAINT ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);



// Complaint Type
page.locator("#ctrl104329").selectOption(complaintType);
page.waitForTimeout(1000);

// Complaint Sub Type
page.locator("#ctrl104328").selectOption(complaintSubType);
page.waitForTimeout(1000);

// Search Consumer
page.locator("#ctrl109491").fill(mobileNumber);
page.waitForTimeout(200);

page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

// Select First Consumer Record
page.locator("#tbl109493 tr.jqgrow").first().click();
page.waitForTimeout(3000);

// Scroll To Remark
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Remark
page.locator("#ctrl104367").fill("Automation Testing");
page.waitForTimeout(500);

// Submit
page.locator("#ctrl104369").scrollIntoViewIfNeeded();
page.waitForTimeout(500);

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(4000);

// Extract Complaint Number
Matcher matcher = Pattern.compile("(UM\\d+|UB\\d+|US\\d+|UH\\d+|UO\\d+)").matcher(LoginPage.alertMessage);Assert.assertTrue(
        matcher.find(),
        complaintName + " Complaint Number not generated.");

complaintNumber = matcher.group();

System.out.println("Complaint Number : " + complaintNumber);
System.out.println(complaintName + " Complaint Registered Successfully");
}

public void switchToConcernOfficerProject() {

System.out.println();
System.out.println("========== SWITCHING TO CONCERN OFFICER PROJECT ==========");

page.locator("#usericon").click();
page.waitForTimeout(1000);

page.locator("#btnbak").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("a[title='SUB_AE_1013,1602']").click();
page.waitForLoadState();
page.waitForTimeout(3000);

System.out.println("Concern Officer Project Selected Successfully");

} 
public void verifyComplaintReceivedByConcernOfficer() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT RECEIVED BY CONCERN OFFICER ==========");

	page.locator("#clpsBar").click();
	page.waitForTimeout(1000);

	page.locator("#span980").click();
	page.waitForTimeout(1000);

	page.locator("#a10185").click();
	page.waitForLoadState();
	page.waitForTimeout(1000);

	// Open Correct Complaint Dashboard
	switch (complaintType) {

	case "Meter":
		page.locator("#btn_129749_1_Meter\\ Complaints").click();
		break;

	case "Bill":
		page.locator("#btn_129749_6_Bill\\ Related").click();
		break;

	case "Shifting":
		page.locator("#btn_129749_8_Shifting\\ Related").click();
		break;

	case "System Improvement":
		page.locator("#btn_129749_11_Others").click();
		break;

	default:
		Assert.fail("Unsupported Complaint Type : " + complaintType);
	}

	page.waitForTimeout(3000);

	// Verify Complaint Number In Grid
	Locator pendingComplaint = page.locator("td[title='" + complaintNumber + "']");

	pendingComplaint.waitFor();
	pendingComplaint.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	Assert.assertTrue(
			pendingComplaint.isVisible(),
			"Complaint not found in Pending Complaint Dashboard.");

	System.out.println("Complaint Found In Pending Complaint Dashboard : " + complaintNumber);
}
public void switchToanotherOfficerProject() {

System.out.println();
System.out.println("========== SWITCHING TO OTHER OFFICER PROJECT ==========");

page.locator("#usericon").click();
page.waitForTimeout(1000);

page.locator("#btnbak").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("a[title='SUB_AE_1011,1602']").click();
page.waitForLoadState();
page.waitForTimeout(3000);

System.out.println("OTHER Officer Project Selected Successfully");

} 
public void verifyComplaintNotVisibleForAnotherConcernOfficer() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT NOT VISIBLE FOR ANOTHER CONCERN OFFICER ==========");

	page.locator("#clpsBar").click();
	page.waitForTimeout(1000);

	page.locator("#span980").click();
	page.waitForTimeout(1000);

	page.locator("#a10185").click();
	page.waitForLoadState();
	page.waitForTimeout(1000);

	// Open Correct Complaint Dashboard
	switch (complaintType) {

	case "Meter":
		page.locator("#btn_129749_1_Meter\\ Complaints").click();
		break;

	case "Bill":
		page.locator("#btn_129749_6_Bill\\ Related").click();
		break;

	case "Shifting":
		page.locator("#btn_129749_8_Shifting\\ Related").click();
		break;

	case "System Improvement":
		page.locator("#btn_129749_11_Others").click();
		break;

	default:
		Assert.fail("Unsupported Complaint Type : " + complaintType);
	}

	page.waitForTimeout(3000);

	// Verify Complaint Is Not Present
	Locator complaint = page.locator("td[title='" + complaintNumber + "']");

	Assert.assertEquals(
			complaint.count(),
			0,
			"Complaint is visible to another Concern Officer.");

	System.out.println("Complaint Not Visible For Another Concern Officer : " + complaintNumber);
}

public void switchToSeRole() {
	System.out.println();
	System.out.println("========== SWITCHING TO SE ROLE ==========");

	page.locator("#usericon").click();
	page.waitForTimeout(1000);

	page.locator("#btnbak").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	page.locator("a[title='CIR_SE_1002,1600']").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println("SE Role Selected Successfully");
}

public void verifyComplaintAvailableInCommercialComplaintReport() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT AVAILABLE IN COMMERCIAL COMPLAINT REPORT ==========");

	page.locator("#clpsBar").click();
	page.waitForTimeout(1000);

	page.locator("#span981").click();
	page.waitForTimeout(1000);

	page.locator("#a11970").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Current Date
	String currentDate = LocalDate.now()
			.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH));

	System.out.println("Current Date : " + currentDate);

	// From Date
	Locator fromDate = page.locator("#ctrl125255");
	fromDate.click();
	fromDate.press("Control+A");
	fromDate.fill(currentDate);
	fromDate.press("Tab");
	page.waitForTimeout(500);

	// To Date
	Locator toDate = page.locator("#ctrl125253");
	toDate.click();
	toDate.press("Control+A");
	toDate.fill(currentDate);
	toDate.press("Tab");
	page.waitForTimeout(500);

	// Verify Dates
	Assert.assertEquals(
			fromDate.inputValue().trim(),
			currentDate,
			"From Date is not selected as Current Date.");

	Assert.assertEquals(
			toDate.inputValue().trim(),
			currentDate,
			"To Date is not selected as Current Date.");

	System.out.println("From Date Selected : " + fromDate.inputValue());
	System.out.println("To Date Selected   : " + toDate.inputValue());

	// Search
	page.getByRole(
			com.microsoft.playwright.options.AriaRole.BUTTON,
			new Page.GetByRoleOptions().setName("Search"))
			.click();

	page.waitForTimeout(3000);

	// Verify Complaint
	Locator complaint = page.locator("td[title='" + complaintNumber + "']");

	complaint.waitFor();
	complaint.scrollIntoViewIfNeeded();

	Assert.assertTrue(
			complaint.isVisible(),
			"Complaint not found in Commercial Complaint Detailed Report.");

	System.out.println("Complaint Found In Commercial Complaint Report : " + complaintNumber);

	// Complaint ko screen par dikhane ke liye
	page.waitForTimeout(3000);
}
public void verifyComplaintAvailableInRealTimeDashboard() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT AVAILABLE IN REAL TIME DASHBOARD ==========");

	// Dashboard
	page.locator("#span1140").click();
	page.waitForTimeout(1000);

	page.locator("#a12344").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Open Correct Dashboard
	switch (complaintType) {

	case "Meter":
		page.locator("#ctrl25726_1").click();
		break;

	case "Bill":
		page.locator("#ctrl25725_1").click();
		break;

	case "Shifting":
		page.locator("#ctrl25740_1").click();
		break;

	case "System Improvement":
		page.locator("#ctrl25727_1").click();
		break;

	default:
		Assert.fail("Unsupported Complaint Type : " + complaintType);
	}

	page.waitForTimeout(3000);

	// Wait For Popup
	page.locator("#modalIframe").waitFor();
	page.waitForTimeout(2000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	// Verify Complaint
	Locator complaint = popupFrame.locator("td[title='" + complaintNumber + "']");

	complaint.waitFor();
	complaint.scrollIntoViewIfNeeded();

	Assert.assertTrue(
			complaint.isVisible(),
			"Complaint not found in Real Time Dashboard.");

	System.out.println("Complaint Found In Real Time Dashboard : " + complaintNumber);

	// Keep popup visible for few seconds
	page.waitForTimeout(3000);

	// Close Popup
	page.locator("span.fa.fa-close").click();
	page.waitForTimeout(2000);
}   

public void navigateToComplaintRegistrationPage(String flowName) {

	System.out.println();
	System.out.println("========== OPENING " + flowName.toUpperCase() + " ==========");

	// User Icon
	page.locator("#usericon").click();
	page.waitForTimeout(1000);

	// Back To Project/Role Selection
	page.locator("#btnbak").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Select BSK Role
	page.locator("a[title='bsk_panchkula,1618']").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println("BSK Role Selected Successfully");

	// Complaint Menu
	page.locator("#clpsBar").click();
	page.waitForTimeout(1000);

	page.locator("#span980").click();
	page.waitForTimeout(1000);

	// Complaint Registration
	page.locator("#a10178").click();
	page.waitForLoadState();
	page.waitForTimeout(2000);

	System.out.println("Complaint Registration Page Opened Successfully");
}
public void verifyAccountNumberMandatoryForBillComplaint() {

System.out.println();
System.out.println("========== VERIFYING ACCOUNT NUMBER MANDATORY FOR BILL RELATED COMPLAINT ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);


page.locator("#ctrl104329").selectOption("Redressal of consumer’s complaint regarding billing");
page.waitForTimeout(1000);

page.locator("#ctrl104328").selectOption("Wrong Bill");
page.waitForTimeout(1000);


page.locator("#ctrl109491").fill("7777766666");
page.waitForTimeout(200);

page.locator("#ctrl109490").click();
page.waitForTimeout(1000);


page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);


page.locator("#ctrl104367").fill("Automation Testing");
page.waitForTimeout(500);


page.locator("#ctrl104369").scrollIntoViewIfNeeded();
page.waitForTimeout(500);

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(2000);

// Validation
String actualMessage = LoginPage.alertMessage.trim();

Assert.assertEquals(
        actualMessage,
        "Account number is mandatory for selected complaint type and subtype",
        "Mandatory Account Number validation message mismatch.");

System.out.println("Alert Message : " + actualMessage);

System.out.println("Mandatory Account Number Validation Verified Successfully");
}
}
