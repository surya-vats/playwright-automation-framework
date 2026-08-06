package uhbvn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;

public class FaultManagementRoleAccessPage extends BasePage {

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
	
	String complaintNumber = "";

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
		page.locator("td[title='House No 200 to 400 Sector 27'] label.clickableLabel").click();
		page.waitForTimeout(2000);

		// Remarks
		page.locator("#ctrl104367").scrollIntoViewIfNeeded();
		page.locator("#ctrl104367").fill("Automation Testing - TC_78");

		LoginPage.alertMessage = "";

		// Submit
		page.locator("#ctrl104369").click();
		page.waitForTimeout(4000);

		Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
		matcher.find();

		complaintNumber = matcher.group();

		System.out.println("Complaint Number : " + complaintNumber);
		System.out.println("Complaint Registered Successfully.");
	}
	
	public void openFaultDashboard() {

		System.out.println();
		System.out.println("========== OPENING FAULT DASHBOARD ==========");

	
		// Fault Menu
		page.locator("#span1140").click();
		page.waitForTimeout(1000);

		// Fault Dashboard
		page.locator("#a10195").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Fault Dashboard Opened.");
	}
	
	public void openPendingComplaints() {

		System.out.println();
		System.out.println("========== OPENING PENDING COMPLAINTS ==========");

		// Pending Complaints
		page.locator("div[id='btn_104476_1_Pending Complaints']").click();

		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Pending Complaints Grid Opened.");
	}

	public void verifyFmsPopupOpenedSuccessfully() {

		System.out.println();
		System.out.println("========== VERIFYING FMS POPUP ==========");

		Locator complaint = page.locator(
				"td[aria-describedby='tbl104503_COMPLAINT_NO'] label")
				.filter(new Locator.FilterOptions().setHasText(complaintNumber));

		complaint.scrollIntoViewIfNeeded();
		complaint.click();
		page.waitForTimeout(2000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		popupFrame.locator("#ctrl105572").waitFor();
		popupFrame.locator("#ctrl105572").selectOption("Create New Fault");
		page.waitForTimeout(3000);

		Assert.assertTrue(
		        page.getByText("Fault Management System").isVisible(),
		        "Fault Management System popup is not opened.");

		System.out.println("Fault Management System Popup Opened Successfully.");

		page.locator("span.fa.fa-close").last().click();
		page.waitForTimeout(2000);

		System.out.println("Fault Management System Popup Closed Successfully.");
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
	
	public void openPanchkulaComplaintsForOutboundRole() {

		System.out.println();
		System.out.println("========== OPENING PANCHKULA COMPLAINTS FOR OUTBOUND ROLE ==========");
		
		page.locator("div[id='btn_104476_1_Pending Complaints']").click();
		page.locator("div[id='btn_104492_1002_Panchkula']").click();
	
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Panchkula Complaint Grid Opened Successfully.");
	}
	public void resolveFaultAndCloseComplaint() {

		System.out.println();
		System.out.println("========== RESOLVING FAULT ==========");

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		// Fault Type
		popupFrame.locator("#ctrl104674").selectOption("LT");
		page.waitForTimeout(1000);

		// Fault Sub Type
		popupFrame.locator("#ctrl104675").selectOption("Fuse Off");
		page.waitForTimeout(1000);

		// Fault Level
		popupFrame.locator("#ctrl104678").selectOption("Area");
		page.waitForTimeout(1000);

		// Estimated Time (Minutes)
		popupFrame.locator("#ctrl129519").selectOption("10");
		page.waitForTimeout(1000);

		// FRT From Other Area
		popupFrame.locator("#ctrl109404").check();
		page.waitForTimeout(1000);

		// Select First Available FRT
		popupFrame.locator("input[value='Select']").first().click();
		page.waitForTimeout(2000);

		// Action
		popupFrame.locator("#ctrl105573").selectOption("Resolved");
		page.waitForTimeout(1000);

		// Remarks
		popupFrame.locator("#ctrl104683")
				.selectOption("Issue fault has been resolved confirm by FRT");
		page.waitForTimeout(1000);

		// Update
		popupFrame.locator("#ctrl105336").click();
		page.waitForTimeout(5000);

		System.out.println("Fault Resolved Successfully.");
	}
	
}
