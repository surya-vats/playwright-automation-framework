package uhbvn;

import org.testng.Assert;

public class NoSupplyAutoSelectionPage extends BasePage {
	
	public void selectProjectAndRole() {

		page.waitForLoadState();
	

		// Select Project
		page.locator("#divcard304").click();
		System.out.println("Project Selected");

		page.waitForLoadState();
	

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

public void verifyNoSupplyAutoSelection() {

System.out.println("========== VERIFYING NO SUPPLY AUTO SELECTION ==========");

page.locator("#ctrl104329").selectOption("No Supply");

page.waitForTimeout(2000);

String complaintSubType=page.locator("#ctrl104328 option:checked").textContent().trim();

System.out.println("Complaint Type : No Supply");
System.out.println("Complaint Sub Type : "+complaintSubType);

Assert.assertEquals(complaintSubType,"No Supply","Complaint Sub Type is not auto selected");

System.out.println("Complaint Sub Type Auto Selected Successfully");
}
}