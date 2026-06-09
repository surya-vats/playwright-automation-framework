package wboms;

import org.testng.Assert;

import com.microsoft.playwright.Locator;

public class FaultDashboardPage extends BasePage {
	private int elevenKvFaultCount;
	private int dtFaultCount;
	
	public void selectProject() {

		page.waitForTimeout(2000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(4000);
		System.out.println("Project Selected");
		}
	
	
	public void readFaultCounts(String faultType) {
		page.waitForTimeout(3000);

		Locator thirtyThreeKvFault=page.locator("[id='btn_132959_1_33KV Fault']");
		Locator elevenKvFault=page.locator("[id='btn_132959_2_11KV Fault']");
		Locator dtFault=page.locator("[id='btn_132959_3_DT Fault']");
		Locator ltFault=page.locator("[id='btn_132959_4_LT Fault']");

		String thirtyThreeKvCount=thirtyThreeKvFault.innerText().split("\\n")[0].trim();
		String elevenKvCount=elevenKvFault.innerText().split("\\n")[0].trim();
		String dtFaultCountText=dtFault.innerText().split("\\n")[0].trim();
		String ltFaultCount=ltFault.innerText().split("\\n")[0].trim();

		elevenKvFaultCount=Integer.parseInt(elevenKvCount);
		dtFaultCount=Integer.parseInt(dtFaultCountText);

		System.out.println();
		System.out.println("========== "+faultType+" ==========");
		System.out.println("33KV Fault Count : "+thirtyThreeKvCount);
		System.out.println("11KV Fault Count : "+elevenKvCount);
		System.out.println("DT Fault Count : "+dtFaultCountText);
		System.out.println("LT Fault Count : "+ltFaultCount);
		System.out.println("====================================");
		System.out.println();
	}
	
	public void validateThirtyThreeKvFaultCountAgainstGrid() {
		page.waitForTimeout(2000);

		Locator thirtyThreeKvFault=page.locator("[id='btn_132959_1_33KV Fault']");
		String thirtyThreeKvCount=thirtyThreeKvFault.innerText().split("\\n")[0].trim();

		int thirtyThreeKvFaultCount=Integer.parseInt(thirtyThreeKvCount);

		if(thirtyThreeKvFaultCount==0) {
		System.out.println("No 33KV Fault Available For Validation");
		return;
		}

		thirtyThreeKvFault.click();
		page.waitForTimeout(3000);

		Locator rows=page.locator("tr.jqgrow");
		int actualGridRows=rows.count();

		System.out.println("33KV Fault Dashboard Count : "+thirtyThreeKvFaultCount);
		System.out.println("33KV Fault Grid Rows : "+actualGridRows);

		Assert.assertEquals(actualGridRows,thirtyThreeKvFaultCount,"33KV Fault Count Mismatch");

		System.out.println("33KV Fault Count Validation Passed");
		printGridData("33KV Fault");
	
	}
	public void validateElevenKvFaultCountAgainstGrid() {
		page.waitForTimeout(2000);

		if(elevenKvFaultCount==0) {
		System.out.println("No 11KV Fault Available For Validation");
		return;
		}

		page.locator("[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(3000);

		Locator rows=page.locator("tr.jqgrow");
		int actualGridRows=rows.count();

		System.out.println("11KV Fault Dashboard Count : "+elevenKvFaultCount);
		System.out.println("11KV Fault Grid Rows : "+actualGridRows);

		Assert.assertEquals(actualGridRows,elevenKvFaultCount,"11KV Fault Count Mismatch");

		System.out.println("11KV Fault Count Validation Passed");
		printGridData("11KV Fault");
		
	}
	public void validateDtFaultCountAgainstGrid() {
		page.waitForTimeout(2000);

		if(dtFaultCount==0) {
		System.out.println("No DT Fault Available For Validation");
		return;
		}

		page.locator("[id='btn_132959_3_DT Fault']").click();
		page.waitForTimeout(3000);

		Locator rows=page.locator("tr.jqgrow");
		int actualGridRows=rows.count();

		System.out.println("DT Fault Dashboard Count : "+dtFaultCount);
		System.out.println("DT Fault Grid Rows : "+actualGridRows);

		Assert.assertEquals(actualGridRows,dtFaultCount,"DT Fault Count Mismatch");

		System.out.println("DT Fault Count Validation Passed");
		printGridData("DT Fault");
		}
	public void validateLtFaultCountAgainstGrid() {
		page.waitForTimeout(2000);

		Locator ltFault=page.locator("[id='btn_132959_4_LT Fault']");
		String ltFaultCountText=ltFault.innerText().split("\\n")[0].trim();

		int ltFaultCount=Integer.parseInt(ltFaultCountText);

		if(ltFaultCount==0) {
		System.out.println("No LT Fault Available For Validation");
		return;
		}

		ltFault.click();
		page.waitForTimeout(3000);

		Locator rows=page.locator("tr.jqgrow");
		int actualGridRows=rows.count();

		System.out.println("LT Fault Dashboard Count : "+ltFaultCount);
		System.out.println("LT Fault Grid Rows : "+actualGridRows);

		Assert.assertEquals(actualGridRows,ltFaultCount,"LT Fault Count Mismatch");

		System.out.println("LT Fault Count Validation Passed");
		printGridData("LT Fault");
		}
	
	public void selectUnassignedFault() {
		System.out.println("Selecting Unassigned Fault");
		page.locator("#radio1_134397").click();
		page.waitForTimeout(3000);
	}
	
	public void selectFaultLocatePending() {
		System.out.println("Selecting Fault Locate Pending");
		page.locator("#radio2_134397").click();
		page.waitForTimeout(3000);
	}
	
	private void printGridData(String faultTypeName) {

		Locator rows=page.locator("tr.jqgrow");
		int rowCount=rows.count();

		if(rowCount==0) {
		System.out.println("No "+faultTypeName+" Records Available In Grid");
		return;
		}

		System.out.println();
		System.out.println("========== "+faultTypeName+" GRID DATA ==========");

		for(int i=0;i<rowCount;i++) {

		Locator currentRow=rows.nth(i);
		Locator visibleCells=currentRow.locator("td:not([style*='display:none'])");
		
		if(visibleCells.count()<13) {
			System.out.println("Grid Column Count Mismatch");
			continue;
			}

		System.out.println();
		System.out.println("ROW : "+(i+1));

		System.out.println("Area/Feeder : "+visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : "+visibleCells.nth(1).innerText().trim());
		System.out.println("Fault Type : "+visibleCells.nth(2).innerText().trim());
		System.out.println("Faulty Equipment : "+visibleCells.nth(3).innerText().trim());
		System.out.println("Crew : "+visibleCells.nth(4).innerText().trim());
		System.out.println("Start Date : "+visibleCells.nth(5).innerText().trim());
		System.out.println("No Of Complaints : "+visibleCells.nth(6).innerText().trim());
		System.out.println("Impacted Consumer : "+visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : "+visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : "+visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : "+visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : "+visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Assign : "+visibleCells.nth(12).innerText().trim());
		}
		}
		

}


