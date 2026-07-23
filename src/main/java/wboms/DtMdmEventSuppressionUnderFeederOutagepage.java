package wboms;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

public class DtMdmEventSuppressionUnderFeederOutagepage extends BasePage {
	private String feederId;

	private String dtId;
	
	public void selectDivisionProject() {
		page.waitForTimeout(2000);

		System.out.println("Selecting Division Control Room Project");

		Locator divisionRole=page.locator("text=DIV_DCR_1").last();
		divisionRole.scrollIntoViewIfNeeded();
		divisionRole.click();

	

		System.out.println("Division Control Room Project Selected");
	}
	
	public void logoutCurrentUser() {
		System.out.println();
		System.out.println("========== USER LOGOUT ==========");
		System.out.println("Logging Out Current User");

		page.locator("#usericon").click();
		page.locator("#btnlogout").click();

		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		page.waitForTimeout(3000);

		System.out.println("Logout Successful");
		System.out.println("=================================");
		}
	public void createFeederMdmDownEvent() {
		System.out.println();
		System.out.println("========== FEEDER MDM EVENT STARTED ==========");

		feederId="0787";

		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);

		System.out.println("Mock Service Opened");

		page.locator("#serviceSelect").selectOption("Feeder MDM Event");
		page.waitForTimeout(2000);

		System.out.println("Triggering Feeder MDM Down Event");
		System.out.println("Feeder ID : "+feederId);

		page.locator("input[name='Feeder_Id']").fill(feederId);

		page.locator("select[name='Outage_Status']").selectOption("DOWN");

		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("Feeder MDM Down Event Triggered Successfully");
		System.out.println("Waiting 4 Minutes For OMS Synchronization...");

		page.waitForTimeout(240000);

		System.out.println("========== FEEDER MDM EVENT COMPLETED ==========");
		System.out.println();
		}
		
	public void verifyElevenKvFaultGridData() {
		page.waitForTimeout(2000);

		System.out.println();
		System.out.println("========== 11KV FAULT VALIDATION ==========");

		page.locator("#ctrl139254").click();
		System.out.println("Opening 11KV Fault Grid");

		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(3000);

		Locator faultRows = page.locator("tr.jqgrow").filter(
				new Locator.FilterOptions().setHasText(feederId));

		System.out.println("Matching 11KV Faults Found : " + faultRows.count());

		Locator faultRow = faultRows.first();

		faultRow.waitFor();
		faultRow.scrollIntoViewIfNeeded();

		Locator visibleCells = faultRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder       : " + visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID          : " + visibleCells.nth(1).innerText().trim());
		System.out.println("Fault Type        : " + visibleCells.nth(2).innerText().trim());
		System.out.println("Faulty Equipment  : " + visibleCells.nth(3).innerText().trim());
		System.out.println("Crew              : " + visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date        : " + visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints  : " + visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : " + visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT       : " + visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code    : " + visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed          : " + visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : " + visibleCells.nth(11).innerText().trim());

		System.out.println("------------------------------------------");
		System.out.println("Latest 11KV Fault For Feeder " + feederId + " Verified Successfully");
		System.out.println("Grid Paused For Manual Observation");
		System.out.println("==========================================");

		page.waitForTimeout(5000);
	}
	
	public void createDtMdmDownEvent() {
		System.out.println();
		System.out.println("========== DT MDM EVENT STARTED ==========");

		dtId="99I7K";

		page.navigate("http://172.30.0.125:5000/MockServices");
		page.evaluate("document.body.style.zoom='55%'");
		page.waitForLoadState(LoadState.NETWORKIDLE);

		System.out.println("Mock Service Opened");

		page.locator("#serviceSelect").selectOption("DT MDM Event");
		page.waitForTimeout(2000);

		System.out.println("Triggering DT MDM Down Event");
		System.out.println("DT ID : "+dtId);

		page.locator("input[name=\"DTR_Id\"]").dblclick();
		page.locator("input[name=\"DTR_Id\"]").fill(dtId);
		page.locator("select[name=\"Outage_Status\"]").selectOption("down");

		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Simulate Event")).click();

		System.out.println("DT MDM Down Event Triggered Successfully");
		System.out.println("Waiting For OMS Event Synchronization...");

		page.waitForTimeout(240000);

		System.out.println("========== DT MDM EVENT COMPLETED ==========");
		System.out.println();
		}
	public void verifyDtFaultGridData() {
		page.waitForTimeout(2000);

		System.out.println();
		System.out.println("========== DT FAULT VALIDATION ==========");

		page.locator("#ctrl139254").click();
		System.out.println("Opening DT Fault Grid");

		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(3000);

		Locator faultRow=page.locator("tr.jqgrow").filter(
		new Locator.FilterOptions().setHasText(dtId)
		);

		if(faultRow.count()==0){
		System.out.println("DT ID : "+dtId);
		System.out.println("No DT Fault Created");
		System.out.println("DT Event Suppressed Successfully");
		System.out.println("Grid Paused For Manual Observation");
		System.out.println("==========================================");

		page.waitForTimeout(10000);
		return;
		}

		faultRow.scrollIntoViewIfNeeded();
	

		Locator visibleCells=faultRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder       : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID          : "+visibleCells.nth(1).innerText().trim());
		System.out.println("Fault Type        : "+visibleCells.nth(2).innerText().trim());
		System.out.println("Faulty Equipment  : "+visibleCells.nth(3).innerText().trim());
		System.out.println("Crew              : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date        : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints  : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT       : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code    : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed          : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());

		System.out.println("------------------------------------------");
		System.out.println("DT Fault Found For DT ID : "+dtId);
		System.out.println("TC-123 FAILED");
		System.out.println("Grid Paused For Manual Observation");
		System.out.println("==========================================");

		page.waitForTimeout(5000);
	}
	
	public void closeElevenKvOutageToMaintainTestIndependence() {

		System.out.println();
		System.out.println("========== CLOSING 11KV OUTAGE TO MAINTAIN TEST INDEPENDENCE ==========");

		page.locator("#ctrl139254").click();

		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(3000);

		Locator faultRows = page.locator("tr.jqgrow")
				.filter(new Locator.FilterOptions().setHasText(feederId));

		int matchingRows = faultRows.count();
		System.out.println("Matching 11KV Faults Found : " + matchingRows);

		if (matchingRows == 0) {
			System.out.println("No 11KV Outage Found For Feeder : " + feederId);
			return;
		}

		Locator faultRow = faultRows.first();

		faultRow.waitFor();
		faultRow.scrollIntoViewIfNeeded();

		System.out.println("Opening Fault Analysis For Latest Feeder : " + feederId);

		Locator faultAnalysisButton = faultRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.click();

		page.waitForTimeout(5000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		popupFrame.locator("#ctrl135672").waitFor();
		popupFrame.locator("#ctrl135672").selectOption("Close*");

		popupFrame.locator("#ctrl145811").waitFor();
		popupFrame.locator("#ctrl145811").selectOption("Transformer");

		System.out.println("Submitting Outage Closure");

		popupFrame.locator("#ctrl133854").click();

		page.waitForTimeout(3000);

		System.out.println("Latest 11KV Outage Closed Successfully");
		System.out.println("========== 11KV OUTAGE CLOSED ==========");
		System.out.println();
	}

}
