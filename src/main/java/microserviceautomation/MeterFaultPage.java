package microserviceautomation;





import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;

public class MeterFaultPage {
	
	  private Page page;

	 
	    private Locator project;
	    //Helpdesk Locators
		  
	    private Locator helpDesk;
	    private Locator requestType;
	    private Locator mobile;
	    private Locator account;
	    private Locator searchBtn1;
	    private Locator searchBtn2;
	    private Locator searchBtn3;
	    private Locator fillForm;
	    private Locator twainPopupClose;
	  //Meter Fault Form Locators
	    private Locator alternateMobileNumber;
	    private Locator complaintSubType;
	    private Locator remarks;
	    private Locator saveBtn;
	   
	    private Locator clpsBar;
        private Locator checkStatus;
        private Locator applicationNumberField;
        private Locator statusSearchBtn;
        
      
        private Locator userIcon;
        private Locator backToProjectList;
        private Locator actionOnService;
     // ===== JE 6 ACTION LOCATORS =====

        private Locator forwardTo;
        private Locator userDropdown;
        private Locator remarks1;
        private Locator saveButton;
        
        // ===== TG2 ACTION LOCATORS =====
        private Locator  TG2Metering;
        private Locator tg2SaveButton;
        private Locator meterChange;
        
        
        private Locator approvalForm;
        private Locator lastsave;
        
	    
        
     
	   
	    
	    private String complaintNumber;
	    private String projectLoginRole;
	    
	    public MeterFaultPage (Page page) {

	        this.page = page;
	        project =  page.locator("#divcfoot336");
	        //Initialize Helpdesk Locators
	         helpDesk = page.locator("text=HELPDESK");
	        requestType = page.locator("#ctrl126880");
	        mobile = page.locator("#ctrl130315");
	        account = page.locator("#ctrl127515");
	        searchBtn1 = page.locator("#ctrl130316");
	        searchBtn2 = page.locator("#ctrl127511");
	        searchBtn3 = page.locator("#button_24981_1");
	        fillForm = page.locator("#ctrl126896");
	        twainPopupClose = page.locator(".dynamsoft-dialog-close");
	      //Initialize Meter Fault Form Locators
	        alternateMobileNumber = page.locator("#ctrl129630");
	        complaintSubType = page.locator("#ctrl126647");
	        remarks = page.locator("#ctrl128078");
	        saveBtn = page.locator("#ctrl126643");
	       
	        clpsBar = page.locator("#clpsBar");
	        checkStatus = page.locator("#a12347");
	        applicationNumberField = page.locator("#ctrl130253");
	        statusSearchBtn = page.locator("#ctrl130252");
	        
	        // ===== INITIALIZE JE 6 ACTION LOCATORS =====  
	      
	        userIcon = page.locator("#usericon");
	          backToProjectList = page.locator("#btnbak");
	        clpsBar = page.locator("#clpsBar");
	        actionOnService = page.locator("#a12312");
	         forwardTo = page.locator("#ctrl127842");
	        userDropdown = page.locator("#ctrl129299");
	        remarks1 = page.locator("#ctrl127844");
	        saveButton = page.locator("#ctrl127841");
	        
	          // ===== INITIALIZE TG2 ACTION LOCATORS =====  
	        TG2Metering = page.locator("#a12179");
	        meterChange = page.locator("#ctrl127870");
	        tg2SaveButton = page.locator("#ctrl127883");
	        
	        approvalForm = page.locator("//span[text()='Approval Form']");
	       lastsave = page.locator("#ctrl128243");
	        
	        
	        
	      
	    }
	        
	    public void performMeterFaultFlow() {
	    	 openProject();
	    	 openHelpDesk();
	    	 initiateComplaintFromHelpDesk();
	    	 handleFillFormPopups();
	    	 handleTwainPopup();
	    	 fillMeterFaultForm();
	    	 handleSavePopups();
	    	 handleTwainPopup();
	    	 checkComplaintStatusFromHelpDeskRole();
	    	 checkComplaintRoute();
	    	 loginWithComplaintRoutedRole();
	    	 openActionOnServiceAndClickView() ;
	    	 openLatestComplaintDetails() ;
	    	 forwardComplaintToTGT2ByJE6();
	    	 check_ComplaintStatusFromHelpDeskRole();
	    	 check_ComplaintRoute();
	    	 login_open_ActionOnServiceWithComplaintRoutedRoleandclickview() ;
	    	 open_LatestComplaintDetails();
	    	 completeTG2MeteringProcess();
	    	 check_Complaint_StatusFromHelpDeskRole();
	    	 check_Complaint_Route() ;
	    	 login_open_Action_OnServiceWithComplaintRoutedRoleandclickview() ;
	    	
	    	 forward_ComplaintToTGT2ByJE6();
	    	 
	    	 check_Complaint_Status_FromHelpDeskRole();
	    	 

}
	    
	    private void openProject() {
	    	System.out.println("Opening Project Kesko...");
	    	    project.waitFor();
	    	    project.click();
	    	    page.waitForTimeout(3000);
	    	}

	     
	      
	    	private void openHelpDesk() {
	    	    System.out.println();
	    		System.out.println("========== HELPDESK ==========");
	    	    helpDesk.scrollIntoViewIfNeeded();
	    	    helpDesk.click();
	    	    page.waitForLoadState();
	    	}

	    	private void initiateComplaintFromHelpDesk(){
	    		System.out.println("Starting Complaint From HelpDesk...");
	    		requestType.selectOption("Meter Fault");
	    	 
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
	    	  private void fillMeterFaultForm() {

	    		    System.out.println("Filling Meter Fault Form...");
                   alternateMobileNumber.fill("9812141012");
                   complaintSubType.selectOption("BURNT-OUT");
                   remarks.fill("ok");	}
	    	  
	    	  private void handleSavePopups() {
	    		    System.out.println("Handling Save Popups...");
	    		    final int[] popupCount = {0};
	    		    page.onDialog(dialog -> {
	    		        popupCount[0]++;
	    		        String popupText = dialog.message();
	    		        System.out.println("SAVE POPUP " + popupCount[0] + " : " + popupText);
	    		        if (popupCount[0] == 2) {
	    		            if (popupText.contains("KSMF")) {
	    		                int index = popupText.indexOf("KSMF");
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
	    	  private void loginWithComplaintRoutedRole() {
	    		  userIcon.click();
	    		  page.waitForTimeout(2000);
	    		  backToProjectList.click();
	    		  page.waitForTimeout(5000);
	    		  
	    		  
	    		  page.locator("text=" + projectLoginRole + "[").scrollIntoViewIfNeeded();
		    		  page.locator("text=" + projectLoginRole + "[").click();
		    		    page.waitForTimeout(2000);
		    		    System.out.println("Logged In With Role : " + projectLoginRole);
		    		    page.waitForTimeout(5000);
	    		  }
	    	  
	    	  
	    		  private void openActionOnServiceAndClickView() {
	    			  System.out.println("Waiting For Menu Bar...");
	    		  clpsBar.click();
	    		  actionOnService.click();
	    		  System.out.println("Opening Action On Service By Role : " + projectLoginRole);
	    		  page.waitForLoadState();
	    		  page.waitForTimeout(5000);
	    		  Locator row = page.locator("tr").filter(new Locator.FilterOptions().setHasText("JE Metering"));
	    		  row.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("View")).click();
	    		  page.waitForTimeout(4000);
	    		  }
	    		    
	    	  private void openLatestComplaintDetails() {
	    		    System.out.println("Opening Complaint Details By : " + projectLoginRole);
	    		    page.waitForTimeout(3000);
	    		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
	    		    page.waitForTimeout(2000);
	    		    Locator rows = page.locator("table tbody tr");
	    		    int count = rows.count();
	    		    for (int i = 0; i < count; i++) {
	    		        Locator row = rows.nth(i);
	    		        String appNo = row.locator("td").nth(0).textContent().trim();
	    		        System.out.println("Checking Application No : " + appNo);
	    		        if (appNo.contains(complaintNumber)) {
	    		            System.out.println("Matching Complaint Found");
	    		            Locator detailsButton = row.locator("text=Select").or(row.locator("text=Details"));
	    		            detailsButton.scrollIntoViewIfNeeded();
	    		            page.waitForTimeout(1000);
	    		            detailsButton.click();
	    		          
	    		            break;
	    		        }}
	    	  }
	    		        public void forwardComplaintToTGT2ByJE6() {
	    		            System.out.println("Forwarding Complaint By  : " + projectLoginRole);
	    		            page.waitForTimeout(2000);
	    		            System.out.println("Selecting Forward To : TG2");
	    		            forwardTo.selectOption("TG2");
	    		            page.waitForTimeout(3000);
	    		          
	    		            userDropdown.selectOption(new SelectOption().setLabel("pankaj"));
	    		            page.waitForTimeout(2000);
	    		         
	    		            remarks1.fill("test");
	    		            page.waitForTimeout(1000);
	    		          
	    		            saveButton.click();
	    		            page.waitForTimeout(3000);
	    		        }
	    		        private void check_ComplaintStatusFromHelpDeskRole() {
	    		        	System.out.println("Checking Complaint Status from Help Desk Role...");
	    		        //	clpsBar.click();
	    		        //	page.waitForTimeout(2000);
	    		        	checkStatus.scrollIntoViewIfNeeded();
	    		        	page.waitForTimeout(2000);
	    		        	checkStatus.click(new Locator.ClickOptions().setForce(true));
	    		        	page.waitForLoadState(LoadState.NETWORKIDLE);
	    		        	page.waitForTimeout(4000);
	    		        	System.out.println("Entering Complaint Number : " + complaintNumber);
	    		        	applicationNumberField.fill(complaintNumber);
	    		        	page.waitForTimeout(2000);
	    		        	statusSearchBtn.click();
	    		        	page.waitForTimeout(4000);
	    		        	 System.out.println();
	    		        }
	    		        	 private void check_ComplaintRoute() {
	    		        		    System.out.println("========== ROUTING ==========");
	    		        		    page.waitForLoadState(LoadState.NETWORKIDLE);
	    		        		    page.waitForTimeout(5000);
	    		        		    Locator latestRow = page.locator("table tbody tr:visible").last();
	    		        		    latestRow.scrollIntoViewIfNeeded();
	    		        		    page.waitForTimeout(2000);
	    		        		    Locator projectLoginCell = latestRow.locator("td").nth(8);
	    		        		    projectLoginRole = projectLoginCell.textContent().trim();
	    		        		    System.out.println("Project Login Role : " + projectLoginRole);
	    		        		    if (!projectLoginRole.isEmpty()) {
	    		        		        System.out.println("Complaint Successfully Routed To " + projectLoginRole);
	    		        		    } else {
	    		        		        System.out.println("Complaint NOT Routed");
	    		        		    }
	    		        		}
	    		  	  
	    		    	  private void login_open_ActionOnServiceWithComplaintRoutedRoleandclickview() {
	    		    		  
	    		    		  userIcon.click();
	    		    		  page.waitForTimeout(2000);
	    		    		  backToProjectList.click();
	    		    		  page.waitForTimeout(5000);
	    		    		  page.locator("text=" + projectLoginRole + "[").scrollIntoViewIfNeeded();
	    		    		  page.locator("text=" + projectLoginRole + "[").click();
	    		    		    page.waitForTimeout(2000);
	    		    		    System.out.println("Logged In With Role : " + projectLoginRole);
	    		    		    page.waitForTimeout(5000);
	    		    		  
	    		    		    clpsBar.click();
	    		    		    TG2Metering.click();}
	    		  	    
	    		    	  private void open_LatestComplaintDetails() {
	    		    		    System.out.println("Opening Complaint Details By : " + projectLoginRole);
	    		    		    page.waitForTimeout(3000);
	    		    		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
	    		    		    page.waitForTimeout(2000);
	    		    		    Locator rows = page.locator("table tbody tr");
	    		    		    int count = rows.count();
	    		    		    for (int i = 0; i < count; i++) {
	    		    		        Locator row = rows.nth(i);
	    		    		        String appNo = row.locator("td").nth(0).textContent().trim();
	    		    		        System.out.println("Checking Application No : " + appNo);
	    		    		        if (appNo.contains(complaintNumber)) {
	    		    		            System.out.println("Matching Complaint Found");
	    		    		            Locator detailsButton = row.locator("text=Select").or(row.locator("text=Details"));
	    		    		            detailsButton.scrollIntoViewIfNeeded();
	    		    		            page.waitForTimeout(1000);
	    		    		            detailsButton.click();
	    		    		          
	    		    		            break;
	    		    		        }}}
	    		    	  public void completeTG2MeteringProcess() {
	    		    		    System.out.println("Completing TG2 Metering Process...");
	    		    		    page.mouse().wheel(0, 1000);
	    		    		    page.waitForTimeout(2000);
	    		    		  meterChange.selectOption("Yes");
	    		    		   tg2SaveButton.click();
	    		    		    page.waitForTimeout(3000); }
	    		    	  
	    		    	   
		    		        private void check_Complaint_StatusFromHelpDeskRole() {
		    		        	  System.out.println("check Status by  : " + projectLoginRole);
		    	    		 //   clpsBar.click();
		    	    		 //   page.waitForTimeout(3000);
		    	    		    checkStatus.click();
		    	    		    page.waitForTimeout(4000);
		    	    		    System.out.println(" Entering Complaint Number : " + complaintNumber);
		    	    		    applicationNumberField.fill(complaintNumber);
		    	    		    page.waitForTimeout(2000);
		    	    		    statusSearchBtn.click();
		    	    		    page.waitForTimeout(2000);
		    	    		    System.out.println();
		    	    		}
		    		        private void check_Complaint_Route() {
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
		    		        private void login_open_Action_OnServiceWithComplaintRoutedRoleandclickview() {
		    		    		  
		    		      	  userIcon.click();
	    		    		  page.waitForTimeout(2000);
	    		    		  backToProjectList.click();
	    		    		  page.waitForTimeout(5000);
	    		    		  page.locator("text=" + projectLoginRole + "[").scrollIntoViewIfNeeded();
	    		    		  page.locator("text=" + projectLoginRole + "[").click();
	    		    		    page.waitForTimeout(2000);
	    		    		    System.out.println("Logged In With Role : " + projectLoginRole);
	    		    		    page.waitForTimeout(5000);
		    	    		  
		    	    		    clpsBar.click();
		    	    		    approvalForm.click();
		    	    		    System.out.println("Opening Approval form By Role : " + projectLoginRole);
		    	    		    page.waitForLoadState();
		    	    		    page.waitForTimeout(2000);
		    	    		    Locator selectButton = page.locator("input[value='Select']").last();
		    	    		    page.waitForTimeout(2000);
		    	    		    selectButton.click();  }

		    		    	 
		    		    	  public void forward_ComplaintToTGT2ByJE6() {
			    		           
		    		    		  lastsave.scrollIntoViewIfNeeded();
			    		        	page.waitForTimeout(2000);
		    		    		  lastsave.click();
			    		            page.waitForTimeout(2000);
			    		        }
		    	    		   private void check_Complaint_Status_FromHelpDeskRole() {
			    		        	  System.out.println("check Status by  : " + projectLoginRole);
			    	    		 //   clpsBar.click();
			    	    		 //   page.waitForTimeout(3000);
			    	    		    checkStatus.click();
			    	    		    page.waitForTimeout(2000);
			    	    		    System.out.println(" Entering Complaint Number : " + complaintNumber);
			    	    		    applicationNumberField.fill(complaintNumber);
			    	    		    page.waitForTimeout(2000);
			    	    		    statusSearchBtn.click();
			    	    		    page.waitForTimeout(2000);
			    	    		    page.evaluate("window.scrollTo(document.body.scrollWidth,0)");
			    	      		    page.waitForTimeout(3000);
			    	      		    Locator status=page.locator("td").filter(new Locator.FilterOptions().setHasText("CLOSED")).first();
			    	      		   

			    	      		    String actualStatus=status.textContent().trim();
			    	      		    System.out.println("Final Complaint Status : "+actualStatus);
			    	    		    System.out.println();
			    	    		}
	    		    		
	    		    		   
}
	    		    	
	    		
	    	  
