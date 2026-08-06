package uhbvn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class FaultManagementPage extends BasePage {
	
	
	String complaintNumber = "";
	String firstComplaintNumber = "";
	String secondComplaintNumber = "";
	int pendingComplaintCountBefore;
	
	public void selectProjectAndRole() {

		page.waitForLoadState();
	

		// Select Project
	//	page.locator("#divcard304").click();
//		System.out.println("Project Selected");
//
//		page.waitForLoadState();
	

		// Select Role
		page.locator("a[title='bsk_panchkula,1618']").click();

		page.waitForLoadState();
		page.waitForTimeout(2000);

		System.out.println("Role Selected");
		}
	
	public void storePendingComplaintCountBeforeComplaintRegistration() {

		System.out.println();
		System.out.println("========== STORING PENDING COMPLAINT COUNT ==========");
		
		page.locator("#clpsBar").click();
		System.out.println("Menu Opened");

		page.waitForTimeout(1000);

		page.locator("#span1140").click();
		page.waitForTimeout(1000);

		page.locator("#a10195").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		Locator pendingComplaint =
			    page.locator("div[id='btn_104476_1_Pending Complaints']");

		pendingComplaint.scrollIntoViewIfNeeded();
		page.waitForTimeout(1000);

		String text = pendingComplaint.innerText().trim();

		// Example : 10/10 , 11/10
		pendingComplaintCountBefore =
				Integer.parseInt(text.split("/")[0]); 

		System.out.println("Pending Complaint Count Before : "
				+ pendingComplaintCountBefore);
	}
	

public void openComplaintRegistrationPage() {



page.locator("#span980").click();
System.out.println("Complaint Menu Opened");

page.waitForTimeout(1000);

page.locator("#a10178").click();
System.out.println("Complaint Registration Page Opened");

page.waitForLoadState();
page.waitForTimeout(1000);
}

public void registerComplaintAndStoreComplaintNumber() {
System.out.println();
System.out.println("========== REGISTERING COMPLAINT ==========");

page.waitForLoadState();
page.waitForTimeout(3000);
page.locator("#ctrl104329").selectOption("No Supply");
page.waitForTimeout(1000);
page.locator("#ctrl104328").selectOption("No Supply");
page.waitForTimeout(1000);
page.locator("#ctrl104332").selectOption("Individual");
page.waitForTimeout(1000);
page.locator("#ctrl109491").fill("9992233321");
page.locator("#ctrl109490").click();
page.waitForTimeout(3000);
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.locator("#ctrl104367").fill("Automation Testing");
LoginPage.alertMessage="";
page.locator("#ctrl104369").click();
page.waitForTimeout(4000);
Matcher matcher=Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
matcher.find();
complaintNumber=matcher.group();
System.out.println("Complaint Number : "+complaintNumber);
System.out.println("Complaint Registered Successfully");
}

public void verifyPendingComplaintCountAfterComplaintRegistration() {

	System.out.println();
	System.out.println("========== VERIFYING PENDING COMPLAINT COUNT ==========");

	page.locator("#span1140").click();
	page.waitForTimeout(1000);

	page.locator("#a10195").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	Locator pendingComplaint =
		    page.locator("div[id='btn_104476_1_Pending Complaints']");

	pendingComplaint.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	String text = pendingComplaint.innerText().trim();

	int pendingComplaintCountAfter =
			Integer.parseInt(text.split("/")[0]);

	System.out.println("Pending Complaint Count Before : "
			+ pendingComplaintCountBefore);

	System.out.println("Pending Complaint Count After  : "
			+ pendingComplaintCountAfter);

	Assert.assertEquals(
			pendingComplaintCountAfter,
			pendingComplaintCountBefore + 1,
			"Pending Complaint Count is not incremented by 1.");

	System.out.println("TC_74 Verified Successfully.");
}

public void verifyPendingComplaintGridDetails() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT IS AVAILABLE IN FAULT DASHBOARD ==========");
	
	page.reload();
	page.locator("#clpsBar").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	page.locator("div[id='btn_104476_1_Pending Complaints']").click();
	page.waitForTimeout(3000);

	

	// Complaint Number
	Locator complaint = page.locator(
			"td[aria-describedby='tbl104503_COMPLAINT_NO'] label")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber));

	complaint.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	Assert.assertTrue(
			complaint.isVisible(),
			"Complaint not found in Pending Complaint Grid.");

	// Parent Row
	Locator row = complaint.locator("xpath=ancestor::tr");

	// FRT
	String actualFrt = row
			.locator("td[aria-describedby='tbl104503_LINEMAN_NAME']")
			.innerText()
			.trim();

	// Scroll Right
	row.locator("td[aria-describedby='tbl104503_SLA1']")
			.scrollIntoViewIfNeeded();

	page.waitForTimeout(1000);

	// RTS(HH:MM)
	String actualRTS = row
			.locator("td[aria-describedby='tbl104503_SLA1']")
			.innerText()
			.trim();

	Assert.assertFalse(
			actualFrt.isEmpty(),
			"FRT is not auto allocated.");

	Assert.assertTrue(
			actualRTS.contains("/04:00"),
			"RTS Timeline should be 04:00 for No Supply Complaint.");

	System.out.println("Complaint Number : " + complaintNumber);
	System.out.println("FRT Auto Allocated : " + actualFrt);
	System.out.println("RTS(HH:MM) : " + actualRTS);

	System.out.println("TC_34 Verified Successfully.");
	System.out.println("TC_61 Verified Successfully.");
	System.out.println("TC_65 RTS Timeline Verified Successfully.");
}



public void verifyGridColorCoding() {

	System.out.println();
	System.out.println("========== VERIFYING GRID COLOR CODING ==========");

	// Latest Registered Complaint Row
	Locator complaintRow = page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber));

	complaintRow.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	String complaintRowColor = complaintRow.evaluate(
			"row => getComputedStyle(row).backgroundColor")
			.toString();

	System.out.println("Complaint Number : " + complaintNumber);
	System.out.println("Complaint Row Color : " + complaintRowColor);

	Assert.assertEquals(complaintRowColor, "rgb(255, 255, 255)");
	System.out.println("Latest Complaint Row Color Verified Successfully (White)");

	// Last Row (Old Complaint - Red)
	Locator lastRow = page.locator("tr.jqgrow").last();

	String lastRowColor = lastRow.evaluate(
			"row => getComputedStyle(row).backgroundColor")
			.toString();

	System.out.println("Last Row Color : " + lastRowColor);

	Assert.assertEquals(lastRowColor, "rgb(255, 112, 112)");
	System.out.println("Old Complaint Row Color Verified Successfully (Red)");

	System.out.println("TC_72 Grid Color Coding Verified Successfully.");
}
public void verifySlaTimeForComplaint() {

	System.out.println();
	System.out.println("========== VERIFYING REGISTRATION TIME & SLA TIME ==========");

	// Complaint Menu
	page.locator("#span980").click();
	page.waitForTimeout(1000);

	// Search Complaint
	page.locator("#a10203").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Search By Complaint Number
	page.locator("#ctrl104589").fill(complaintNumber);
	page.waitForTimeout(500);

	page.locator("#ctrl104590").click();
	page.waitForTimeout(3000);

	// Open Complaint Details
	page.locator("span.fa.fa-hand-o-up").first().click();
	page.waitForTimeout(3000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");
	
	// Scroll to Registration Time
	popupFrame.locator("#ctrl109527").scrollIntoViewIfNeeded();
	page.waitForTimeout(3000);

	// Registration Time
	String registrationTime = popupFrame.locator("#ctrl109527")
			.innerText().trim();
	
	popupFrame.locator("#ctrl131398").scrollIntoViewIfNeeded();
	page.waitForTimeout(3000);

	// SLA Time
	String slaTime = popupFrame.locator("#ctrl131398")
			.innerText().trim();

	System.out.println("Registration Time : " + registrationTime);
	System.out.println("SLA Time          : " + slaTime);

	Assert.assertFalse(registrationTime.isEmpty(),
			"Registration Time is not displayed.");

	Assert.assertFalse(slaTime.isEmpty(),
			"SLA Time is not displayed.");

	DateTimeFormatter formatter =
			DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

	LocalDateTime registration =
			LocalDateTime.parse(registrationTime, formatter);

	LocalDateTime sla =
			LocalDateTime.parse(slaTime, formatter);

	long differenceInHours =
			Duration.between(registration, sla).toHours();

	System.out.println("Difference Between Registration & SLA : "
			+ differenceInHours + " Hours");

	Assert.assertEquals(
			differenceInHours,
			4,
			"SLA Time should be exactly 4 hours after Registration Time.");

	System.out.println("Registration Time Verified Successfully.");
	System.out.println("SLA Time Verified Successfully.");
	System.out.println("TC_65 Verified Successfully.");

	// Close Complaint Details Popup
	Locator closeButton = page.locator("span.fa.fa-close").last();   //ctrl130267

	closeButton.waitFor();
	closeButton.click();

	page.waitForTimeout(1000);
}

public void create11kvFaultAndVerifyMandatoryValidations() {

System.out.println();
System.out.println("========== CREATING LT FAULT AND VERIFYING MANDATORY VALIDATIONS ==========");

page.locator("#span1140").click();
page.waitForTimeout(1000);

page.locator("#a10195").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("div[id='btn_104476_1_Pending Complaints']").click();
page.waitForTimeout(3000);

page.locator("label.clickableLabel")
.filter(new Locator.FilterOptions().setHasText(complaintNumber))
.click();
page.waitForTimeout(3000);

FrameLocator popupFrame = page.frameLocator("#modalIframe");

System.out.println("Complaint Popup Opened");

popupFrame.locator("#ctrl105572").selectOption("Create New Fault");
page.waitForTimeout(3000);

System.out.println("Fault Management Screen Opened");

Locator faultType = popupFrame.locator("#ctrl104671");
Locator faultSubType = popupFrame.locator("#ctrl104672");

// Estimated Time
popupFrame.locator("#ctrl129520").selectOption("0");
page.waitForTimeout(1000);

popupFrame.locator("#ctrl129519").selectOption("10");
page.waitForTimeout(1000);

// FRT From Other Area
popupFrame.locator("#ctrl109404").check();
page.waitForTimeout(1000);

// Select FRT
popupFrame.locator("input[value='Select']").first().click();
page.waitForTimeout(4000);

System.out.println("FRT Assigned Successfully");

// Scroll Down
popupFrame.locator("#ctrl105573").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Action
popupFrame.locator("#ctrl105573").selectOption("Work in Progress");
page.waitForTimeout(1000);

// Remarks
popupFrame.locator("#ctrl104683")
.selectOption("Issue will be resolved in estimated time");
page.waitForTimeout(1000);

System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 1 : VERIFY FAULT TYPE MANDATORY VALIDATION");

LoginPage.alertMessage = "";

popupFrame.locator("#ctrl105342").click();
page.waitForTimeout(2000);

System.out.println("Expected Alert : Please Select Fault Type");
System.out.println("Actual Alert   : " + LoginPage.alertMessage);

Assert.assertEquals(
LoginPage.alertMessage.trim(),
"Please Select Fault Type",
"Fault Type mandatory validation message mismatch.");

System.out.println("Fault Type Mandatory Validation Verified Successfully");

System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 2 : SELECT FAULT TYPE");

faultType.selectOption("11 kv");
page.waitForTimeout(1000);

System.out.println("Fault Type Selected : 11 kv");

System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 3 : VERIFY FAULT SUB TYPE MANDATORY VALIDATION");

LoginPage.alertMessage = "";

popupFrame.locator("#ctrl105342").scrollIntoViewIfNeeded();
popupFrame.locator("#ctrl105342").click();
page.waitForTimeout(2000);

System.out.println("Expected Alert : Please Select Fault Sub Type");
System.out.println("Actual Alert   : " + LoginPage.alertMessage);

Assert.assertEquals(
LoginPage.alertMessage.trim(),
"Please Select Fault Sub Type",
"Fault Sub Type mandatory validation message mismatch.");

System.out.println("Fault Sub Type Mandatory Validation Verified Successfully");

System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 4 : SELECT FAULT SUB TYPE");

faultSubType.selectOption("Overhead line breakdown due to Breakage of Poles");
page.waitForTimeout(1000);

System.out.println("Fault Sub Type Selected : Overhead line breakdown due to Breakage of Poles");

// Final Submit
popupFrame.locator("#ctrl105342").click();
page.waitForTimeout(4000);

System.out.println("LT Fault Created Successfully");
System.out.println("TC_64 Mandatory Validations Verified Successfully");
}
public void verifyFaultDetailsAfterCreation() {

	System.out.println();
	System.out.println("========== VERIFYING FAULT CREATED SUCCESSFULLY ==========");

	page.reload();
	page.locator("#clpsBar").click();
	page.waitForLoadState();
	page.locator("div[id='btn_104476_1_Pending Complaints']").click();
	page.waitForTimeout(3000);

	Locator row = page.locator("label.clickableLabel")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber))
			.locator("xpath=ancestor::tr");

	row.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	String actualComplaintNumber = row
			.locator("td[aria-describedby='tbl104503_COMPLAINT_NO']")
			.innerText().trim();

	String actualFrt = row
			.locator("td[aria-describedby='tbl104503_LINEMAN_NAME']")
			.innerText().trim();

	String actualStatus = row
			.locator("td[aria-describedby='tbl104503_STATUS']")
			.innerText().trim();

	String actualFaultType = row
			.locator("td[aria-describedby='tbl104503_FAULT_TYPE']")
			.innerText().trim();

	String actualFaultSubType = row
			.locator("td[aria-describedby='tbl104503_FAULT_SUBTYPE']")
			.innerText().trim();

	// Horizontal Scroll to RTS Column
	Locator rtsCell = row.locator("td[aria-describedby='tbl104503_SLA1']");
	rtsCell.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	String actualRTS = rtsCell.innerText().trim();

	System.out.println("Complaint Number : " + actualComplaintNumber);
	System.out.println("FRT             : " + actualFrt);
	System.out.println("Status          : " + actualStatus);
	System.out.println("Fault Type      : " + actualFaultType);
	System.out.println("Fault Sub Type  : " + actualFaultSubType);
	System.out.println("RTS(HH:MM)      : " + actualRTS);

	Assert.assertEquals(actualComplaintNumber, complaintNumber,
			"Complaint Number Mismatch.");

	Assert.assertFalse(actualFrt.isEmpty(),
			"FRT should not be blank.");

	Assert.assertEquals(actualStatus, "Fault Created",
			"Status Mismatch.");

	Assert.assertEquals(actualFaultType, "11 kv",
			"Fault Type Mismatch.");

	Assert.assertEquals(actualFaultSubType,
			"Overhead line breakdown due to Breakage of Poles",
			"Fault Sub Type Mismatch.");

	// Verify RTS changed to 12 Hours after Fault Creation
	Assert.assertTrue(
			actualRTS.contains("/12:00"),
			"RTS Timeline should be 12:00 after Fault Creation.");

	System.out.println("RTS Timeline Updated Successfully : " + actualRTS);
	System.out.println("Fault Created Successfully Verified.");
}


public void updateEstimatedTimeForFault() {

	System.out.println();
	System.out.println("========== TC_77 - UPDATING ESTIMATED TIME ==========");

	// Find Complaint Row
	Locator row = page.locator("label.clickableLabel")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber))
			.locator("xpath=ancestor::tr");

	row.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	// Click Fault Type (11 KV / LT)
	row.locator("td[aria-describedby='tbl104503_FAULT_TYPE'] label").click();
	page.waitForTimeout(2000);

	// Popup Frame
	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	// Wait for Popup
	popupFrame.locator("#ctrl129520").waitFor();

	// Estimated Time
	popupFrame.locator("#ctrl129520").selectOption("0");
	page.waitForTimeout(500);

	popupFrame.locator("#ctrl129519").selectOption("20");
	page.waitForTimeout(1000);

	// Action
	// Action
	popupFrame.locator("#ctrl105573").selectOption("8");
	page.waitForTimeout(1000);
	page.waitForTimeout(1000);

	// Remarks
	popupFrame.locator("#ctrl104683")
			.selectOption("Contractor need to be involved");
	page.waitForTimeout(1000);

	// Update
	popupFrame.locator("#ctrl105336").click();
	page.waitForTimeout(4000);

	System.out.println("Estimated Time Updated Successfully.");
	System.out.println("Updated Time : 20 Minutes");
}


public void verifyUpdatedEstimatedTimeInLtFaultGrid() {

	System.out.println();
	System.out.println("========== VERIFYING UPDATED ESTIMATED TIME IN LT FAULT GRID ==========");

	// Open LT Fault Grid
	page.locator("div[id='btn_104475_2_11 KV Faults']").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Find Sector 19 Row
	Locator row = page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHas(
					page.locator("td[aria-describedby='tbl104582_FEEDER']:has-text('Sector 19')")))
			.last();

	row.waitFor();
	row.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	// Estimated Time Left
	String actualEstimatedTime = row
			.locator("td[aria-describedby='tbl104582_ESTIMATED_TIME']")
			.innerText()
			.trim();

	System.out.println("Estimated Time Left : " + actualEstimatedTime);

	Assert.assertEquals(
			actualEstimatedTime,
			"20 Min",
			"Estimated Time is not updated successfully.");

	System.out.println("Estimated Time Updated Successfully.");
	System.out.println("TC_77 Verified Successfully.");
}

public void verifySlaTimeForFault() {

	System.out.println();
	System.out.println("========== VERIFYING SLA TIME AFTER FAULT CREATION ==========");

	// Complaint Menu
	page.locator("#span980").click();
	page.waitForTimeout(1000);

	// Search Complaint
	page.locator("#a10203").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Search By Complaint Number
	page.locator("#ctrl104589").fill(complaintNumber);
	page.waitForTimeout(500);

	page.locator("#ctrl104590").click();
	page.waitForTimeout(3000);

	// Open Complaint Details
	page.locator("span.fa.fa-hand-o-up").first().click();
	page.waitForTimeout(3000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	// Registration Time
	String registrationTime = popupFrame.locator("#ctrl109527")
			.innerText().trim();

	// SLA Time
	String slaTime = popupFrame.locator("#ctrl131398")
			.innerText().trim();

	System.out.println("Registration Time : " + registrationTime);
	System.out.println("SLA Time          : " + slaTime);

	Assert.assertFalse(
			registrationTime.isEmpty(),
			"Registration Time is not displayed.");

	Assert.assertFalse(
			slaTime.isEmpty(),
			"SLA Time is not displayed.");

	DateTimeFormatter formatter =
			DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

	LocalDateTime registration =
			LocalDateTime.parse(registrationTime, formatter);

	LocalDateTime sla =
			LocalDateTime.parse(slaTime, formatter);

	long differenceInHours =
			Duration.between(registration, sla).toHours();

	System.out.println("Difference Between Registration & SLA : "
			+ differenceInHours + " Hours");

	Assert.assertEquals(
			differenceInHours,
			12,
			"SLA Time should be exactly 12 hours after Registration Time.");

	System.out.println("Registration Time Verified Successfully.");
	System.out.println("SLA Time Verified Successfully.");
	System.out.println("12 Hours SLA Verified Successfully.");
}





public void resolveComplaint() {

System.out.println();
System.out.println("========== RESOLVING COMPLAINT ==========");



FrameLocator popupFrame = page.frameLocator("#modalIframe");
// Open FMS
popupFrame.locator("#btncap130266").click();
page.waitForTimeout(3000);



// Scroll to Action
popupFrame.locator("#ctrl105573").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Action
popupFrame.locator("#ctrl105573").selectOption("Resolved");
page.waitForTimeout(1000);

// Remarks
popupFrame.locator("#ctrl104683")
.selectOption("Issue fault has been resolved confirm by FRT");
page.waitForTimeout(1000);

// Update
popupFrame.locator("#ctrl105336").click();
page.waitForTimeout(4000);

System.out.println("Complaint Resolved Successfully.");

}

public void verifyComplaintRemovedFromPendingComplaintGrid() {

System.out.println();
System.out.println("========== VERIFYING COMPLAINT IS NO LONGER AVAILABLE IN FAULT DASHBOARD ==========");

//page.locator("#clpsBar").click();
page.waitForTimeout(1000);

page.locator("#span1140").click();
page.waitForTimeout(1000);

page.locator("#a10195").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("div[id='btn_104476_1_Pending Complaints']").click();
page.waitForTimeout(3000);

Locator complaint = page.locator("td[title='" + complaintNumber + "']");

Assert.assertEquals(
        complaint.count(),
        0,
        "Complaint is still present in Pending Complaint Grid.");

System.out.println("Complaint Number " + complaintNumber + " is no longer available in the Fault Dashboard.");
System.out.println("Complaint has been resolved successfully.");
}























public void registerTwoComplaintsAndStoreComplaintNumbers() {

System.out.println();
System.out.println("========== REGISTERING FIRST COMPLAINT ==========");

page.locator("#span980").click();
System.out.println("Complaint Menu Opened");

page.waitForTimeout(1000);

page.locator("#a10178").click();
System.out.println("Complaint Registration Page Opened");

page.waitForLoadState();
page.waitForTimeout(1000); 


page.locator("#ctrl104329").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104328").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104332").selectOption("Individual");
page.waitForTimeout(1000);

// First Mobile
page.locator("#ctrl109491").fill("7014103835");
page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

page.locator("td[title='Sector 19'] label.clickableLabel").click();
page.waitForTimeout(2000);

page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.locator("#ctrl104367").fill("Automation Testing - Complaint 1");

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(4000);

Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
matcher.find();

firstComplaintNumber = matcher.group();

System.out.println("First Complaint Number : " + firstComplaintNumber);



System.out.println();
System.out.println("========== REGISTERING SECOND COMPLAINT ==========");


page.locator("#ctrl104329").scrollIntoViewIfNeeded();
page.locator("#ctrl104329").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104328").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104332").selectOption("Individual");
page.waitForTimeout(1000);

// Second Mobile
page.locator("#ctrl109491").fill("9992233321");
page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

page.locator("td[title='Sector 19'] label.clickableLabel").click();
page.waitForTimeout(2000);

page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.locator("#ctrl104367").fill("Automation Testing - Complaint 2");

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(4000);

matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
matcher.find();

secondComplaintNumber = matcher.group();

System.out.println("Second Complaint Number : " + secondComplaintNumber);

System.out.println();
System.out.println("Both Complaints Registered Successfully.");
}

public void verifyBothComplaintsPresentInFaultDashboard() {

System.out.println();
System.out.println("========== VERIFYING BOTH COMPLAINTS IN FAULT DASHBOARD ==========");



page.locator("#span1140").click();
page.waitForTimeout(1000);

page.locator("#a10195").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("div[id='btn_104476_1_Pending Complaints']").click();
page.waitForTimeout(3000);

// Verify First Complaint
Locator firstComplaint = page.locator("td[title='" + firstComplaintNumber + "']");

firstComplaint.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

Assert.assertTrue(
        firstComplaint.isVisible(),
        "First Complaint is not available in the Fault Dashboard.");

System.out.println("First Complaint Verified : " + firstComplaintNumber);

// Verify Second Complaint
Locator secondComplaint = page.locator("td[title='" + secondComplaintNumber + "']");

secondComplaint.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

Assert.assertTrue(
        secondComplaint.isVisible(),
        "Second Complaint is not available in the Fault Dashboard.");

System.out.println("Second Complaint Verified : " + secondComplaintNumber);

System.out.println("Both Complaints are available in the Fault Dashboard.");
}

public void createFaultForFirstComplaint() {

System.out.println();
System.out.println("========== CREATING FAULT FOR FIRST COMPLAINT ==========");

page.locator("label.clickableLabel")
.filter(new Locator.FilterOptions().setHasText(firstComplaintNumber))
.click();
page.waitForTimeout(3000);

FrameLocator popupFrame = page.frameLocator("#modalIframe");

System.out.println("First Complaint Popup Opened");

popupFrame.locator("#ctrl105572").selectOption("Create New Fault");
page.waitForTimeout(3000);

System.out.println("Fault Management Screen Opened");

// Fault Type
popupFrame.locator("#ctrl104671").selectOption("LT");
page.waitForTimeout(1000);

// Fault Sub Type
popupFrame.locator("#ctrl104672").selectOption("Fuse Off");
page.waitForTimeout(1000);

// Estimated Time
popupFrame.locator("#ctrl129520").selectOption("0");
page.waitForTimeout(1000);

// Estimated Minute
popupFrame.locator("#ctrl129519").selectOption("10");
page.waitForTimeout(1000);

// FRT From Other Area
popupFrame.locator("#ctrl109404").check();
page.waitForTimeout(1000);

// Assign FRT
popupFrame.locator("input[value='Select']").first().click();
page.waitForTimeout(3000);

System.out.println("FRT Assigned Successfully");

// Action
popupFrame.locator("#ctrl105573").scrollIntoViewIfNeeded();
popupFrame.locator("#ctrl105573").selectOption("Work in Progress");
page.waitForTimeout(1000);

// Remarks
popupFrame.locator("#ctrl104683")
.selectOption("Issue will be resolved in estimated time");
page.waitForTimeout(1000);

// Save
popupFrame.locator("#ctrl105342").click();
page.waitForTimeout(4000);

System.out.println("Fault Created Successfully For First Complaint.");
}

public void mapExistingFaultForSecondComplaint() {

System.out.println();
System.out.println("========== MAPPING SECOND COMPLAINT WITH EXISTING FAULT ==========");

// Open Second Complaint
page.locator("label.clickableLabel")
.filter(new Locator.FilterOptions().setHasText(secondComplaintNumber))
.click();
page.waitForTimeout(3000);

FrameLocator popupFrame=page.frameLocator("#modalIframe");

System.out.println("Second Complaint Popup Opened");

// Action = Map Existing Fault
popupFrame.locator("#ctrl105572").selectOption("Map Existing Fault");
page.waitForTimeout(3000);

System.out.println("Map Existing Fault Screen Opened");

// Select Existing Fault
Locator selectExistingFault=popupFrame.locator("input[value='Select']").first();
selectExistingFault.scrollIntoViewIfNeeded();
selectExistingFault.click();
page.waitForTimeout(3000);

System.out.println("Existing Fault Selected");


// Remarks
popupFrame.locator("#ctrl104747").scrollIntoViewIfNeeded();
popupFrame.locator("#ctrl104747").selectOption("Informed by BSK");
page.waitForTimeout(1000);


popupFrame.locator("#ctrl104754").scrollIntoViewIfNeeded();

LoginPage.alertMessage="";

popupFrame.locator("#ctrl104754").click();
page.waitForTimeout(4000);

System.out.println("Second Complaint Mapped With Existing Fault Successfully");
}

public void verifyBothComplaintsMappedWithExistingFault() {

    System.out.println();
    System.out.println("========== VERIFYING BOTH COMPLAINTS ARE MAPPED WITH EXISTING FAULT ==========");

    page.reload();
    page.waitForLoadState();
    page.waitForTimeout(3000);

    page.locator("div[id='btn_104476_1_Pending Complaints']").click();
    page.waitForTimeout(3000);

    // Find First Complaint Row
    Locator row = page.locator("tr.jqgrow")
            .filter(new Locator.FilterOptions().setHasText(firstComplaintNumber));

    row.scrollIntoViewIfNeeded();
    page.waitForTimeout(1000);

    // Click LT of the same row
    row.locator("td[aria-describedby='tbl104503_FAULT_TYPE']")
            .locator("label")
            .click();

    page.waitForTimeout(3000);

    FrameLocator popupFrame = page.frameLocator("#modalIframe");

    System.out.println("Fault Management Popup Opened");

    popupFrame.locator("text=" + firstComplaintNumber).scrollIntoViewIfNeeded();

    Assert.assertTrue(
            popupFrame.locator("text=" + firstComplaintNumber).isVisible(),
            "First Complaint Not Found : " + firstComplaintNumber);

    Assert.assertTrue(
            popupFrame.locator("text=" + secondComplaintNumber).isVisible(),
            "Second Complaint Not Found : " + secondComplaintNumber);

    System.out.println("First Complaint Verified : " + firstComplaintNumber);
    System.out.println("Second Complaint Verified : " + secondComplaintNumber);
    System.out.println("Both Complaints Successfully Mapped With Existing Fault");
}
public void resolveMappedFault() {

	System.out.println();
	System.out.println("========== RESOLVING MAPPED FAULT ==========");

	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	popupFrame.locator("#ctrl105573").selectOption("Resolved");
	page.waitForTimeout(1000);

	popupFrame.locator("#ctrl104683")
			.selectOption("Issue fault has been resolved confirm by FRT");
	page.waitForTimeout(1000);

	LoginPage.alertMessage = "";

	popupFrame.locator("#ctrl105336").scrollIntoViewIfNeeded();
	popupFrame.locator("#ctrl105336").click();

	page.waitForTimeout(4000);

	System.out.println("Mapped Fault Resolved Successfully");
}

public void verifyBothComplaintsRemovedFromFaultDashboard() {

	System.out.println();
	System.out.println("========== VERIFYING BOTH COMPLAINTS REMOVED FROM FAULT DASHBOARD ==========");

	page.waitForLoadState();
	page.waitForTimeout(3000);

	Locator firstComplaint = page.locator("td[title='" + firstComplaintNumber + "']");
	Locator secondComplaint = page.locator("td[title='" + secondComplaintNumber + "']");

	Assert.assertEquals(
			firstComplaint.count(),
			0,
			"First Complaint is still present : " + firstComplaintNumber);

	Assert.assertEquals(
			secondComplaint.count(),
			0,
			"Second Complaint is still present : " + secondComplaintNumber);

	System.out.println("First Complaint Removed : " + firstComplaintNumber);
	System.out.println("Second Complaint Removed : " + secondComplaintNumber);
	System.out.println("Both Complaints Successfully Removed From Fault Dashboard");
}

}
