package microserviceautomation;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.security.PrivateKey;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;

public class Transferofconnectionpage extends BaseTest {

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
    private Locator transferTO;
    private Locator transferReasonField;
    private Locator changeOfTenancyDropdown;
    private Locator remarks;
     private Locator saveBtn;
    private Locator twainPopupClose;
    
    private Locator clpsBar;
    private Locator checkStatus;
    private Locator applicationNumberField;
    private Locator statusSearchBtn;
    private Locator remarks2;
    private Locator forwardedToDropdown;
    private Locator SaveBtn2;
    
    
    private Locator userIcon;
    private Locator backToProjectList;
    private Locator AE_AE_1;
    private Locator checkStatus2;
 
    
    
    private Locator actionOnService;
    private Locator actionGridSearch;
    private Locator inspectionStatusDropdown;
    private Locator actionDropdownJE;
    private Locator forwardedToDropdownJE;
    private Locator saveBtnJE;
    
    
    public Locator aeRemarksField;
    public Locator aeSaveBtn;
    
 
  
    
   
  

    private String complaintNumber;
 
    
 
    private String requestValue = "Transfer of Conenction";
    private String mobileNumber = "9854114515";
    private String accountNumber = "4404101000";
    private String alternateMobileNumber = "9812141092";
    private String transferTo = "brother";
    private String transferReasonValue = "Not working in this location";
    private String tenancyChangeValue = "New Owner";
   
    private String projectLoginRole;
  

 
    public Transferofconnectionpage (Page page) {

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
        alternateMobile = page.locator("#ctrl128837");
        transferTO = page.locator("#ctrl126705");
        transferReasonField = page.locator("#ctrl126704");
        changeOfTenancyDropdown = page.locator("#ctrl128105");
        remarks = page.locator("#ctrl128077");
        saveBtn = page.locator("#ctrl126725");
        twainPopupClose = page.locator(".dynamsoft-dialog-close");
         clpsBar = page.locator("#clpsBar");
        checkStatus = page.locator("#a12347");
        applicationNumberField = page.locator("#ctrl130253");
        statusSearchBtn = page.locator("#ctrl130252");
        
       
        userIcon = page.locator("#usericon");
        backToProjectList = page.locator("#btnbak");
        actionOnService = page.locator("#a12312");
        actionGridSearch = page.locator("input[type='search']");
        remarks2 = page.locator("#ctrl128091");
        forwardedToDropdown = page.locator("#ctrl128090");
        SaveBtn2 =  page.locator("#ctrl128089");
        
        
        AE_AE_1 =  page.locator("a:has-text('AE_AE_1[ AE DISTRIBUTION ]')").first();
        checkStatus2 = page.locator("a[title='Check Status ']");
        
        inspectionStatusDropdown=page.locator("#ctrl128210");
        actionDropdownJE=page.locator("#ctrl128209");
        forwardedToDropdownJE=page.locator("#ctrl128160");
        saveBtnJE=page.locator("#ctrl128101");
        
        aeRemarksField=page.locator("#ctrl128174");
        aeSaveBtn=page.locator("#ctrl128173");
    
    }
    
    public void performTransferConnectionFlow() {
    	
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
         handleFillFormPopups2();
         checkStatusByAE_AE_1AE_ROW() ;
         checkComplaintRoutebyJE_JE();
         loginJE_JE_Role();
         openLatestComplaintDetails();
         selectInspectionStatusAndSave();
         checkStatusByJE();
         checkComplaintRoutebyJE_JE();
         loginAE_AE_11();
         openLatestComplaintDetails();
         enterAERemarksAndSave();
         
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
    		System.out.println("Starting Complaint From HelpDesk...");
    		  requestType.selectOption("Transfer of Connection");
    	    page.waitForLoadState();
    	    mobile.type(mobileNumber);
    	    searchBtn1.click();
    	    page.waitForTimeout(5000); 
            account.type(accountNumber);
            page.waitForTimeout(5000); 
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
    		    System.out.println("Filling transfer of connection form  Details...");
    		    alternateMobile.type(alternateMobileNumber);
    		    transferTO.fill(transferTo);
                transferReasonField.type(transferReasonValue);
                changeOfTenancyDropdown.selectOption(tenancyChangeValue);
                saveBtn.scrollIntoViewIfNeeded();
                remarks.fill("ok");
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
    		            if (popupText.contains("KSCT")) {
    		                int index = popupText.indexOf("KSCT");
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
    		    System.out.println("Logged In With Role : " + projectLoginRole);
    		    page.waitForTimeout(3000);
    		}
    	  private void openActionOnServiceAndClickView() {
    	
    		    clpsBar.click();
    		    actionOnService.click();
    		    System.out.println("Opening Action On Service By Role : " + projectLoginRole);
    		    page.waitForLoadState();
    		    page.waitForTimeout(5000);
    		    System.out.println("Clicking VIEW Button...");
    		    page.getByRole(AriaRole.BUTTON,
    		    new Page.GetByRoleOptions().setName("View")).click();
    		    page.waitForTimeout(4000);
    		}
    	  private void openLatestComplaintDetails() {
    		   
    		    System.out.println("Opening  Complaint Details By Role : " + projectLoginRole);
  		    page.waitForTimeout(5000);
  		   
  		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
  		    page.waitForTimeout(3000);
  		    Locator lastRow = page.locator("table tbody tr").last();
  		    String latestApplicationNumber = lastRow.locator("td").nth(0).textContent().trim();
  		    System.out.println(" Application Number is : " + latestApplicationNumber);
  		    Locator detailsButton = lastRow.locator("text=Select");
  		    detailsButton.scrollIntoViewIfNeeded();
  		    page.waitForTimeout(2000);
  		    System.out.println("Clicking Details Button");
  		    detailsButton.click();
  		    page.waitForTimeout(4000);
  		}
    	  public void fillComplaintDetails() {
    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
    		  page.mouse().wheel(0,3000);
    		  page.waitForTimeout(4000);
    		
    		 
    		  remarks2.fill("ok");
    		  forwardedToDropdown.selectOption("JE COT/PD");
    		 
    		  }
    	  
    	  
    	  private void handleFillFormPopups2() {
    		  System.out.println("Handling Fill Form Popups 2...");
    		
    		  SaveBtn2.scrollIntoViewIfNeeded();
    		  page.waitForTimeout(4000);
    		  SaveBtn2.click();
    		  page.waitForTimeout(2000);
    		  
    		  }
    	    
    	    
    	    
    	  
    	    public void checkStatusByAE_AE_1AE_ROW() {
    	    	 System.out.println("Check Status by : " + projectLoginRole);
    	        page.waitForLoadState();
    	        userIcon.click();
    	        page.waitForTimeout(2000);
    	        backToProjectList.click();
    	        page.waitForTimeout(5000);
    	        AE_AE_1.scrollIntoViewIfNeeded();
    	        AE_AE_1.click();
    	        page.waitForTimeout(4000);
    	        clpsBar.click();
    	        page.waitForTimeout(2000);
    	        checkStatus2.click();
    	        page.waitForTimeout(4000);
    		    System.out.println("Entering Complaint Number : " + complaintNumber);
    		    applicationNumberField.fill(complaintNumber);
    		    page.waitForTimeout(2000);
    		    statusSearchBtn.click();
    		    page.waitForTimeout(2000);
    		    System.out.println();
    	    }
    	    
    	    private void checkComplaintRoutebyJE_JE() {
    	    	 System.out.println();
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
    	  
    	  private void loginJE_JE_Role() {
    		    System.out.println("Logged In With Role : " + projectLoginRole);
    		    userIcon.click();
    		    page.waitForTimeout(2000);
    		    backToProjectList.click();
    		    page.waitForTimeout(5000);
    		    page.locator("text=" + projectLoginRole).click();
    		    page.waitForTimeout(3000);
    		    clpsBar.click();
    		    actionOnService.click();
    		    Locator jeCotRow=page.locator("table tbody tr")
    		    		.filter(new Locator.FilterOptions()
    		    		.setHasText("JE COT"));

    		    		jeCotRow.getByRole(AriaRole.BUTTON,
    		    		new Locator.GetByRoleOptions().setName("View")).click();
    		}
    	  
    	  private void selectInspectionStatusAndSave() {
    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
    		  page.mouse().wheel(0,1000);
    		  page.waitForTimeout(3000);
    		  System.out.println("Selecting Inspection Status : Document OK");
    		  inspectionStatusDropdown.selectOption("Document ok");
    		  System.out.println("Selecting Action : Approve");
    		  actionDropdownJE.selectOption("Approve");
    		  page.waitForTimeout(4000);
            
    		  forwardedToDropdownJE.selectOption("AE");
    		  page.waitForTimeout(1000);
    		
    		  System.out.println("Clicking Save Button");
    		  saveBtnJE.click();
    		  page.waitForTimeout(4000);
    		  }
    	  private void checkStatusByJE() {
    		  System.out.println("Check Status by  " + projectLoginRole);
    		  checkStatus2.click();
    		  page.waitForTimeout(4000);
    		  System.out.println("Entering Complaint Number : " + complaintNumber);
    		  applicationNumberField.fill(complaintNumber);
    		  page.waitForTimeout(2000);
    		  statusSearchBtn.click();
    		  page.waitForTimeout(2000);
    		
    		  
    		  }
    	  
    	  
    	  private void loginAE_AE_11() {
    		    System.out.println("Logged In With Role : " + projectLoginRole);
    		    userIcon.click();
    		    page.waitForTimeout(2000);
    		    backToProjectList.click();
    		    page.waitForTimeout(5000);
    		    page.locator("text=" + projectLoginRole).click();
    		    page.waitForTimeout(3000);
    		    clpsBar.click();
    		    actionOnService.click();
    		    Locator aeCotRow=page.locator("table tbody tr")
    		    		.filter(new Locator.FilterOptions()
    		    		.setHasText("AE/EE COT"));

    		    		aeCotRow.getByRole(AriaRole.BUTTON,
    		    		new Locator.GetByRoleOptions().setName("View")).click();}
    	  
    	  private void enterAERemarksAndSave() {
    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
    		  page.mouse().wheel(0,1000);
    		  page.waitForTimeout(3000);
    		  System.out.println("Entering AE Remarks : ok");
    		  aeRemarksField.fill("ok");
    		  page.waitForTimeout(2000);
    		  System.out.println("Clicking Save Button");
    		  aeSaveBtn.click();
    		  page.waitForTimeout(4000);
    		    System.out.println("chechk Final  status by  : " + projectLoginRole);
    		  
    		  checkStatus2.click();
    		  page.waitForTimeout(4000);
    		  System.out.println("Entering Complaint Number : " + complaintNumber);
    		  applicationNumberField.fill(complaintNumber);
    		  page.waitForTimeout(2000);
    		  statusSearchBtn.click();
    		  page.waitForTimeout(2000);
    		  page.waitForTimeout(5000);
  		    
  		    page.evaluate("window.scrollTo(document.body.scrollWidth,0)");
  		    page.waitForTimeout(3000);
  		    Locator status=page.locator("td").filter(new Locator.FilterOptions().setHasText("CLOSED")).first();
  		   

  		    String actualStatus=status.textContent().trim();
  		    System.out.println("Final Complaint Status : "+actualStatus);
  		  System.out.println();
    		  }}
    	    
    	   
      
    

