package microserviceautomation;




import java.security.DrbgParameters.NextBytes;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.tools.ForwardingFileObject;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class CollectionPage {
	
	  private Page page;

	    // Locators for helpdesk role
	    private Locator project;
	    private Locator helpDesk;
	    private Locator requestType;
	    private Locator mobile;
	    private Locator account;
	    private Locator searchBtn1;
	    private Locator searchBtn2;
	    private Locator searchBtn3;
	    private Locator fillForm;
	    private Locator twainPopupClose;
	    private Locator    alternatemobilenumber;
	    private Locator    reason ;
	    private Locator   remarks;
	    private Locator      saveBtn;
	    private Locator clpsBar;
	    private Locator checkStatus;
	    private Locator applicationNumberField;
	    private Locator statusSearchBtn;
	    
	//   Next 1
		    private Locator userIcon;
		    private Locator backToProjectList;
		 //   private Locator clpsBar;
		    private Locator actionOnService;
		    private Locator remarks2;
		    private Locator ForwardTO;
		    private Locator SaveBtn2;
		    
		    //next role
		    private Locator remarks3;
		    private Locator ForwardTOO;
		    private Locator SaveBtn3;
		    
	    //next role 
		    private Locator accountantCollection ;
		    private Locator remarks4;
		    private Locator action;
		    private Locator SaveBtn4;
		    
		    
        private String complaintNumber;
        private String projectLoginRole;
 
	    
	    public  CollectionPage(Page page) {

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
	        twainPopupClose = page.locator(".dynamsoft-dialog-close");
	        
	        alternatemobilenumber= page.locator("#ctrl137116");
	        reason = page.locator("#ctrl137124");
	        remarks = page.locator("#ctrl137737");
	        saveBtn = page.locator("#ctrl137120");
	        
	        clpsBar = page.locator("#clpsBar");
	        checkStatus = page.locator("#a12347");
	        applicationNumberField = page.locator("#ctrl130253");
	        statusSearchBtn = page.locator("#ctrl130252");
	        
	        //NEXT 1
	        userIcon = page.locator("#usericon");
	          backToProjectList = page.locator("#btnbak");
	        clpsBar = page.locator("#clpsBar");
	        actionOnService = page.locator("#a12312");
	        remarks2 = page.locator("#ctrl137027");
	        ForwardTO = page.locator("#ctrl137136");
	        SaveBtn2 =  page.locator("#ctrl137023");
	    
	    //next 2
	        remarks3 = page.locator("#ctrl137050");
	        ForwardTOO = page.locator("#ctrl137146");
	        SaveBtn3 =  page.locator("#ctrl137036");
	        
	        
	        
	        //next 3 
	        accountantCollection = page.locator("text=Accountant collection");
	        remarks4 = page.locator("#ctrl137047");
	        action = page.locator("#ctrl137148");
	        SaveBtn4 =  page.locator("#ctrl137041");

	    }

	    public void CollectionFlow() {
	    	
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
	         login1openActionOnServiceWithComplaintRoutedRoleandclickview() ;
	         open1LatestComplaintDetails() ;
	         fill1ComplaintDetails() ;
	        
	         check1ComplaintStatusFromHelpDeskRole();
	         check1ComplaintRoute();
	         login2openActionOnServiceWithComplaintRoutedRoleandclickview();
	         open2LatestComplaintDetails();
	         fill2ComplaintDetails();
	         check2ComplaintStatusFromHelpDeskRole();
	         check2ComplaintRoute();login3openActionOnServiceWithComplaintRoutedRoleandclickview();
	         open3LatestComplaintDetails();
	         fill3ComplaintDetails();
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
		    		requestType.selectOption("Collection");
		    	    mobile.type("9992233321");
		    	    searchBtn1.click();
		    	    page.waitForTimeout(1000); 
		            account.type("5045101000");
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
		    		    System.out.println("fillSmartMeterDetails()");
		    	   alternatemobilenumber.type("9812141092");
		    		
		    		 reason.selectOption("PAYMENT NOT UPDATED");
		                saveBtn.scrollIntoViewIfNeeded();
		                remarks.type("Test");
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
		    		            if (popupText.contains("KSCL")) {
		    		                int index = popupText.indexOf("KSCL");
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


private void login1openActionOnServiceWithComplaintRoutedRoleandclickview() {
	  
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
	 
	    Locator row = page.locator("tr").filter(new Locator.FilterOptions().setHasText("EA COLLECTION"));
	    row.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("View")).click();
	    page.waitForTimeout(4000);
}
private void open1LatestComplaintDetails() {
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

public void fill1ComplaintDetails() {
	  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
	  page.mouse().wheel(0,3000);
	  page.waitForTimeout(4000);
	

	
	  
	ForwardTO.scrollIntoViewIfNeeded();
	  page.waitForTimeout(3000);
	ForwardTO.click();
	  page.waitForTimeout(2000);
	  ForwardTO.selectOption(new SelectOption().setLabel("Je"));
	remarks2.type("Testing");
  SaveBtn2.click();
	  }

private void check1ComplaintStatusFromHelpDeskRole() {
	 userIcon.click();
	    page.waitForTimeout(2000);
	    backToProjectList.click();
	    page.waitForTimeout(5000);
	    helpDesk.scrollIntoViewIfNeeded();
	    helpDesk.click();
	    page.waitForLoadState();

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
private void check1ComplaintRoute() {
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

private void login2openActionOnServiceWithComplaintRoutedRoleandclickview() {
	  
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
 
    Locator row = page.locator("tr").filter(new Locator.FilterOptions().setHasText("JE COLLECTION"));
    row.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("View")).click();
    page.waitForTimeout(4000);
}
private void open2LatestComplaintDetails() {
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
public void fill2ComplaintDetails() {
	  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
	  page.mouse().wheel(0,3000);
	  page.waitForTimeout(4000);
	

	
	  
	ForwardTOO.scrollIntoViewIfNeeded();
	  page.waitForTimeout(3000);
	ForwardTOO.click();
	  page.waitForTimeout(2000);
	ForwardTOO.selectOption("Accountant");
	remarks3.type("Testing");
SaveBtn3.click();
	  }

private void check2ComplaintStatusFromHelpDeskRole() {
    System.out.println("Checking Complaint Status from Help Desk Role...");
  //  clpsBar.click();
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
private void check2ComplaintRoute() {
System.out.println("========== ROUTING ==========");
Locator pendingRole=page.locator("td").filter(new Locator.FilterOptions().setHasText("acct_collection")).first();
projectLoginRole=pendingRole.textContent().trim();
System.out.println("Project Login Role : "+projectLoginRole);
if(!projectLoginRole.isEmpty()){
System.out.println("Complaint Successfully Routed To "+projectLoginRole);
}else{
System.out.println("Complaint NOT Routed");
}
}

  private void login3openActionOnServiceWithComplaintRoutedRoleandclickview() {
  	  
      userIcon.click();
      page.waitForTimeout(2000);
      backToProjectList.click();
      page.waitForTimeout(5000);
      page.locator("text=" + projectLoginRole).click();
      page.waitForTimeout(3000);
      System.out.println("Logged In With Role : " + projectLoginRole);
    
      clpsBar.click();
      accountantCollection.click();
      System.out.println("Opening Action On Service By Role : " + projectLoginRole);
    
      page.waitForTimeout(5000);
   
     
  }
  
  private void open3LatestComplaintDetails() {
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
  public void fill3ComplaintDetails() {
	  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
	  page.mouse().wheel(0,3000);
	  page.waitForTimeout(4000);
	

	
	  
	action.scrollIntoViewIfNeeded();
	  page.waitForTimeout(3000);
	action.click();
	
	action.selectOption("CLOSED");
	  page.waitForTimeout(4000);
	remarks4.type("Testing");
	
SaveBtn4.click();
	  }
  
  private void verifyComplaintClosedStatus(){
	  System.out.println("Check final complaint Status by : " + projectLoginRole);
	
	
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


