package uhbvn;

import java.util.regex.Pattern;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;

import java.util.regex.Matcher;
import org.testng.Assert;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


public class FaultManagementPage2 extends BasePage {
	
	
	String complaintNumber = "";
	
	
	public void selectProjectAndRole() {

		page.waitForLoadState();
	


	

		
		page.locator("a[title='bsk_panchkula,1618']").click();

		page.waitForLoadState();
		page.waitForTimeout(2000);

		System.out.println("Role Selected");
		}
	

public void createUnplannedPage() {

page.locator("#clpsBar").click();
System.out.println("Menu Opened");

page.waitForTimeout(1000);

//Complaint Menu
	page.locator("#span980").click();
	page.waitForTimeout(1000);

	// Tripping and Breakdown Update
	page.locator("#a10862").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

page.waitForLoadState();
page.waitForTimeout(1000);
}

public void createUnplannedLtOutage() {

	System.out.println();
	System.out.println("========== CREATING UNPLANNED LT OUTAGE ==========");

	// Type
	page.locator("#ctrl112868").selectOption("Unplanned Outage");
	page.waitForTimeout(1000);

	// Down Type
	page.locator("#ctrl112867").selectOption("Area");
	page.waitForTimeout(1000);

	// Fault Type
	page.locator("#ctrl118321").selectOption("LT");
	page.waitForTimeout(1000);

	// Fault Sub Type
	page.locator("#ctrl118322").selectOption("Fuse Off");
	page.waitForTimeout(1000);

	// Division
	page.locator("#ctrl112874").selectOption("Panchkula");
	page.waitForTimeout(1000);

	// Sub Division
	page.locator("#ctrl112877").selectOption("City Panchkula");
	page.waitForTimeout(1000);

	// Open Area Dropdown
	Locator area = page.locator("#multiselect112873");
	area.waitFor();
	area.click();

	// Select Sector 19
	page.locator("label:has-text('Sector 19') input[type='checkbox']").check();
	page.waitForTimeout(1000);

	// To Date - Current Date
	String currentDate = LocalDate.now()
			.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));

	page.locator("#ctrl112882").fill(currentDate);
	page.waitForTimeout(500);

	// To Time - Current Time + 1 Hour and next 10-minute slot
	LocalTime expectedTime = LocalTime.now().plusHours(1);

	int roundedMinute = ((expectedTime.getMinute() + 9) / 10) * 10;

	if (roundedMinute == 60) {
		expectedTime = expectedTime.plusHours(1).withMinute(0);
	} else {
		expectedTime = expectedTime.withMinute(roundedMinute);
	}

	expectedTime = expectedTime.withSecond(0).withNano(0);

	String toTime = expectedTime
			.format(DateTimeFormatter.ofPattern("hh:mm a"));

	page.locator("#ctrl112879").fill(toTime);
	page.locator("#ctrl112879").press("Tab");
	page.waitForTimeout(1000);

	System.out.println("To Date : " + currentDate);
	System.out.println("To Time : " + toTime);

	// Reason Fault
	page.locator("#ctrl112884").selectOption("CABLE BOX DAMAGE");
	page.waitForTimeout(1000);

	// Validate
	page.locator("#btncap112886").click();
	page.waitForTimeout(3000);

	// Save
	page.locator("#ctrl112885").click();
	page.waitForTimeout(5000);

	System.out.println("Unplanned LT Outage Created Successfully.");
}
  
public void registerComplaintAndStoreComplaintNumber() { 
	
	page.locator("#a10178").click();
	System.out.println("Complaint Registration Page Opened");
	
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

Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
matcher.find();

complaintNumber = matcher.group();

System.out.println("Complaint Number : " + complaintNumber);
System.out.println();
System.out.println("Both Complaints Registered Successfully.");
}


public void verifyComplaintAutoMappedInPendingComplaintGrid() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT AUTO MAPPED WITH LT FAULT ==========");

	// Open Dashboard Menu
	page.locator("#span1140").click();
	page.waitForTimeout(1000);

	// Open Fault Dashboard
	page.locator("#a10195").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Open Pending Complaints
	page.locator("div[id='btn_104476_1_Pending Complaints']").click();
	page.waitForTimeout(4000);

	// Find complaint in grid
	Locator complaint = page.locator(
			"td[aria-describedby='tbl104503_COMPLAINT_NO'] label")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber));

	complaint.scrollIntoViewIfNeeded();
	page.waitForTimeout(30000);

	Assert.assertTrue(
			complaint.isVisible(),
			"Complaint not found in Pending Complaints Grid : " + complaintNumber);

	// Find same complaint row
	Locator row = complaint.locator("xpath=ancestor::tr");

	// Read Fault Type from same row
	String actualFaultType = row
			.locator("td[aria-describedby='tbl104503_FAULT_TYPE']")
			.innerText()
			.trim();

	// Read Status
	String actualStatus = row
			.locator("td[aria-describedby='tbl104503_STATUS']")
			.innerText()
			.trim();

	System.out.println("Complaint Number : " + complaintNumber);
	System.out.println("Status           : " + actualStatus);
	System.out.println("Fault Type       : " + actualFaultType);

	Assert.assertEquals(
			actualFaultType,
			"LT",
			"Complaint is not auto mapped with LT Fault.");

	System.out.println("Complaint Found In Pending Complaints Grid.");
	System.out.println("Complaint Auto Mapped With LT Fault Successfully.");
	System.out.println("TC_68 Verified Successfully.");
}

public void verifyComplaintAutoMappedWithLtFault() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT AUTO MAPPED WITH LT FAULT ==========");

	// Open LT Fault Grid
	page.locator("div[id='btn_104475_4_LT Fault']").click();

	page.waitForLoadState();
	page.waitForTimeout(3000);

	// Find Sector 19 Row
	Locator row = page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHas(
					page.locator("td[aria-describedby='tbl104582_FEEDER'] label:has-text('Sector 19')")))
			.first();

	row.waitFor();
	
	// 👇 Ye 2 line add karo
	row.scrollIntoViewIfNeeded();
	page.waitForTimeout(30000);

	// Area
	String actualArea = row
		    .locator("td[aria-describedby='tbl104582_FEEDER']")
		    .innerText()
		    .trim();
	// Fault Type
	String actualFaultType = row
			.locator("td[aria-describedby='tbl104582_FAULT_TYPE']")
			.innerText()
			.trim();

	// Number Of Complaints
	String actualComplaintCount = row
			.locator("td[aria-describedby='tbl104582_NO_OF_COMPLAINT']")
			.innerText()
			.trim();

	System.out.println("Area                : " + actualArea);
	System.out.println("Fault Type          : " + actualFaultType);
	System.out.println("No Of Complaints    : " + actualComplaintCount);

	Assert.assertEquals(actualArea, "Sector 19");
	Assert.assertEquals(actualFaultType, "LT");
	Assert.assertEquals(actualComplaintCount, "1");
	
	page.waitForTimeout(3000);

	System.out.println("Complaint Auto Mapped With LT Fault Successfully.");
}

public void resolveLtFault() {

	System.out.println();
	System.out.println("========== RESOLVING LT FAULT ==========");

	// Click LT link (Sector 19 row)
	page.locator("tr.jqgrow")
			.filter(new Locator.FilterOptions().setHas(
					page.locator("td[aria-describedby='tbl104582_FEEDER']:has-text('Sector 19')")))
			.first()
			.locator("td[aria-describedby='tbl104582_FAULT_TYPE'] label")
			.click();

	page.waitForTimeout(1000);

	// Popup Frame
	FrameLocator popupFrame = page.frameLocator("#modalIframe");

	// Wait for Popup
	popupFrame.locator("#ctrl105573").waitFor();

	// Action
	popupFrame.locator("#ctrl105573").selectOption("Resolved");
	page.waitForTimeout(1000);

	// Remarks
	popupFrame.locator("#ctrl104683")
			.selectOption("Issue fault has been resolved confirm by FRT");
	page.waitForTimeout(1000);
	


	// Update
	popupFrame.locator("#ctrl105336").click();
	page.waitForTimeout(1000);

	System.out.println("LT Fault Resolved Successfully.");
}
public void verifyComplaintRemovedFromPendingComplaintGrid() {

	System.out.println();
	System.out.println("========== VERIFYING COMPLAINT REMOVED FROM PENDING GRID ==========");

	// Pending Complaints
	page.locator("div[id='btn_104476_1_Pending Complaints']").click();
	page.waitForLoadState();
	page.waitForTimeout(4000);

	// Scroll Grid
	page.locator("#gview_tbl104503").scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);

	// Search Complaint Number
	Locator complaint = page.locator(
			"td[aria-describedby='tbl104503_COMPLAINT_NO'] label")
			.filter(new Locator.FilterOptions().setHasText(complaintNumber));

	// Verify Complaint Removed
	Assert.assertFalse(
			complaint.isVisible(),
			"Complaint is still present in Pending Complaints Grid : " + complaintNumber);

	System.out.println("Complaint Number : " + complaintNumber);
	System.out.println("Complaint Auto Closed Successfully.");
	System.out.println("Complaint Removed From Pending Complaints Grid.");
}

}
