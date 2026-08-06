package uhbvn;

import org.testng.Assert;

import com.microsoft.playwright.Locator;

public class FaultManagementFilterPage extends BasePage {
	
	String firstComplaintNumber = "";
	String secondComplaintNumber = "";
	String storedRegistrationDate = "";
	String storedSubDivision = "";
	String storedSourceOfComplaint = "";
	int totalRowsBeforeFilter = 0;
	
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
	
	public void openFaultDashboard() {

		System.out.println();
		System.out.println("========== OPENING FAULT DASHBOARD ==========");

		// Menu
		page.locator("#clpsBar").click();
		System.out.println("Menu Opened");
		page.waitForTimeout(1000);

		// Fault Menu
		page.locator("#span1140").click();
		page.waitForTimeout(1000);

		// Fault Dashboard
		page.locator("#a10195").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Fault Dashboard Opened");
	}
	
	public void openPendingComplaints() {

		System.out.println();
		System.out.println("========== OPENING PENDING COMPLAINTS ==========");

		page.locator("div[id='btn_104476_1_Pending Complaints']").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Pending Complaints Grid Opened.");
	}
	
	public void readPendingComplaintGridData() {

		System.out.println();
		System.out.println("========== READING PENDING COMPLAINT GRID ==========");

		Locator rows = page.locator("#tbl104503 tbody tr.jqgrow");

		totalRowsBeforeFilter = rows.count();

		System.out.println("Total Rows : " + totalRowsBeforeFilter);
		System.out.println();

		for (int i = 0; i < totalRowsBeforeFilter; i++) {

			String complaintNumber = rows.nth(i)
					.locator("td[aria-describedby='tbl104503_COMPLAINT_NO']")
					.innerText()
					.trim();

			System.out.println("Row " + (i + 1) + " : " + complaintNumber);

			if (i == 0) {
				firstComplaintNumber = complaintNumber;
			}

			if (i == 1) {
				secondComplaintNumber = complaintNumber;
			}
		}

		System.out.println();
		System.out.println("First Complaint Number  : " + firstComplaintNumber);
		System.out.println("Second Complaint Number : " + secondComplaintNumber);
	}
	
	public void readRegistrationDate() {

		System.out.println();
		System.out.println("========== READING REGISTRATION DATE ==========");

		storedRegistrationDate = page.locator("#tbl104503 tbody tr.jqgrow")
				.first()
				.locator("td[aria-describedby='tbl104503_REGISTRATION_DATE']")
				.innerText()
				.trim();

		System.out.println("Stored Registration Date : " + storedRegistrationDate);
	}
	
	
	
	public void verifyComplaintNumberFilter() {

		System.out.println();
		System.out.println("========== VERIFYING COMPLAINT NUMBER FILTER ==========");

		page.locator("#ctrl130167").fill(firstComplaintNumber);
		page.waitForTimeout(500);

		// Search Button
		page.locator("#ctrl130168").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		Locator rows = page.locator("#tbl104503 tbody tr.jqgrow");

		int totalRows = rows.count();

		System.out.println("Rows After Filter : " + totalRows);

		Assert.assertEquals(
				totalRows,
				1,
				"Exactly one record should be displayed.");

		String actualComplaintNumber = rows.first()
				.locator("td[aria-describedby='tbl104503_COMPLAINT_NO']")
				.innerText()
				.trim();

		System.out.println("Expected : " + firstComplaintNumber);
		System.out.println("Actual   : " + actualComplaintNumber);

		Assert.assertEquals(
				actualComplaintNumber,
				firstComplaintNumber,
				"Complaint Number Filter Failed.");

		System.out.println("Complaint Number Filter Working Successfully.");

		// Clear Complaint Number
		page.locator("#ctrl130167").clear();
		page.waitForTimeout(500);

		// Search Again To Reset Grid
		page.locator("#ctrl130168").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		System.out.println("Complaint Number Filter Cleared.");
	}
	public void verifyDivisionAndSubDivisionFilter() {

		System.out.println();
		System.out.println("========== VERIFYING DIVISION & SUB DIVISION FILTER ==========");

		// Select Division
		page.locator("#ctrl118251").selectOption("Panchkula");
		page.waitForTimeout(1000);

		// Select Sub Division
		page.locator("#ctrl130169").selectOption("Madanpur");
		page.waitForTimeout(3000);
		
		page.locator("#ctrl130168").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		Locator rows = page.locator("#tbl104503 tbody tr.jqgrow");

		int totalRows = rows.count();

		System.out.println("Rows After Filter : " + totalRows);

		Assert.assertTrue(totalRows > 0,
				"No records found after applying filter.");

		for (int i = 0; i < totalRows; i++) {

			String actualSubDivision = rows.nth(i)
					.locator("td[aria-describedby='tbl104503_SUBDIVISION']")
					.innerText()
					.trim();

			System.out.println("Row " + (i + 1) + " Sub Division : " + actualSubDivision);

			Assert.assertEquals(actualSubDivision,
					"Madanpur",
					"Sub Division Filter Failed.");
		}

		System.out.println();
		System.out.println("Division & Sub Division Filter Verified Successfully.");

		// Reset Division
		page.locator("#ctrl118251").selectOption("--Select--");
		page.waitForTimeout(1000);

		// Reset Sub Division
		page.locator("#ctrl130169").selectOption("--Select--");
		page.waitForTimeout(1000);

		System.out.println("Division & Sub Division Filter Cleared.");
	}

 
	public void verifyRegistrationDateFilter() {

		System.out.println();
		System.out.println("========== VERIFYING REGISTRATION DATE FILTER ==========");

		// Enter Registration Date
		page.locator("#ctrl130172").fill(storedRegistrationDate);
		page.waitForTimeout(3000);
		
		page.locator("#ctrl130168").click();
		page.waitForLoadState();
		page.waitForTimeout(3000);

		Locator rows = page.locator("#tbl104503 tbody tr.jqgrow");

		int totalRows = rows.count();

		System.out.println("Rows After Date Filter : " + totalRows);

		Assert.assertTrue(totalRows > 0,
				"No records found after applying Registration Date Filter.");

		for (int i = 0; i < totalRows; i++) {

			String actualDate = rows.nth(i)
					.locator("td[aria-describedby='tbl104503_REGISTRATION_DATE']")
					.innerText()
					.trim();

			System.out.println("Row " + (i + 1) + " Date : " + actualDate);

			Assert.assertEquals(actualDate,
					storedRegistrationDate,
					"Registration Date Filter Failed.");
		}

		System.out.println("Registration Date Filter Verified Successfully.");

		// Clear Date Filter
		page.locator("#ctrl130172").clear();
		page.waitForTimeout(1000);

		System.out.println("Registration Date Filter Cleared.");
	}
	
	
}
	
