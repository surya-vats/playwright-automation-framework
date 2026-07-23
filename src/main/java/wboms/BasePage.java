package wboms;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BasePage {

protected static Page page;
protected static BrowserContext context;
protected static APIRequestContext request;




protected static String latestComplaintNumber;
public static APIRequestContext apiRequestContext;


public static void initApiContext(Playwright playwright) {
    apiRequestContext = playwright.request().newContext();
}




public void cleanupExistingOutages() {
	closeExisting11KvOutage();
	closeExistingDtOutage();
	closeExistingLtOutage();
}

public void closeExisting11KvOutage() {

	System.out.println();
	System.out.println("========== CHECKING EXISTING 11KV OUTAGE ==========");

	try {

		page.locator("text=DIV_DCR_1").click();
		page.waitForTimeout(3000);

		page.locator("#ctrl139254").click();

		Locator elevenKvButton = page.locator("[id='btn_132959_2_11KV Fault']");
		String count = elevenKvButton.innerText().split("\\n")[0].trim();

		if(count.equals("0")) {
			System.out.println("No 11KV Outage Present");
			System.out.println("========== 11KV CLEANUP COMPLETED ==========");
			System.out.println();
			return;
		}

		elevenKvButton.click();

		Locator rows = page.locator("tr.jqgrow");
		rows.first().waitFor();

		boolean outageFound = false;

		for(int i=0;i<rows.count();i++) {

			Locator row = rows.nth(i);
			Locator cells = row.locator("td:not([style*='display:none'])");

			String feeder = cells.nth(0).innerText().trim();

			if(feeder.contains("MADHUSUDAN")) {

				outageFound = true;

				System.out.println("Existing 11KV Outage Found : " + feeder);

				row.locator("input[value='Fault Analysis']").click();

				page.waitForTimeout(3000);

				if(page.locator("#modalIframe").count()==0 || !page.locator("#modalIframe").isVisible()) {
					System.out.println("Fault Analysis Popup Not Opened");
					break;
				}

				FrameLocator popup = page.frameLocator("#modalIframe");

				popup.locator("#ctrl135672").selectOption("Close*");
				popup.locator("#ctrl145811").selectOption("Transformer");
				popup.locator("#ctrl133854").click();

				page.waitForTimeout(3000);

				System.out.println("11KV Outage Closed Successfully");
				break;
			}
		}

		if(!outageFound) {
			System.out.println("No MADHUSUDAN 11KV Outage Found");
		}

	} catch(Exception e) {

		System.out.println("11KV Cleanup Failed");
		System.out.println("Reason : " + e.getMessage());
	}

	System.out.println("========== 11KV CLEANUP COMPLETED ==========");
	System.out.println();
}
public void closeExistingDtOutage() {

	System.out.println();
	System.out.println("========== CHECKING EXISTING DT OUTAGE ==========");

	try {

		page.locator("#usericon").click();
		page.waitForTimeout(2000);
		page.locator("#btnbak").click();
		page.waitForTimeout(5000);

		Locator projectRole = page.locator("text=CCC_CCR_6").last();
		projectRole.scrollIntoViewIfNeeded();
		projectRole.click();

		page.locator("#ctrl139254").click();

		Locator dtButton = page.locator("[id='btn_132959_3_DT Fault']");
		String count = dtButton.innerText().split("\\n")[0].trim();

		if(count.equals("0")) {
			System.out.println("No DT Outage Present");
			System.out.println("========== DT CLEANUP COMPLETED ==========");
			System.out.println();
			return;
		}

		dtButton.click();

		Locator rows = page.locator("tr.jqgrow");
		rows.first().waitFor();

		boolean outageFound = false;

		for(int i=0;i<rows.count();i++) {

			Locator row = rows.nth(i);
			Locator cells = row.locator("td:not([style*='display:none'])");

			String dtName = cells.nth(9).innerText().trim();

			if(dtName.contains("99I7K")) {

				outageFound = true;

				System.out.println("Existing DT Outage Found : " + dtName);

				row.locator("input[value='Fault Analysis']").click();

				page.waitForTimeout(3000);

				if(page.locator("#modalIframe").count()==0 || !page.locator("#modalIframe").isVisible()) {
					System.out.println("Fault Analysis Popup Not Opened");
					break;
				}

				FrameLocator popup = page.frameLocator("#modalIframe");

				popup.locator("#ctrl135672").selectOption("Close*");
				popup.locator("#ctrl145811").selectOption("Transformer");
				popup.locator("#ctrl133854").click();

				page.waitForTimeout(3000);

				System.out.println("DT Outage Closed Successfully");
				break;
			}
		}

		if(!outageFound) {
			System.out.println("No 99I7K DT Outage Found");
		}

	} catch(Exception e) {

		System.out.println("DT Cleanup Failed");
		System.out.println("Reason : " + e.getMessage());
	}

	System.out.println("========== DT CLEANUP COMPLETED ==========");
	System.out.println();
}
public void closeExistingLtOutage() {

	System.out.println();
	System.out.println("========== CHECKING EXISTING LT OUTAGE ==========");

	try {

		page.locator("#ctrl139254").click();

		Locator ltButton = page.locator("[id='btn_132959_4_LT Fault']");
		String count = ltButton.innerText().split("\\n")[0].trim();

		if(count.equals("0")) {
			System.out.println("No LT Outage Present");
			System.out.println("========== LT CLEANUP COMPLETED ==========");
			System.out.println();
			return;
		}

		ltButton.click();

		Locator rows = page.locator("tr.jqgrow");
		rows.first().waitFor();

		boolean outageFound = false;

		for(int i=0;i<rows.count();i++) {

			Locator row = rows.nth(i);
			Locator cells = row.locator("td:not([style*='display:none'])");

			String feeder = cells.nth(0).innerText().trim();

			if(feeder.contains("MADHUSUDAN")) {

				outageFound = true;

				System.out.println("Existing LT Outage Found : " + feeder);

				row.locator("input[value='Fault Analysis']").click();

				page.waitForTimeout(3000);

				if(page.locator("#modalIframe").count()==0 || !page.locator("#modalIframe").isVisible()) {
					System.out.println("Fault Analysis Popup Not Opened");
					break;
				}

				FrameLocator popup = page.frameLocator("#modalIframe");

				popup.locator("#ctrl135672").selectOption("Close*");
				popup.locator("#ctrl145811").selectOption("Transformer");
				popup.locator("#ctrl133854").click();

				page.waitForTimeout(3000);

				System.out.println("LT Outage Closed Successfully");
				break;
			}
		}

		if(!outageFound) {
			System.out.println("No MADHUSUDAN LT Outage Found");
		}

	} catch(Exception e) {

		System.out.println("LT Cleanup Failed");
		System.out.println("Reason : " + e.getMessage());
	}

	System.out.println("========== LT CLEANUP COMPLETED ==========");
	System.out.println();
}
}
