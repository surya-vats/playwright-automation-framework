package wboms;



import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
public class complaintMappingWith11KV_fault_withExistingFaultFeature_page extends BaseTest{

	 String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="156168281";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I9G";

	  String feederId="0783";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

		public complaintMappingWith11KV_fault_withExistingFaultFeature_page(Page page){

			this.page=page;

		}

		public void createComplaintAPI() throws InterruptedException {

			System.out.println("testing.........");

//			createComplaint();

			pushComplaintData(sid, 

	                cccId, 

	                subTypeCode, 

	                typeCode, 

	                connectionStatus, 

	                consumerId, 

	                consumerName, 

	                crmId, 

	                dtId, 

	                feederId, 

	                landmark, 

	                mobileNumber, 

	                poleID, 

	                remarks, 

	                timeStamp);
 
		}

		public String  verify_AllComplint_HTGridData() {

			page.locator("div[id='btn_132958_1_All Complaints']").click();
 
		    page.waitForTimeout(2000);
 
		    Locator gridWrapper = page.locator("#innerHTML133636");

		    gridWrapper.scrollIntoViewIfNeeded();
 
		    Locator gridTable = page.locator("#tbl133636");
 
		    // Wait for complaint grid rows

		    Locator firstRow = gridTable.locator("tr.jqgrow").first();

		    firstRow.waitFor();
 
		    Locator visibleCells = firstRow.locator("td:not([style*='display:none'])");
 
		    System.out.println("Complaint Details Grid Data");
 
		    System.out.println("Feeder Code : " + visibleCells.nth(0).innerText().trim());

		    System.out.println("Complanit Number : " + visibleCells.nth(1).innerText().trim());

		    System.out.println("CRM ID : " + visibleCells.nth(2).innerText().trim());

		    System.out.println("Consumer ID : " + visibleCells.nth(3).innerText().trim());

		    System.out.println("Feeder GIS : " + visibleCells.nth(4).innerText().trim());

		    System.out.println("Registration Date : " + visibleCells.nth(5).innerText().trim());

		    System.out.println("Consumer ID : " + visibleCells.nth(6).innerText().trim());

		    System.out.println("DT Name : " + visibleCells.nth(7).innerText().trim());

		    System.out.println("Standard Code :" + visibleCells.nth(8).innerText().trim());

		    System.out.println("Complaint Subtype : " + visibleCells.nth(9).innerText().trim());

		    System.out.println("DT Name: " + visibleCells.nth(10).innerText().trim());

return visibleCells.nth(1).innerText().trim();

		}

		public void  create11kvfault() {

			 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Fault")).click();

		      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");

		      page.locator("#modalIframe").contentFrame().locator("#ctrl137954").selectOption("2");

		      page.locator("#modalIframe").contentFrame().locator("#ctrl137955").selectOption("1");

		      page.locator("#modalIframe").contentFrame().locator("#ctrl137953").selectOption("078_999999999400781752037730E3");

		      page.onceDialog(dialog -> {

		        System.out.println(String.format("Dialog message: %s", dialog.message()));

		        dialog.accept();

		      });

		      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

		}

		public void verify_11KVFaultGridData() {

			page.waitForTimeout(2000);

			 page.locator("div[id='btn_132959_2_11KV Fault']").click();

//			page.locator("#ctrl139254").click();

			System.out.println(">>Opening 11 kv Fault Grid");

//			page.locator("[id='btn_132959_3_DT Fault']").click();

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

		public void mapSingleComplaintWithExistingFault() {

			page.locator("div[id='btn_132958_1_All Complaints']").click();

		      page.locator("#button_26665_1").click();

		      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("5");


		      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Select")).click();

		      page.locator("#modalIframe").contentFrame().locator("#ctrl147486").check();

		      page.onceDialog(dialog -> {

		        System.out.println(String.format("Dialog message: %s", dialog.message()));

		        dialog.accept();

		      });


		      FrameLocator popupFrame=page.frameLocator("#modalIframe");

		      popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded(); 

		      popupFrame.locator("#ctrl133854").click();//save btn click

		}

		 public void roleChangetoDivisionControlRoom() {

			 page.locator("#usericon").click();

		     page.locator("#btnbak").click();

			   page.getByText("DIV_DCR_1[ Division Control").click();

		        page.locator("[id='btn_132959_2_11KV Fault']").click();

		    }
 
}

 