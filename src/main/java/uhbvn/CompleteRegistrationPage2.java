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
	
	
	String complaintNumber = "";
	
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

public void registerMeterComplaintAndStoreComplaintNumber() {

System.out.println();
System.out.println("========== REGISTERING METER COMPLAINT ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);

// Complaint Type
page.locator("#ctrl104329").selectOption("Meter Complaints");
page.waitForTimeout(1000);

// Complaint Sub Type
page.locator("#ctrl104328").selectOption("Inspect and Check correctness");
page.waitForTimeout(1000);

// Search Consumer
page.locator("#ctrl109491").fill("9992233321");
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

LoginPage.alertMessage="";

page.locator("#ctrl104369").click();
page.waitForTimeout(4000);

Matcher matcher=Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);

Assert.assertTrue(matcher.find(),"Complaint Number not generated.");

complaintNumber=matcher.group();

System.out.println("Complaint Number : "+complaintNumber);
System.out.println("Meter Complaint Registered Successfully");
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

page.locator("div[id='btn_129749_1_Meter Complaints']").click();
page.waitForTimeout(3000);

//Verify Complaint Number In Grid
Locator pendingComplaint = page.locator("td[title='" + complaintNumber + "']");

pendingComplaint.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

Assert.assertTrue(pendingComplaint.isVisible(),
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

page.locator("div[id='btn_129749_1_Meter Complaints']").click();
page.waitForTimeout(3000);

// Verify Complaint Is Not Present
Locator complaint = page.locator("td[title='" + complaintNumber + "']");

Assert.assertEquals(complaint.count(), 0,
        "Complaint is visible to another Concern Officer.");

System.out.println("Complaint Not Visible For Another Concern Officer : " + complaintNumber);

}

public void switchToSeRole() {
	System.out.println();
	System.out.println("========== SWITCHING TO OTHER OFFICER PROJECT ==========");

	page.locator("#usericon").click();
	page.waitForTimeout(1000);

	page.locator("#btnbak").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	page.locator("a[title='CIR_SE_1002,1600']").click();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println("OTHER Officer Project Selected Successfully");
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
Assert.assertEquals(fromDate.inputValue().trim(), currentDate,
        "From Date is not selected as Current Date.");

Assert.assertEquals(toDate.inputValue().trim(), currentDate,
        "To Date is not selected as Current Date.");

System.out.println("From Date Selected : " + fromDate.inputValue());
System.out.println("To Date Selected   : " + toDate.inputValue());



// Search
page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
        new Page.GetByRoleOptions().setName("Search")).click();

page.waitForTimeout(3000);

// Verify Complaint
Locator complaint = page.locator("td[title='" + complaintNumber + "']");

complaint.scrollIntoViewIfNeeded();
page.waitForTimeout(3000);
complaint.waitFor();

Assert.assertTrue(
        complaint.isVisible(),
        "Complaint not found in Commercial Complaint Detailed Report.");

System.out.println("Complaint Found In Commercial Complaint Report : " + complaintNumber);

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

	
	page.locator("#ctrl25726_1").click();
	page.waitForTimeout(3000);

	FrameLocator popupFrame = page.frameLocator("#modalIframe");


	Locator complaint = popupFrame.locator("td:text-is('" + complaintNumber + "')");

	complaint.scrollIntoViewIfNeeded();
	popupFrame.locator("td:text-is('" + complaintNumber + "')").waitFor();

	Assert.assertTrue(complaint.isVisible(),
			"Complaint not found in Real Time Dashboard.");

	System.out.println("Complaint Found In Real Time Dashboard : " + complaintNumber);

}

}
