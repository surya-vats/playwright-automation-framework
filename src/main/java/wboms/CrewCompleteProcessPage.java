
package wboms;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
public class CrewCompleteProcessPage extends ComplaintGridPage {
public CrewCompleteProcessPage(Page page) {
this.page=page;

}

public void startCrewCompleteProcess() {
System.out.println("========== CREW ACTION PROCESS STARTED ==========");
logoutCurrentUser();
loginWithCrewAndSelctProject();


openTotalComplaintsAndSelectAction();
 performCrewAction("Acknowledged by Crew"); 
 page.waitForTimeout(3000);
 
 openTotalComplaintsAndSelectAction();
 performCrewAction("Crew is in Route");
 page.waitForTimeout(3000);
 
 openTotalComplaintsAndSelectAction();
 performCrewAction("Arrived at Location");
 page.waitForTimeout(3000);

openTotalComplaintsAndSelectAction();
performCrewAction("In Progress");

openTotalComplaintsAndSelectAction();
performOutageAnalysis() ;




System.out.println("========== CREW ACTION  PROCESS COMPLETED ==========");
System.out.println();

}


public void logoutCurrentUser() {
System.out.println("Logging out current user");
page.locator("#usericon").click();
page.locator("#btnlogout").click();
//page.locator("img, i, span, div").filter(new Locator.FilterOptions().setHasText("")).last();
//page.locator("text=Log out").click();
page.waitForLoadState(LoadState.DOMCONTENTLOADED);
page.waitForTimeout(3000);
System.out.println("Logout done");
}
public void loginWithCrewAndSelctProject() {
System.out.println("Login with Crew User");
page.locator("input[placeholder='UserID']").fill("9992233324");
page.locator("input[placeholder='Password']").fill("Testing@123");
page.locator("#btnlogin").click();
page.waitForLoadState(LoadState.NETWORKIDLE);
page.waitForTimeout(3000);
System.out.println("Crew Login Done");
page.locator("#divinnerDiv0 a").click();// role selection
page.waitForTimeout(3000);
page.locator("#divcfoot339").click();//wfm
page.waitForTimeout(3000);
System.out.println("WFM Project Selected");
}

public void openTotalComplaintsAndSelectAction() {

page.locator("text=Total Complaints").click();
page.waitForTimeout(3000);
System.out.println();
System.out.println("Opening Latest Complaint Action");
Locator latestRow=page.locator("tr.jqgrow").first();
Locator actionButton=latestRow.locator("input[value='Action']");
actionButton.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);
actionButton.click();
page.waitForTimeout(4000);
System.out.println("Latest Complaint Action Opened");
}
public void performCrewAction(String actionValue) {
System.out.println("Performing Action : " + actionValue);
page.locator("#ctrl133464").scrollIntoViewIfNeeded();
page.locator("#ctrl133464").selectOption(actionValue);
page.locator("#ctrl139068").selectOption("Instruction for FRT");
page.locator("#ctrl133466").fill(actionValue);
page.waitForTimeout(2000);

page.locator("#ctrl133468").click();

page.locator("text=Total Complaints").waitFor(new Locator.WaitForOptions().setTimeout(10000));
System.out.println(actionValue + " Completed");
System.out.println();
}


public void performOutageAnalysis() {
	System.out.println("========== OUTAGE ANALYSIS STARTED ==========");
	page.locator("#ctrl133464").scrollIntoViewIfNeeded();
	page.locator("#ctrl133464").selectOption("Outage Analysis*");
	page.locator("#ctrl139068").selectOption("Instruction for FRT");
	page.locator("#ctrl133466").fill("Outage Analysis");
	page.locator("#ctrl139062").click();
	
	page.waitForTimeout(10000);
	
	
	FrameLocator popupFrame=page.frameLocator("#modalIframe");




System.out.println("Finding Remarks Grid");
Locator remarksGrid=popupFrame.locator("div.ui-jqgrid").filter(new Locator.FilterOptions().setHasText("Remarks History")).last();
remarksGrid.waitFor(new Locator.WaitForOptions().setTimeout(20000));
System.out.println("Remarks Grid Found");
remarksGrid.scrollIntoViewIfNeeded();
page.waitForTimeout(3000);
Locator gridScroll=remarksGrid.locator(".ui-jqgrid-bdiv");
gridScroll.evaluate("el=>el.scrollTop=el.scrollHeight");
page.waitForTimeout(2000);
Locator rows=remarksGrid.locator("table.ui-jqgrid-btable tbody tr");
int count=rows.count();
System.out.println("Total Rows : "+count);
for(int i=0;i<count;i++){
String rowText=rows.nth(i).innerText();
System.out.println("Row "+(i+1)+" : "+rowText);
}

popupFrame.locator("#ctrl135672").waitFor();
popupFrame.locator("#ctrl135672").selectOption("Close*");


popupFrame.locator("#ctrl145811").selectOption("Overhead Line - Tree Fault");
page.waitForTimeout(2000);




popupFrame.locator("#ctrl133854").click();
page.waitForTimeout(5000);

}}

	
