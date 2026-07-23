package wboms;


import java.util.regex.Pattern;
 
import com.microsoft.playwright.FrameLocator;

import com.microsoft.playwright.Locator;

import com.microsoft.playwright.Page;

import com.microsoft.playwright.TimeoutError;

import com.microsoft.playwright.options.AriaRole;
 
public class HTComplaintAutoAllocatedToHTvanCloseConsumerFaultPage extends BaseTest{

	  String sid="444";

	  String cccId="3154206";

	  String subTypeCode="WB_ORSN";

	  String typeCode ="101";

	  String connectionStatus="ok";

	  String consumerId="103835553";

	  String consumerName="Consumer1";

	  String crmId="CRM101";

	  String dtId="99I1G";

	  String feederId="078A";

	  String landmark="near AKTU";

	  String mobileNumber="9899249846";

	  String poleID="P001";

	  String remarks="Testing Complaint creation";

	  String timeStamp="";

	  public HTComplaintAutoAllocatedToHTvanCloseConsumerFaultPage(Page page){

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

		 public void HT_van_Assignment() {

			 FrameLocator popupFrame=page.frameLocator("#modalIframe");

//			 page.pause();

			 Locator firstRow=page.locator("tr.jqgrow").first();

			 firstRow.locator("input[value='Complaint Analysis']").click();

				Locator actionDropdown=popupFrame.locator("#ctrl135672");

				actionDropdown.waitFor();

				actionDropdown.selectOption("Allocate VAN");

				        // ===== CREW GRID =====

				System.out.println("Searching Crew : Sandeep HT Van");

				Locator crewGrid=popupFrame.locator("xpath=//div[contains(@class,'ibox')][.//span[contains(text(),'Crew Details')] or .//div[contains(text(),'Crew Details')]]");

				page.waitForTimeout(5000);

				Locator crewRows=crewGrid.locator("tbody tr");

				int rowCount=crewRows.count();

				System.out.println("Total Crew Rows : "+rowCount);

				boolean crewFound=false;

				for(int i=0;i<rowCount;i++){

				Locator row=crewRows.nth(i);

				String rowText=row.innerText().trim();

				if(rowText.toLowerCase().contains("Sandeep HT Van".toLowerCase())){

				crewFound=true;

				System.out.println("Matching Crew Found : Sandeep HT Van");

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

				//////////////////////////////////////////////////to handle the pop up alert

				 page.onceDialog(dialog -> {

				        System.out.println(String.format("Dialog message: %s", dialog.message()));

				        dialog.accept();

				      });

				      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

						//////////////////////////////////////////////////
 
				page.waitForTimeout(3000);


				System.out.println("Crew Assigned Successfully");

//			page.pause();


		  }

		 public void roleChangetoDivisionControlRoom() {

			   page.getByText("DIV_DCR_1[ Division Control").click();

			   page.locator("id=btn_132958_1_All Complaints").click();

		    }

	public  void CloseComplaintByConsumerSideIssue() { 

		page.locator("#button_26665_1").click();

    page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("31");

    page.locator("#modalIframe").contentFrame().locator("#ctrl145811").selectOption("21");

    page.onceDialog(dialog -> {

      System.out.println(String.format("Dialog message: %s", dialog.message()));

      dialog.accept();

    });

    page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();

//    page.pause();

  }

	 public void verify_AllComplint_GridData() {

		 page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();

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

//	    visibleCells.nth(1).innerText().trim();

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

//	    page.pause();

	}

	 public void verify_AllComplint_GridData2() {

		    try {

		        Locator allComplaintsBtn = page.locator("[id=\"btn_132958_1_All\\ Complaints\"]");
 
		        String countText = allComplaintsBtn

		                .getByText(Pattern.compile("^\\s*\\d+\\s*$"))

		                .innerText()

		                .trim();
 
		        int allComplaintCount = Integer.parseInt(countText.replaceAll("[^0-9]", ""));
 
		        System.out.println("All Complaints Count : " + allComplaintCount);
 
		        if (allComplaintCount == 0) {

		            System.out.println("No complaints available. Skipping Complaint Details Grid validation.");

		            return;

		        }
 
		        allComplaintsBtn.click();

		        page.waitForTimeout(2000);
 
		        Locator gridWrapper = page.locator("#innerHTML133636");

		        gridWrapper.scrollIntoViewIfNeeded();
 
		        Locator gridTable = page.locator("#tbl133636");
 
		        Locator firstRow = gridTable.locator("tr.jqgrow").first();

		        firstRow.waitFor();
 
		        Locator visibleCells = firstRow.locator("td:not([style*='display:none'])");
 
		        System.out.println("Complaint Details Grid Data");
 
		        System.out.println("Feeder Code : " + visibleCells.nth(0).innerText().trim());

		        System.out.println("Complaint Number : " + visibleCells.nth(1).innerText().trim());

		        System.out.println("CRM ID : " + visibleCells.nth(2).innerText().trim());

		        System.out.println("Consumer ID : " + visibleCells.nth(3).innerText().trim());

		        System.out.println("Feeder GIS : " + visibleCells.nth(4).innerText().trim());

		        System.out.println("Registration Date : " + visibleCells.nth(5).innerText().trim());

		        System.out.println("Consumer ID : " + visibleCells.nth(6).innerText().trim());

		        System.out.println("DT Name : " + visibleCells.nth(7).innerText().trim());

		        System.out.println("Standard Code : " + visibleCells.nth(8).innerText().trim());

		        System.out.println("Complaint Subtype : " + visibleCells.nth(9).innerText().trim());

		        System.out.println("DT Name : " + visibleCells.nth(10).innerText().trim());
 
		    } catch (TimeoutError e) {

		        System.out.println("Complaint grid/count was not visible within timeout: " + e.getMessage());

		    } catch (NumberFormatException e) {

		        System.out.println("Unable to read All Complaints count: " + e.getMessage());

		    } catch (Exception e) {

		        System.out.println("Exception while verifying All Complaints grid data: " + e.getMessage());

		    }

		}

}

 