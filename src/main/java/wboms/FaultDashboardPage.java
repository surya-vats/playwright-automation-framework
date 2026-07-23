package wboms;

import org.testng.Assert;

import com.microsoft.playwright.Locator;

public class FaultDashboardPage extends BasePage {
	private int elevenKvFaultCount;
	private int dtFaultCount;
	
	public void selectProject() {

		page.waitForTimeout(1000);
		Locator projectRole=page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();

		projectRole.click();
		page.waitForTimeout(10000);
		System.out.println("Project Selected");
		}
	
	
	public void validateConfirmedFaultDashboard() {

		System.out.println();
		System.out.println("========== TC-76 CONFIRMED FAULT VALIDATION ==========");

		page.waitForTimeout(3000);

		Locator thirtyThreeKvFault=page.locator("[id='btn_132959_1_33KV Fault']");
		Locator elevenKvFault=page.locator("[id='btn_132959_2_11KV Fault']");
		Locator dtFault=page.locator("[id='btn_132959_3_DT Fault']");
		Locator ltFault=page.locator("[id='btn_132959_4_LT Fault']");

		String thirtyThreeKvCountText=thirtyThreeKvFault.innerText().split("\\n")[0].trim();
		String elevenKvCountText=elevenKvFault.innerText().split("\\n")[0].trim();
		String dtFaultCountText=dtFault.innerText().split("\\n")[0].trim();
		String ltFaultCountText=ltFault.innerText().split("\\n")[0].trim();

		int thirtyThreeKvCount=Integer.parseInt(thirtyThreeKvCountText);
		int elevenKvCount=Integer.parseInt(elevenKvCountText);
		int dtCount=Integer.parseInt(dtFaultCountText);
		int ltCount=Integer.parseInt(ltFaultCountText);

		System.out.println();
		System.out.println("========== CONFIRMED FAULT ==========");
		System.out.println("33KV Fault Count : "+thirtyThreeKvCount);
		System.out.println("11KV Fault Count : "+elevenKvCount);
		System.out.println("DT Fault Count : "+dtCount);
		System.out.println("LT Fault Count : "+ltCount);
		System.out.println("====================================");
		System.out.println();

		//===================== 33KV =====================

		if(thirtyThreeKvCount==0) {

			System.out.println("No 33KV Fault Available For Validation");

		} else {

			thirtyThreeKvFault.scrollIntoViewIfNeeded();
			thirtyThreeKvFault.click();

			page.waitForTimeout(3000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("33KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("33KV Fault Dashboard Count : "+thirtyThreeKvCount);
			System.out.println("33KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,thirtyThreeKvCount,"33KV Fault Count Mismatch");

			System.out.println("33KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== 11KV =====================

		if(elevenKvCount==0) {

			System.out.println("No 11KV Fault Available For Validation");

		} else {

			elevenKvFault.scrollIntoViewIfNeeded();
			elevenKvFault.click();

			page.waitForLoadState();
			page.waitForTimeout(6000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("11KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("11KV Fault Dashboard Count : "+elevenKvCount);
			System.out.println("11KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,elevenKvCount,"11KV Fault Count Mismatch");

			System.out.println("11KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== DT =====================
		if(dtCount==0) {

			System.out.println("No DT Fault Available For Validation");

		} else {

			System.out.println("Clicking DT Fault");

			dtFault.scrollIntoViewIfNeeded();
			dtFault.click();

			page.waitForLoadState();
			page.waitForTimeout(7000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("DT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("DT Fault Dashboard Count : "+dtCount);
			System.out.println("DT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,dtCount,"DT Fault Count Mismatch");

			System.out.println("DT Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== LT =====================

		if(ltCount==0) {

			System.out.println("No LT Fault Available For Validation");

		} else {

			ltFault.scrollIntoViewIfNeeded();
			ltFault.click();

			page.waitForLoadState();
			page.waitForTimeout(5000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("LT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("LT Fault Dashboard Count : "+ltCount);
			System.out.println("LT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,ltCount,"LT Fault Count Mismatch");

			System.out.println("LT Fault Count Validation Passed");
		}

		System.out.println();
		System.out.println("========== TC-76 CONFIRMED FAULT VALIDATION COMPLETED ==========");
		System.out.println();
	}
	
	public void validateUnassignedFaultDashboard() {

		System.out.println();
		System.out.println("========== TC-77 UNASSIGNED FAULT VALIDATION ==========");

		System.out.println("Selecting Unassigned Fault");
		page.locator("#radio1_134397").click();
		page.waitForTimeout(3000);
		System.out.println("Unassigned Fault Selected");

		Locator thirtyThreeKvFault=page.locator("[id='btn_132959_1_33KV Fault']");
		Locator elevenKvFault=page.locator("[id='btn_132959_2_11KV Fault']");
		Locator dtFault=page.locator("[id='btn_132959_3_DT Fault']");
		Locator ltFault=page.locator("[id='btn_132959_4_LT Fault']");

		String thirtyThreeKvCountText=thirtyThreeKvFault.innerText().split("\\n")[0].trim();
		String elevenKvCountText=elevenKvFault.innerText().split("\\n")[0].trim();
		String dtFaultCountText=dtFault.innerText().split("\\n")[0].trim();
		String ltFaultCountText=ltFault.innerText().split("\\n")[0].trim();

		int thirtyThreeKvCount=Integer.parseInt(thirtyThreeKvCountText);
		int elevenKvCount=Integer.parseInt(elevenKvCountText);
		int dtCount=Integer.parseInt(dtFaultCountText);
		int ltCount=Integer.parseInt(ltFaultCountText);

		System.out.println();
		System.out.println("========== UNASSIGNED FAULT ==========");
		System.out.println("33KV Fault Count : "+thirtyThreeKvCount);
		System.out.println("11KV Fault Count : "+elevenKvCount);
		System.out.println("DT Fault Count : "+dtCount);
		System.out.println("LT Fault Count : "+ltCount);
		System.out.println("====================================");
		System.out.println();

		//===================== 33KV =====================

		if(thirtyThreeKvCount==0) {

			System.out.println("No 33KV Fault Available For Validation");

		} else {

			thirtyThreeKvFault.scrollIntoViewIfNeeded();
			thirtyThreeKvFault.click();

			page.waitForTimeout(3000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("33KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("33KV Fault Dashboard Count : "+thirtyThreeKvCount);
			System.out.println("33KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,thirtyThreeKvCount,"33KV Fault Count Mismatch");

			System.out.println("33KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== 11KV =====================

		if(elevenKvCount==0) {

			System.out.println("No 11KV Fault Available For Validation");

		} else {

			elevenKvFault.scrollIntoViewIfNeeded();
			elevenKvFault.click();

		
			page.waitForTimeout(6000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("11KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("11KV Fault Dashboard Count : "+elevenKvCount);
			System.out.println("11KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,elevenKvCount,"11KV Fault Count Mismatch");

			System.out.println("11KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== DT =====================
		if(dtCount==0) {

			System.out.println("No DT Fault Available For Validation");

		} else {

			System.out.println("Clicking DT Fault");

			dtFault.scrollIntoViewIfNeeded();
			dtFault.click();

			page.waitForTimeout(7000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("DT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("DT Fault Dashboard Count : "+dtCount);
			System.out.println("DT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,dtCount,"DT Fault Count Mismatch");

			System.out.println("DT Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== LT =====================

		if(ltCount==0) {

			System.out.println("No LT Fault Available For Validation");

		} else {

			ltFault.scrollIntoViewIfNeeded();
			ltFault.click();

			page.waitForLoadState();
			page.waitForTimeout(5000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("LT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("LT Fault Dashboard Count : "+ltCount);
			System.out.println("LT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,ltCount,"LT Fault Count Mismatch");

			System.out.println("LT Fault Count Validation Passed");
		}

		System.out.println();
		System.out.println("========== TC-77 UNASSIGNED FAULT VALIDATION COMPLETED ==========");
		System.out.println();
	}
	
	public void validateFaultLocatePendingDashboard() {

		System.out.println();
		System.out.println("========== TC-78 FAULT LOCATE PENDING VALIDATION ==========");

		System.out.println("Selecting Fault Locate Pending");
		page.locator("#radio2_134397").click();
		page.waitForTimeout(3000);
		System.out.println("Fault Locate Pending Selected");

		Locator thirtyThreeKvFault=page.locator("[id='btn_132959_1_33KV Fault']");
		Locator elevenKvFault=page.locator("[id='btn_132959_2_11KV Fault']");
		Locator dtFault=page.locator("[id='btn_132959_3_DT Fault']");
		Locator ltFault=page.locator("[id='btn_132959_4_LT Fault']");

		String thirtyThreeKvCountText=thirtyThreeKvFault.innerText().split("\\n")[0].trim();
		String elevenKvCountText=elevenKvFault.innerText().split("\\n")[0].trim();
		String dtFaultCountText=dtFault.innerText().split("\\n")[0].trim();
		String ltFaultCountText=ltFault.innerText().split("\\n")[0].trim();

		int thirtyThreeKvCount=Integer.parseInt(thirtyThreeKvCountText);
		int elevenKvCount=Integer.parseInt(elevenKvCountText);
		int dtCount=Integer.parseInt(dtFaultCountText);
		int ltCount=Integer.parseInt(ltFaultCountText);

		System.out.println();
		System.out.println("========== FAULT LOCATE PENDING ==========");
		System.out.println("33KV Fault Count : "+thirtyThreeKvCount);
		System.out.println("11KV Fault Count : "+elevenKvCount);
		System.out.println("DT Fault Count : "+dtCount);
		System.out.println("LT Fault Count : "+ltCount);
		System.out.println("====================================");
		System.out.println();

		//===================== 33KV =====================

		if(thirtyThreeKvCount==0) {

			System.out.println("No 33KV Fault Available For Validation");

		} else {

			thirtyThreeKvFault.scrollIntoViewIfNeeded();
			thirtyThreeKvFault.click();

			page.waitForTimeout(3000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("33KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("33KV Fault Dashboard Count : "+thirtyThreeKvCount);
			System.out.println("33KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,thirtyThreeKvCount,"33KV Fault Count Mismatch");

			System.out.println("33KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== 11KV =====================

		if(elevenKvCount==0) {

			System.out.println("No 11KV Fault Available For Validation");

		} else {

			elevenKvFault.scrollIntoViewIfNeeded();
			elevenKvFault.click();

			page.waitForLoadState();
			page.waitForTimeout(6000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("11KV Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("11KV Fault Dashboard Count : "+elevenKvCount);
			System.out.println("11KV Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,elevenKvCount,"11KV Fault Count Mismatch");

			System.out.println("11KV Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== DT =====================
		if(dtCount==0) {

			System.out.println("No DT Fault Available For Validation");

		} else {

			System.out.println("Clicking DT Fault");

			dtFault.scrollIntoViewIfNeeded();
			dtFault.click();

			page.waitForLoadState();
			page.waitForTimeout(7000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("DT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("DT Fault Dashboard Count : "+dtCount);
			System.out.println("DT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,dtCount,"DT Fault Count Mismatch");

			System.out.println("DT Fault Count Validation Passed");
		}

		page.waitForTimeout(2000);

		//===================== LT =====================

		if(ltCount==0) {

			System.out.println("No LT Fault Available For Validation");

		} else {

			ltFault.scrollIntoViewIfNeeded();
			ltFault.click();

			page.waitForLoadState();
			page.waitForTimeout(5000);

			Locator gridWrapper=page.locator("#innerHTML133635");
			gridWrapper.waitFor();

			Locator rows=page.locator("tr.jqgrow");

			try {
				rows.first().waitFor(new Locator.WaitForOptions().setTimeout(10000));
			} catch(Exception e) {
				System.out.println("LT Grid did not load within 10 seconds");
			}

			page.waitForTimeout(1000);

			int actualGridRows=rows.count();

			System.out.println("LT Fault Dashboard Count : "+ltCount);
			System.out.println("LT Fault Grid Rows : "+actualGridRows);

			Assert.assertEquals(actualGridRows,ltCount,"LT Fault Count Mismatch");

			System.out.println("LT Fault Count Validation Passed");
		}

		System.out.println();
		System.out.println("========== TC-78 FAULT LOCATE PENDING VALIDATION COMPLETED ==========");
		System.out.println();
	}}