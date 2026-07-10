package wboms;




import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import com.microsoft.playwright.options.SelectOption;
 
public class DT_OutageRolledUp_to_11KV_Outage_Page extends BaseTest{

	public DT_OutageRolledUp_to_11KV_Outage_Page(Page page ){

		this.page=page;

	}

	public void CreateDT_outage(String faulttype, String substation, String feeder, String DTname ){		

	System.out.println("-----DT OUTAGE CREATION STARTED-----");

	System.out.println();

	page.locator("#btncap139367").waitFor();	

	page.locator("#btncap139367").click(); 

		page.waitForSelector("#modalIframe");

		FrameLocator popupFrame=page.frameLocator("#modalIframe");

		popupFrame.locator("#ctrl135672").waitFor(

				new Locator.WaitForOptions().setTimeout(10000)  

				);

		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");

		popupFrame.locator("#ctrl137954").waitFor();

		popupFrame.locator("#ctrl137954").selectOption(faulttype);//fault  type

		popupFrame.locator("#ctrl137955").selectOption(substation);//substaion name

		page.waitForTimeout(3000);

	    popupFrame.locator("#ctrl137953").waitFor();

		popupFrame.locator("#ctrl137953").selectOption(feeder);// feedr name

		page.waitForTimeout(3000);

		popupFrame.locator("#ctrl137952").waitFor();

		popupFrame.locator("#ctrl137952").selectOption(DTname);//DT Name

	    popupFrame.locator("#ctrl133854").click();

		page.waitForTimeout(3000);

		page.onceDialog(dialog -> {

	        System.out.println(String.format("Dialog message: %s", dialog.message()));

	        dialog.accept();

	      });

	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//	   page.pause();

		System.out.println("-----DT1 OUTAGE CREATED SUCCESSFULLY-----");

		}

	public void loginWithCCCRole() {

		page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

	}

	public void loginWithDivisionControlRoomRole() {

		 page.getByText("DIV_DCR_2[ Division Control").click();

	}

	public void readDT_FaultGridData() {

		page.waitForTimeout(2000);

		System.out.println("DT FAULT GRID DATA");

		 page.locator("div[id='btn_132959_3_DT Fault']").click();

//		page.locator("#ctrl139254").click();

		System.out.println(">>Opening DT Fault Grid");

//		page.locator("[id='btn_132959_3_DT Fault']").click();

		page.waitForTimeout(2000);

	Locator gridWrapper=page.locator("#innerHTML133635");

		gridWrapper.scrollIntoViewIfNeeded(); 

	    page.waitForTimeout(3000);

		page.locator("tr.jqgrow").first().waitFor();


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

//		page.pause();

		}

	public void read11KV_FaultGridData() {

		page.waitForTimeout(2000);

		System.out.println("11kv FAULT GRID DATA");

		page.locator("div[id='btn_132959_3_DT Fault']").click();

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

//		page.pause();

	}

public void Create11kv_outage() {

	System.out.println("-----11kv OUTAGE CREATION STARTED-----");

     page.locator("#usericon").click();

     page.locator("#btnbak").click();

     page.locator("#divinnerDiv15").click();

     page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Fault")).click();

     page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");

     page.locator("#modalIframe").contentFrame().locator("#div133854").click();

     page.locator("#modalIframe").contentFrame().locator("#ctrl137954").selectOption("2");

     page.locator("#modalIframe").contentFrame().locator("#ctrl137955").selectOption("1");

     page.locator("#modalIframe").contentFrame().locator("#ctrl137953").selectOption("078_999999993270781752037730E3");

     page.onceDialog(dialog -> {

       System.out.println(String.format("Dialog message: %s", dialog.message()));

       dialog.accept();

     });

     page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

}

public void roleChangetoCCC() {

	  page.locator(".dropdown-toggle").first().click();

      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("   Back To Project List")).click();

      page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

//      page.pause();

}

public void roleChangetoDivisionControlRoom() {

    page.locator("#usericon").click();

    page.locator("#btnbak").click();

    page.locator("#divinnerDiv15").click();

}

public void DT1_outageRolledUp_to_11KVOuatage() {

    page.locator("#liDetails").getByRole(AriaRole.LINK).click();

    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("   Back To Project List")).click();

    page.getByText("CCC_CCR_6[ CCC Control Room ]").click();

    page.getByText("10DT Fault").click();

    page.locator("#button_26648_1").click();

    page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("25");

    page.onceDialog(dialog -> {

      System.out.println(String.format("Dialog message: %s", dialog.message()));

      dialog.dismiss();

    });

    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

}

public void DT1_RolledUpto_11KVoutage() {

	 page.locator("[id='btn_132959_3_DT Fault']").click();

     page.locator("#button_26648_1").click();

     page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("25");

     page.onceDialog(dialog -> {

       System.out.println(String.format("Dialog message: %s", dialog.message()));

       dialog.accept();

     });

     page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

}

public void DT2_RolledUpto_11KV_outage() {

	page.locator("[id='btn_132959_3_DT Fault']").click();

	page.locator("#button_26648_2").click();

	page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("25");

	page.onceDialog(dialog -> {

		System.out.println(String.format("Dialog message: %s", dialog.message()));

		dialog.accept();

	});

	page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

}
 
}

 