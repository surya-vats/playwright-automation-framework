package microserviceautomation;



import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.security.PrivateKey;
import java.util.jar.Attributes.Name;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Locator;

public class AttributeCorrectionPage extends BaseTest {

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
    
    private Locator  CorrectionType;
    private Locator remarks;
    private Locator saveBtn;
    private Locator twainPopupClose;
    
    private Locator clpsBar;
    private Locator checkStatus;
    private Locator applicationNumberField;
    private Locator statusSearchBtn;
    
    
    private Locator userIcon;
    private Locator backToProjectList;
 //   private Locator clpsBar;
    private Locator actionOnService;
    private Locator   actionGridSearch;
    private Locator remarks2;
    private Locator DocumentVerification;
    private Locator SaveBtn2;
    
  
    private Locator checkStatus2;

  
    
   
  

    private String complaintNumber;
 
    
 
    private String requestValue = "Attribute Correction";
    private String mobileNumber = "9854114515";
    private String accountNumber = "5045101000";
   
   private String projectLoginRole;
  

 
    public AttributeCorrectionPage (Page page) {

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
        
        CorrectionType = page.locator("#ctrl128629");
        remarks = page.locator("#ctrl128080");
        saveBtn = page.locator("#ctrl126662");
        twainPopupClose = page.locator(".dynamsoft-dialog-close");
        
        clpsBar = page.locator("#clpsBar");
        checkStatus = page.locator("#a12347");
        applicationNumberField = page.locator("#ctrl130253");
        statusSearchBtn = page.locator("#ctrl130252");
        
        
        
        
        
         userIcon = page.locator("#usericon");
          backToProjectList = page.locator("#btnbak");
        clpsBar = page.locator("#clpsBar");
        actionOnService = page.locator("#a12312");
        actionGridSearch = page.locator("input[type='search']");
        remarks2 = page.locator("#ctrl128251");
        DocumentVerification = page.locator("#ctrl128250");
        SaveBtn2 =  page.locator("#ctrl128252");
        
        checkStatus2 = page.locator("#a12347");
     
    
    }
    
    public void AttributeCorrectionFlow() {
    	
    	 openProject();
    	 openHelpDesk();
    	 initiateComplaintFromHelpDesk();
         handleFillFormPopups();
         handleTwainPopup();
         fillAndSubmitComplaintForm();
         handleSavePopups();
         handleTwainPopup();
         
         
         checkComplaintStatusFromHelpDeskRole();
         checkComplaintRoute();
         login_openActionOnServiceWithComplaintRoutedRoleandclickview();
         openLatestComplaintDetails();
         fillComplaintDetails();
          verifyComplaintClosedStatus();
        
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

    	private void initiateComplaintFromHelpDesk(){
    		System.out.println("Starting Complaint From HelpDesk...");
    		requestType.selectOption(requestValue);
    	 
    	    mobile.type(mobileNumber);
    	    searchBtn1.click();
    	    page.waitForTimeout(2000); 
            account.type(accountNumber);
            page.waitForTimeout(1000); 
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
    	  
    	  
    	  private void fillAndSubmitComplaintForm(){
    		   
    		  CorrectionType.selectOption("Name Correction");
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
    		            if (popupText.contains("KSAT")) {
    		                int index = popupText.indexOf("KSAT");
    		                complaintNumber = popupText.substring(index).replaceAll("[^A-Z0-9]", "").trim();
    		                System.out.println(" Complaint Number is : " + complaintNumber);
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
    		    System.out.println(" Entering Complaint Number : " + complaintNumber);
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
    	  
    	  private void login_openActionOnServiceWithComplaintRoutedRoleandclickview() {
    		  
    		    userIcon.click();
    		    page.waitForTimeout(2000);
    		    backToProjectList.click();
    		    page.waitForTimeout(5000);
    		    page.locator("text=" + projectLoginRole).click();
    		    page.waitForTimeout(3000);
    		    System.out.println("Logged In With Role : " + projectLoginRole);
    		  
    		    clpsBar.click();
    		    actionOnService.click();
    		    System.out.println("Opening Action On Service By Role : " + projectLoginRole);
    		    page.waitForLoadState();
    		    page.waitForTimeout(5000);
    		 
    		    Locator row = page.locator("tr").filter(new Locator.FilterOptions().setHasText("AE(Name/Address Correction)"));
    		    row.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("View")).click();
    		    page.waitForTimeout(4000);

    		}
       	  
    	
    	  
    	  
    	    private void openLatestComplaintDetails() {
    	    	System.out.println("Opening Latest Complaint Details By Role : " + projectLoginRole);
  		    page.waitForTimeout(5000);
  		
  		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
  		    page.waitForTimeout(3000);
  		    Locator lastRow = page.locator("table tbody tr").last();
  		    String latestApplicationNumber = lastRow.locator("td").nth(0).textContent().trim();
  		 
  		    Locator detailsButton = lastRow.locator("text=Select").or(lastRow.locator("text=Details"));
  		    detailsButton.scrollIntoViewIfNeeded();
  		    page.waitForTimeout(2000);
  		 
  		    detailsButton.click();
  		    page.waitForTimeout(4000);
  		}
    	    
    	    
    	    
    	  public void fillComplaintDetails() {
    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
    		  page.mouse().wheel(0,3000);
    		  page.waitForTimeout(4000);
    		
    		  remarks2.fill("ok");
    		
    		  
    		  DocumentVerification.scrollIntoViewIfNeeded();
    		  page.waitForTimeout(3000);
    		  DocumentVerification.click();
    		  page.waitForTimeout(2000);
    		  DocumentVerification.selectOption("Ok");
    		  }
    	  
    	  
    	  private void verifyComplaintClosedStatus(){
    		  System.out.println("Check final complaint detail by : " + projectLoginRole);
    		
    		  SaveBtn2.scrollIntoViewIfNeeded();
    		  page.waitForTimeout(4000);
    		  SaveBtn2.click();
    		  page.waitForTimeout(2000);
    		  checkStatus.click();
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
    	    
    		  
    		  
    	    
    	    
    	 
    	  
    	  
    	  
    	  
    	  
    	
      
    

