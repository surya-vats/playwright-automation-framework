package wboms;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class ComplaintGridPage extends LoginPage {
	// private Page page;
	// public ComplaintGridPage(Page page) {
	//	 this.page = page;

//}
public void selectProject() {

page.waitForTimeout(2000);
Locator projectRole=page.locator("text=CCC_CCR_6").last();
projectRole.scrollIntoViewIfNeeded();

projectRole.click();
page.waitForTimeout(4000);
System.out.println("Project Selected");
}
public void verifyLatestComplaintFromGrid() {
page.locator("div[id='btn_132958_1_All Complaints']").click();
page.waitForTimeout(3000);

page.mouse().wheel(0,1500);
page.waitForTimeout(3000);
Locator latestRow=page.locator("tr.jqgrow").first();
latestRow.waitFor();
Locator visibleCells=latestRow.locator("td:not([style*='display:none'])");
System.out.println();

System.out.println("========== SEARCHING LATEST COMPLAINT ==========");
System.out.println("Feeder : "+visibleCells.nth(0).innerText().trim());
System.out.println("Complaint Number : "+visibleCells.nth(1).innerText().trim());
System.out.println("CRM ID : "+visibleCells.nth(2).innerText().trim());
System.out.println("Consumer ID : "+visibleCells.nth(3).innerText().trim());
System.out.println("Complaint Subtype : "+visibleCells.nth(4).innerText().trim());
System.out.println("Registration Date : "+visibleCells.nth(5).innerText().trim());
System.out.println("Estimated Time Left : "+visibleCells.nth(6).innerText().trim());
System.out.println("Fault ID : "+visibleCells.nth(7).innerText().trim());
System.out.println("Fault Type : "+visibleCells.nth(8).innerText().trim());
System.out.println("Crew : "+visibleCells.nth(9).innerText().trim());
System.out.println("DT Name : "+visibleCells.nth(10).innerText().trim());
System.out.println("Reopen Complaint : "+visibleCells.nth(11).innerText().trim());
System.out.println("Complaint Analysis : "+visibleCells.nth(12).innerText().trim());
System.out.println();

}}