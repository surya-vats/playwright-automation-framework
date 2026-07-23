package wboms;



import com.microsoft.playwright.FrameLocator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
public class outageCreation11kvByDivisionControlRoomPage  extends BaseTest{

	public outageCreation11kvByDivisionControlRoomPage(Page page){

		this.page=page;

	}

	public void outageCreation11kv() throws InterruptedException {

		page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

//		page.pause();

//		 page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

		page.locator("id=divinnerDiv15").click();
 
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Fault")).click();


		 page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137954").selectOption("2");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137955").selectOption("1");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl137953").selectOption("078_999999993270781752037730E3");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	      page.reload();

	      page.locator("#btncap139254").click();//refresh button

	      page.locator("#btncap139254").click();//refresh button

	      page.locator("id=btn_132959_2_11KV Fault").click();

Thread.sleep(1000);

	      assertThat(page.locator("#ctrl26642_1")).containsText("DAMHATI 11 KV");

//	      page.pause();

//	      page.locator("#btn_132959_2_11KV Fault").click();

	      verify_11KVFaultGridData();

	      FaultClose_11kv();

//	      page.pause();

	}

	public void verify_11KVFaultGridData() {

		page.waitForTimeout(2000);

		 page.locator("div[id='btn_132959_2_11KV Fault']").click();//clicking on 11kv fault

//		page.locator("#ctrl139254").click();

		System.out.println(">>Opening 11 kv Fault Grid");

//		page.locator("[id='btn_132959_3_DT Fault']").click();

		page.waitForTimeout(2000);

	Locator gridWrapper=page.locator("#innerHTML133635");

		gridWrapper.scrollIntoViewIfNeeded();

	    page.waitForTimeout(3000);

		page.locator("tr.jqgrow").first().waitFor();

		System.out.println("DT FAULT GRID DATA");

		Locator firstRow=page.locator("tr.jqgrow").first();

		Locator visibleCells=firstRow.locator("td:not([style*='display:none'])");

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

	public void FaultClose_11kv() {

		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Fault Analysis")).first().click();

	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("4");

	      page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("6");

	      page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

	}

}

 