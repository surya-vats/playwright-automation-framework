
package microserviceautomation;

import com.microsoft.playwright.Page;

import java.security.PrivateKey;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;

public class LoadChangePage {

    private Page page;

    // Locators
    private Locator project;
    private Locator helpDesk;
    private Locator requestType;
    private Locator mobile;
    private Locator account;
    private Locator searchBtn1;
    private Locator searchBtn2;
    private Locator searchBtn3;
    private Locator fillForm;
    private Locator alternateMobile;
    private Locator reasonForLoadChange;
    private Locator currentLoad;
    private Locator saveBtn;
    private Locator twainPopupClose;
    private Locator clpsBar;
    private Locator checkStatus;
    private Locator applicationNumberField;
    private Locator statusSearchBtn;
    private Locator userIcon;
    private Locator backToProjectList;
    private Locator actionOnService;
    private Locator actionGridSearch;
    private Locator meterChangeRequired;
    private Locator augmentationRequired;
    private Locator remarks;
    private Locator finalSaveBtn;
    private Locator applicationNumberSearch;
    private Locator searchBtn;

    private String complaintNumber;
 
    
  
    private String requestValue = "Load Change";
    private String mobileNumber = "9889451451";
    private String accountNumber = "5045101000";
    private String alternateMobileNumber = "9812141092";
    private String reasonValue = "ok";
    private String currentLoadValue = "4";
    private String projectLoginRole;

 
    public LoadChangePage (Page page) {

        this.page = page;
        project =  page.locator("#divcfoot336");
         helpDesk = page.locator("text=HELPDESK");
        requestType = page.locator("#ctrl126880");
        mobile = page.locator("#ctrl130315");
        account = page.locator("#ctrl127515");
        searchBtn1 = page.locator("#ctrl130316");
        searchBtn2 = page.locator("#ctrl127511");
        searchBtn3 = page.locator("#button_24981_1");
        fillForm = page.locator("#ctrl126896");
        alternateMobile = page.locator("#ctrl129643");
        reasonForLoadChange = page.locator("#ctrl126676");
        currentLoad = page.locator("#ctrl126672");
        saveBtn = page.locator("#ctrl126673");
        twainPopupClose = page.locator(".dynamsoft-dialog-close");
        clpsBar = page.locator("#clpsBar");
        checkStatus = page.locator("#a12347");
        applicationNumberField = page.locator("#ctrl130253");
        statusSearchBtn = page.locator("#ctrl130252");
        userIcon = page.locator("#usericon");
        backToProjectList = page.locator("#btnbak");
        actionOnService = page.locator("#a12312");
        actionGridSearch = page.locator("input[type='search']");
        meterChangeRequired = page.locator("#ctrl129480");
        augmentationRequired = page.locator("#ctrl129481");
        remarks = page.locator("#ctrl128727");
        finalSaveBtn =  page.locator("#ctrl128728");
        applicationNumberSearch =  page.locator("#ctrl130253");
        searchBtn =  page.locator("#ctrl130252");
    }
    
    public void performLoadChangeFlow() {
    	
    	 openProject();
    	 openHelpDesk();
         searchCustomer();
         handleFillFormPopups();
         handleTwainPopup();
         fillLoadChangeDetails();
         handleSavePopups();
         handleTwainPopup();
         checkComplaintStatusFromHelpDeskRole();
         checkComplaintRoute();
         loginWithComplaintRoutedRole();
         openActionOnServiceAndClickView();
         openLatestComplaintDetails();
         fillComplaintDetails();
         completeComplaintAndVerifyClosedStatus();
         
    }
 
    	
    
    
    
    
    
    
    
    
    private void openProject() {
    	System.out.println("Opening Project Kesko...");
  	  System.out.println();
    	    project.waitFor();
    	    project.click();
    	    page.waitForTimeout(3000);
    	}

     
      
    	private void openHelpDesk() {
    		System.out.println("========== HELPDESK ==========");
    	    helpDesk.scrollIntoViewIfNeeded();
    	    helpDesk.click();
    	    page.waitForLoadState();
    	}

    	private void searchCustomer() {
    	    requestType.selectOption(requestValue);

    	    mobile.type(mobileNumber);
    	    searchBtn1.click();
         //   account.type(accountNumber);
            account.fill(accountNumber);
            page.waitForTimeout(2000);
            searchBtn2.click();
            searchBtn3.click();
    	}
    	  private void handleFillFormPopups() {
    		  System.out.println("Handling Fill Form Popup...");
    	        page.onceDialog(dialog -> {
                System.out.println( "Fill Popup : "  + dialog.message());
               dialog.accept();
                 });
              fillForm.click();
               page.waitForTimeout(5000);   }
    	  
    	  private void handleTwainPopup() {
    		    System.out.println("Handling Twain popup screen...");
    		    twainPopupClose.waitFor();
    		    twainPopupClose.click();
    		    page.waitForTimeout(2000);
    		}
    	  
    	  private void fillLoadChangeDetails() {
    		    System.out.println("Filling Load Change Details...");
    		    alternateMobile.type(alternateMobileNumber);
    		    reasonForLoadChange.type(reasonValue);
    		    currentLoad.type(currentLoadValue);
    		    page.waitForTimeout(2000);
    		}
    	  
    	  private void handleSavePopups() {
    		    System.out.println("Handling Save Popups...");
    		    final int[] popupCount = {0};
    		    page.onDialog(dialog -> {
    		        popupCount[0]++;
    		        String popupText = dialog.message();
    		        System.out.println("SAVE POPUP " + popupCount[0] + " : " + popupText);
    		        if (popupCount[0] == 2) {
    		            if (popupText.contains("KSLC")) {
    		                int index = popupText.indexOf("KSLC");
    		                complaintNumber = popupText.substring(index).replaceAll("[^A-Z0-9]", "").trim();
    		                System.out.println("Complaint Number : " + complaintNumber);
    		            }
    		        }
    		        dialog.accept();
    		    });
    		    saveBtn.scrollIntoViewIfNeeded();
    		    page.waitForTimeout(2000);
    		    saveBtn.click();
    		    page.waitForTimeout(4000);
    		}
    	 
    	  
    	  private void checkComplaintStatusFromHelpDeskRole() {
    		    System.out.println("Checking Complaint Status from Help Desk Role...");
    		    clpsBar.click();
    		    page.waitForTimeout(3000);
    		    checkStatus.click();
    		    page.waitForTimeout(4000);
    		    System.out.println("Entering Complaint Number : " + complaintNumber);
    		    applicationNumberField.fill(complaintNumber);
    		    page.waitForTimeout(2000);
    		    statusSearchBtn.click();
    		    page.waitForTimeout(2000);
    		    System.out.println();
    		}
    	  
    	  private void checkComplaintRoute() {
    		  System.out.println("========== ROUTING ==========");
    		    
    		    String fullPageText = page.textContent("body");
    		     projectLoginRole = "";
    		    Pattern pattern = Pattern.compile("[A-Z]{2}_[A-Z]{2}_\\d+");
    		    Matcher matcher = pattern.matcher(fullPageText);
    		    if (matcher.find()) {
    		        projectLoginRole = matcher.group();
    		    }
    		    System.out.println("Project Login Role : " + projectLoginRole);
    		    if (!projectLoginRole.isEmpty()) {
    		        System.out.println("Complaint Successfully Routed To " + projectLoginRole);
    		        
    		    } else {
    		        System.out.println("Complaint NOT Routed");
    		    }
    		}
    	  
    	  private void loginWithComplaintRoutedRole() {
    		 
    		    userIcon.click();
    		    page.waitForTimeout(2000);
    		    backToProjectList.click();
    		    page.waitForTimeout(5000);
    		    page.locator("text=" + projectLoginRole).click();
    		    page.waitForTimeout(3000);
    		    System.out.println("Logged In With Role : " + projectLoginRole);
    		}
    	  
    	  private void openActionOnServiceAndClickView() {
    		  System.out.println("Opening Action On Service By Role : " + projectLoginRole);
    		    clpsBar.click();
    		    actionOnService.click();
    		    page.waitForTimeout(5000);
    		    System.out.println("Finding Request Type : " + requestValue);
    		    Locator row = page.locator("table tbody tr").filter(new Locator.FilterOptions().setHasText(requestValue)).first();
    		    row.scrollIntoViewIfNeeded();
    		    page.waitForTimeout(2000);
    		    System.out.println("Clicking VIEW Button For : " + requestValue);
    		    row.locator("text=View").click();
    		    page.waitForTimeout(4000);
    		}
    	  
    	  private void openLatestComplaintDetails() {
    		  System.out.println("Opening Latest Complaint Details By Role : " + projectLoginRole);
    		    page.waitForTimeout(5000);
    		 
    		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
    		    page.waitForTimeout(3000);
    		    Locator lastRow = page.locator("table tbody tr").last();
    		    String latestApplicationNumber = lastRow.locator("td").nth(0).textContent().trim();
    		    System.out.println("Latest Application Number : " + latestApplicationNumber);
    		    Locator detailsButton = lastRow.locator("text=Details");
    		    detailsButton.scrollIntoViewIfNeeded();
    		    page.waitForTimeout(2000);
    		
    		    detailsButton.click();
    		    page.waitForTimeout(4000);
    		}
    	  
    	  public void fillComplaintDetails() {
    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
    		  page.mouse().wheel(0,3000);
    		  page.waitForTimeout(4000);
    	
    		  System.out.println("Selecting Meter Change Required : No");
    		  meterChangeRequired.selectOption("No");
    		  page.waitForTimeout(2000);
    		  System.out.println("Selecting Augmentation Required : No");
    		  augmentationRequired.selectOption("No");
    		  page.waitForTimeout(2000);
    		  System.out.println("Entering Remarks");
    		  remarks.fill("ok");
    		  page.waitForTimeout(2000);
    		  }
    	  
    	  private void completeComplaintAndVerifyClosedStatus() {
    		  System.out.println("Check  complaint detail by : " + projectLoginRole);
    		 
    		    finalSaveBtn.scrollIntoViewIfNeeded();
    		    page.waitForTimeout(2000);
    		    finalSaveBtn.click();
    		    page.waitForTimeout(8000);
    		    System.out.println("Opening Check Status by : " + projectLoginRole);
    		    checkStatus.click();
    		    page.waitForLoadState();
    		    page.waitForTimeout(5000);
    		    System.out.println("Searching Application Number : " + complaintNumber);
    		    applicationNumberSearch.fill(complaintNumber);
    		    page.waitForTimeout(2000);
    		    System.out.println("Clicking Search Button");
    		    searchBtn.click();
    		    page.waitForTimeout(5000);
    		
    		    page.evaluate("window.scrollTo(document.body.scrollWidth,0)");
    		    page.waitForTimeout(3000);
    		    Locator status=page.locator("td").filter(new Locator.FilterOptions().setHasText("CLOSED")).first();
    		   

    		    String actualStatus=status.textContent().trim();
    		    System.out.println("Final Complaint Status : "+actualStatus);
    		    System.out.println();
    		    
    		}
      
    }

