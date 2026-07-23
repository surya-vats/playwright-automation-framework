package wboms;





import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
 
import com.microsoft.playwright.FrameLocator;
 
public class CCC_maunuallyRestorationByClose_MDM_events_Page extends BaseTest {

	public CCC_maunuallyRestorationByClose_MDM_events_Page(Page page) {

		this.page = page;

	}
 
	public void mdmFeederDown() throws InterruptedException {

		System.out.println("CONSOLE: login with division role");
 
		roleChangetoDivisionControlRoom();

		System.out.println("CONSOLE: reading 11kv fault grid data");
 
		read11KV_FaultGridData();
 
		System.out.println("CONSOLE: mdm feeder down");

		create11KVFaultByMDM_FeederDown();
 
		System.out.println("CONSOLE: login to wboms");

		loginToWB();
 
		System.out.println("CONSOLE: reading 11kv fault grid data");

		read11KV_FaultGridData();

		assertThat(page.locator("[id=\"btn_132959_2_11KV\\ Fault\"]")).containsText("1");
 
		close11kvFault();

//		page.pause();
 
	}
 
	public void roleChangetoDivisionControlRoom() {

		page.getByText("DIV_DCR_1[ Division Control").click();

		page.locator("[id='btn_132959_2_11KV Fault']").click();
 
	}
 
	public void read11KV_FaultGridData() {

		try {

			page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");
 
			page.getByText("11KV Fault").click();
 
			Locator faultCount = page.locator("[id=\"btn_132959_2_11KV\\ Fault\"]");
 
			String text = faultCount.innerText().trim();

			System.out.println("text : " + text);
 
			// Extract first number from text like: "0\n11KV Fault"

			String countText = text.replaceAll("[^0-9].*", "").trim();
 
			int count = countText.isEmpty() ? 0 : Integer.parseInt(countText);
 
			if (count != 0) {

				System.out.println("Count is non-zero: " + count);
 
				page.waitForTimeout(2000);

				System.out.println("11kv FAULT GRID DATA....................................................");
 
				page.locator("div[id='btn_132959_2_11KV Fault']").click();

				page.waitForTimeout(2000);
 
				Locator gridWrapper = page.locator("#innerHTML133635");

				gridWrapper.scrollIntoViewIfNeeded();

				page.waitForTimeout(3000);
 
				page.locator("tr.jqgrow").first().waitFor();

				System.out.println("DT FAULT GRID DATA");
 
				Locator firstRow = page.locator("tr.jqgrow").first();

				Locator visibleCells = firstRow.locator("td:not([style*='display:none'])");
 
				System.out.println("Area/Feeder : " + visibleCells.nth(0).innerText().trim());

				System.out.println("Fault ID : " + visibleCells.nth(1).innerText().trim());

				System.out.println("Fault Type : " + visibleCells.nth(2).innerText().trim());

				System.out.println("Faulty Equipment : " + visibleCells.nth(3).innerText().trim());

				System.out.println("Crew : " + visibleCells.nth(4).innerText().trim());

				System.out.println("Start Date : " + visibleCells.nth(5).innerText().trim());

				System.out.println("No Of Complaints : " + visibleCells.nth(6).innerText().trim());

				System.out.println("Impacted Consumer : " + visibleCells.nth(7).innerText().trim());

				System.out.println("Impacted DT : " + visibleCells.nth(8).innerText().trim());

				System.out.println("DT/Feeder Code : " + visibleCells.nth(9).innerText().trim());

				System.out.println("Backfeed : " + visibleCells.nth(10).innerText().trim());

				System.out.println("Restored Consumer : " + visibleCells.nth(11).innerText().trim());

				System.out.println("Fault Assign : " + visibleCells.nth(12).innerText().trim());
 
			} else {

				System.out.println("Count is zero, skipping further code.");

			}
 
		} catch (NumberFormatException e) {

			System.out.println("Unable to convert fault count to number: " + e.getMessage());
 
		} catch (Exception e) {

			System.out.println("Exception occurred while reading 11KV Fault grid data: " + e.getMessage());

			e.printStackTrace();

		}

	}
 
	public void create11KVFaultByMDM_FeederDown() throws InterruptedException {

		page.navigate("http://172.30.0.125:5000/MockServices");

		page.getByLabel("Select Service:").selectOption("FeederMDMEvent");

		page.locator("select[name=\"Outage_Status\"]").selectOption("down");

		page.locator("input[name=\"Feeder_Id\"]").fill("0");

		page.locator("input[name=\"Feeder_Id\"]").click();

		page.locator("input[name=\"Feeder_Id\"]").fill("0787");

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();

		// Pauses script execution for exactly 138,000 ms (2.3 minutes)

		System.out.println("waiting for 3 minutes");

////		      page.waitForTimeout(138000);

//		      page.setDefaultTimeout(150000); 

//		        // Sets the default timeout for page loads and navigations to 2.5 minutes

//		        page.setDefaultNavigationTimeout(150000);

		Thread.sleep(180000);
 
	}
 
	public void loginToWB() {

		page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");

//			page.getByLabel("Select Service:").selectOption("FeederMDMEvent");

//			page.locator("select[name=\"Outage_Status\"]").selectOption("down");

//			page.locator("input[name=\"Feeder_Id\"]").fill("0");

//			page.locator("input[name=\"Feeder_Id\"]").click();

//			page.locator("input[name=\"Feeder_Id\"]").fill("0787");

//			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Simulate Event")).click();
 
	}
 
	public void close11kvFault() {

		Locator faultCountLocator = page.locator("[id=\"btn_132959_2_11KV\\ Fault\"]");
 
		try {

			String text = faultCountLocator.innerText().trim();

			System.out.println("11KV Fault text: " + text);
 
			// Handles text like: "1\n11KV Fault"

			String countText = text.replaceAll("[^0-9].*", "").trim();

			int count = countText.isEmpty() ? 0 : Integer.parseInt(countText);
 
			if (count > 0) {

				System.out.println("11KV Fault count is greater than 0: " + count);
 
				page.getByText("11KV Fault").click();
 
				page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Fault Analysis")).click();
 
				page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("4");
 
				page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("12");
 
				page.onceDialog(dialog -> {

					System.out.println(String.format("Dialog message: %s", dialog.message()));

					dialog.dismiss();

				});
 
				page.locator("#modalIframe").contentFrame()

						.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();
 
			} else {

				System.out.println("11KV Fault count is 0. Skipping close fault.");

			}
 
		} catch (NumberFormatException e) {

			System.out.println("Unable to parse 11KV Fault count: " + e.getMessage());
 
		} catch (Exception e) {

			System.out.println("Error while handling 11KV close fault: " + e.getMessage());

			e.printStackTrace();

		}

	}
 
}


 