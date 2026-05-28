package wboms;

import com.microsoft.playwright.Frame;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CrewAssignPage extends ComplaintGridPage {
	
	public CrewAssignPage(Page page) {
	    this.page = page;
	}

    public void assignCrewToComplaint() {
    	System.out.println();
    	
    	System.out.println("========== ASSIGNING CREW ==========");

    	Locator latestRow=page.locator("tr.jqgrow").first();
    	Locator complaintAnalysisButton=latestRow.locator("input[value='Complaint Analysis']");
    	complaintAnalysisButton.scrollIntoViewIfNeeded();
    	page.waitForTimeout(2000);
    	System.out.println("Opening Complaint Analysis");
    	complaintAnalysisButton.click();
    	page.waitForTimeout(5000);
    	System.out.println("Complaint Analysis Opened");

 
    	FrameLocator popupFrame=page.frameLocator("#modalIframe");
Locator actionDropdown=popupFrame.locator("#ctrl135672");
actionDropdown.waitFor();
actionDropdown.selectOption("Allocate VAN");

        // ===== CREW GRID =====

System.out.println("Searching Crew : Ankit LT Van");
Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");
page.waitForTimeout(5000);
Locator crewRows=crewGrid.locator("tbody tr");
int rowCount=crewRows.count();
System.out.println("Total Crew Rows : "+rowCount);
boolean crewFound=false;
for(int i=0;i<rowCount;i++){
Locator row=crewRows.nth(i);
String rowText=row.innerText().trim();
if(rowText.toLowerCase().contains("Ankit LT Van".toLowerCase())){
crewFound=true;
System.out.println("Matching Crew Found : Ankit LT Van");
Locator selectButton=row.locator("input[value='Select']");
selectButton.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);
selectButton.click(new Locator.ClickOptions().setForce(true));
page.waitForTimeout(3000);
System.out.println("Crew Selected Successfully");
break;
}
}
if(!crewFound){
System.out.println("Crew NOT Found In Crew Grid");
}
page.waitForTimeout(3000);
Locator submitButton=popupFrame.locator("#ctrl133854");
submitButton.scrollIntoViewIfNeeded();

System.out.println("Clicking Submit Button");

submitButton.click();
page.waitForTimeout(3000);


System.out.println("Crew Assigned Successfully");

        System.out.println("========== CREW ASSIGNMENT COMPLETED ==========");
    }
}