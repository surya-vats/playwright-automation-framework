package microserviceautomation;

import java.nio.file.Paths;
import java.security.DrbgParameters.NextBytes;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.tools.ForwardingFileObject;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CheckMeterPage {
	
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
	    private Locator     TypeofComplaints ;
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
	    private Locator user;
	    private Locator ForwardTO;
	    private Locator SaveBtn2;
	    
	    private String complaintNumber;
        private String projectLoginRole;
 
	    
	    public   CheckMeterPage(Page page) {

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
	        
	        alternatemobilenumber= page.locator("#ctrl129629");
	        TypeofComplaints = page.locator("#ctrl126639");
	        remarks = page.locator("#ctrl128073");
	        saveBtn = page.locator("#ctrl126637");
	        
	        clpsBar = page.locator("#clpsBar");
	        checkStatus = page.locator("#a12347");
	        applicationNumberField = page.locator("#ctrl130253");
	        statusSearchBtn = page.locator("#ctrl130252");
	        
	        
	        //NEXT 1
	        userIcon = page.locator("#usericon");
	          backToProjectList = page.locator("#btnbak");
	        clpsBar = page.locator("#clpsBar");
	        actionOnService = page.locator("#a12312");
	        ForwardTO = page.locator("#ctrl128741");
	        user = page.locator("#ctrl131031");
	        SaveBtn2 =  page.locator("#ctrl128740");
	    
	    }
	    
	    public void checkMeterFlow() {
	    	
	    	 openProject();
	    	 openHelpDesk();
	    	 initiateComplaintFromHelpDesk();
	         handleFillFormPopups();
	         handleTwainPopup();
	         fillAndSubmitComplaintForm();
	         handleSavePopups();
	       handleTwainPopup();
	         checkComplaintStatusFromHelpDeskRole();
	         
	         check1ComplaintRoute();
	         login1openActionOnServiceWithComplaintRoutedRoleandclickview();
	         open1LatestComplaintDetails();
	         fill1ComplaintDetails();
	         check1ComplaintStatusFromHelpDeskRole();
	         
	         check2ComplaintRoute();
	         login2openActionOnServiceWithComplaintRoutedRoleandclickview() ;
	         open2LatestComplaintDetails();
	         complete2CheckMeterInstallation() ;
	         complete2CheckMeterRemoval() ;
	         check1ComplaintStatusFromHelpDeskRole() ;
	         
	         check1ComplaintRoute();
	         login1openActionOnServiceWithComplaintRoutedRoleandclickview();
	         open1LatestComplaintDetails();
	         fill3ComplaintDetails();
	         check1ComplaintStatusFromHelpDeskRole();
	         
	         check1ComplaintRoute() ;
	         login3openActionOnServiceWithComplaintRoutedRoleandclickview() ;
	         open1LatestComplaintDetails();
	         fill4ComplaintDetails() ;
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
		    		requestType.selectOption("Check Meter");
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
		    		
		    	   TypeofComplaints.selectOption("METER FAST");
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
		    		            if (popupText.contains("KSCM")) {
		    		                int index = popupText.indexOf("KSCM");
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
		    		 
		    		    Locator rows = page.locator("table tbody tr");
		    		    for (int i = 0; i < rows.count(); i++) {
		    		        Locator row = rows.nth(i);
		    		        String formName = row.locator("td").nth(0).textContent().trim();
		    		        System.out.println("Checking Form : " + formName);
		    		        if (formName.equals("JE Test")) {
		    		            System.out.println("JE Test Found");
		    		            row.locator("text=View").click();
		    		            break;
		    		        }
		    		    }
		    	}
		    	
		    	private void open1LatestComplaintDetails() {
		    	
		    		    System.out.println("Opening Latest Complaint Details By Role : " + projectLoginRole);
		    		    page.waitForTimeout(5000);
		    		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
		    		    page.waitForTimeout(3000);
		    		    Locator rows = page.locator("table tbody tr");
		    		    for (int i = 0; i < rows.count(); i++) {
		    		        Locator row = rows.nth(i);
		    		        String applicationNumber = row.locator("td").nth(0).textContent().trim();
		    		        if (applicationNumber.equals(complaintNumber)) {
		    		            System.out.println("Matching Complaint Found : " + complaintNumber);
		    		            Locator detailsButton = row.locator("text=Select").or(row.locator("text=Details"));
		    		            detailsButton.scrollIntoViewIfNeeded();
		    		            page.waitForTimeout(2000);
		    		            System.out.println("Opening Complaint Details");
		    		            detailsButton.click();
		    		            page.waitForTimeout(4000);
		    		            break;
		    		        }
		    		    }
		    		}
		    	public void fill1ComplaintDetails() {
		    		  System.out.println("Filling Complaint Details By Role : " + projectLoginRole);
		    		  page.mouse().wheel(0,3000);
		    
		    	ForwardTO.scrollIntoViewIfNeeded();
		    		  page.waitForTimeout(3000);
		    		ForwardTO.click();
		    		
		    		  ForwardTO.selectOption(new SelectOption().setLabel("TG2"));
		    		  page.waitForTimeout(4000);
		    			user.click();
			    		
			    		  user.selectOption(new SelectOption().setLabel("ADNAN-TESTING"));
		    		  
		    	
		    	  SaveBtn2.click();
		    		  }
		    	
		    	 private void check1ComplaintStatusFromHelpDeskRole() {
		    		  System.out.println("complaint status by  : " + projectLoginRole);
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
 		        	 private void check2ComplaintRoute() {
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
 		  	  
 		    	  private void login2openActionOnServiceWithComplaintRoutedRoleandclickview() {
 		    		  
 		    		  userIcon.click();
 		    		  page.waitForTimeout(2000);
 		    		  backToProjectList.click();
 		    		  page.waitForTimeout(5000);
 		    		  page.keyboard().press("Control+f");
 		    		  page.waitForTimeout(1000);
 		    		  page.keyboard().type(projectLoginRole);
 		    		  page.waitForTimeout(2000);
 		    		  page.keyboard().press("Escape");
 		    		  page.waitForTimeout(1000);
 		    		  System.out.println("Login Done By Project Login Role : " + projectLoginRole);
 		    		  page.locator("text=" + projectLoginRole).first().click();
 		    		  page.waitForTimeout(10000);
 		    		  page.waitForLoadState(LoadState.NETWORKIDLE);
 		    		  
 		    		    clpsBar.click();
 		    		   page.locator("a#a12120").click();}
 		    	  
 		    	  private void open2LatestComplaintDetails() {
 		    		  System.out.println("Opening Latest Complaint Details By Role : " + projectLoginRole);
		    		    page.waitForTimeout(5000);
		    		    page.evaluate("window.scrollTo(document.body.scrollWidth, 0)");
		    		    page.waitForTimeout(3000);
		    		    Locator rows = page.locator("table tbody tr");
		    		    for (int i = 0; i < rows.count(); i++) {
		    		        Locator row = rows.nth(i);
		    		        String applicationNumber = row.locator("td").nth(0).textContent().trim();
		    		        if (applicationNumber.equals(complaintNumber)) {
		    		            System.out.println("Matching Complaint Found : " + complaintNumber);
		    		            Locator detailsButton = row.locator("text=Select").or(row.locator("text=Details"));
		    		            detailsButton.scrollIntoViewIfNeeded();
		    		            page.waitForTimeout(2000);
		    		            System.out.println("Opening Complaint Details");
		    		            detailsButton.click();
		    		            page.waitForTimeout(4000);
		    		            break;
		    		        }
		    		    }
		    		}
 		    	 private void complete2CheckMeterInstallation() {
 		    		System.out.println("Opening Check Meter Installation");
 		    		page.locator("#ctrl129544").selectOption("Yes");
 		    		page.locator("#ctrl128224").selectOption("Normal");
 		    		page.waitForTimeout(2000);
 		    		page.locator("#ctrl128294").selectOption("For Less Than/Equal To 4 KW");
 		    		page.waitForTimeout(2000);
 		    		page.locator("#ctrl128744").fill("1");
 		    		page.waitForTimeout(3000);
 		    		System.out.println("Uploading Main Meter Image 1");
 	 		    	FileChooser mainMeterChooser=page.waitForFileChooser(() -> {
 	 		    	page.locator("#btnAttach128231").click();
 	 		    	page.locator("#divicons128231 .fa-picture-o").click();
 	 		    	});
 	 		    	mainMeterChooser.setFiles(Paths.get("C:\\Users\\DELL\\Music\\Screenshot 2025-12-04 160411.png"));
 	 		    	page.waitForTimeout(5000);
 	 		    	System.out.println("Main Meter Image 1 Uploaded");

 	 		    	System.out.println("Uploading Check Meter Image 1");
 	 		    	FileChooser checkMeterChooser=page.waitForFileChooser(() -> {
 	 		    	page.locator("#btnAttach128460").click();
 	 		    	page.locator("#divicons128460 .fa-picture-o").click();
 	 		    	});
 	 		    	checkMeterChooser.setFiles(Paths.get("C:\\Users\\DELL\\Music\\Screenshot 2025-12-04 160411.png"));
 	 		    	page.waitForTimeout(5000);
 	 		    	System.out.println("Check Meter Image 1 Uploaded");
 		    		
 		    		 
         

 		    	
                System.out.println("Scrolling To Save Button");
 		    		page.locator("#ctrl128582").scrollIntoViewIfNeeded();
 		    		page.waitForTimeout(3000);
System.out.println("Clicking Save Button");
 		    		page.locator("#ctrl128582").click();
 		    		page.waitForTimeout(2000);

System.out.println("Check Meter Installation Completed");
 		    	 }
 		    	

 		    		
 		private  void complete2CheckMeterRemoval() {
 		    			
 		    			page.locator("text=Check Meter Removal").click();
 		    			open2LatestComplaintDetails();
 		    		
 		    			page.mouse().wheel(0, 2500);
 		    			page.waitForTimeout(1000);
 		    		
 		    			page.locator("#ctrl128290").fill("2");
 		    			page.waitForTimeout(2000);
 		    		
 		    			page.locator("#ctrl128291").fill("3");
 		    	
 		    			page.mouse().wheel(0, 1500);
 		    			page.waitForTimeout(3000);
 		    			System.out.println("Selecting Forwarded To");
 		    			page.locator("#ctrl128564").scrollIntoViewIfNeeded();
 		    			page.locator("#ctrl128564").click();
 		    			page.locator("#ctrl128564").selectOption("JE");
 		    			page.waitForTimeout(2000);
 		    	
 		    			page.locator("#ctrl128569").click();
 		    		
 		    			System.out.println("Check Meter Removal Completed");
 		    		}
 		    		
 		    		public void fill3ComplaintDetails() {
 		    			page.locator("#ctrl128741").scrollIntoViewIfNeeded();
 		    			page.locator("#ctrl128741").click();
 		    			page.locator("#ctrl128741").selectOption("AE");
 		    			page.locator("#ctrl128740").click();
 		    	
 		    		}

 			    	private void login3openActionOnServiceWithComplaintRoutedRoleandclickview() {
 			    		  
 			    		    userIcon.click();
 			    		    page.waitForTimeout(2000);
 			    		    backToProjectList.click();
 			    		    page.waitForTimeout(2000);
 			    		   page.locator("text=" + projectLoginRole + "[").scrollIntoViewIfNeeded();
 			    		  page.locator("text=" + projectLoginRole + "[").click();
 			    		    page.waitForTimeout(2000);
 			    		    System.out.println("Logged In With Role : " + projectLoginRole);
 			    		  
 			    		    clpsBar.click();
 			    		    actionOnService.click();
 			    		    System.out.println("Opening Action On Service By Role : " + projectLoginRole);
 			    		    page.waitForLoadState();
 			    		    page.waitForTimeout(5000);
 			    		 
 			    		    Locator rows = page.locator("table tbody tr");
 			    		    for (int i = 0; i < rows.count(); i++) {
 			    		        Locator row = rows.nth(i);
 			    		        String formName = row.locator("td").nth(0).textContent().trim();
 			    		        System.out.println("Checking Form : " + formName);
 			    		        if (formName.equals("AE Test")) {
 			    		            System.out.println("JE Test Found");
 			    		            row.locator("text=View").click();
 			    		            break;
 			    		        }
 			    		    }
 			    	}
 			    	public void fill4ComplaintDetails() {
 		    			page.locator("#ctrl128318").scrollIntoViewIfNeeded();
 		    			page.locator("#ctrl128318").click();
 		    			page.locator("#ctrl128318").selectOption("CCB");
 		    			page.locator("#ctrl128316").click();
 		    	
 		    		}
 			    	  
 			    	  private void verifyComplaintClosedStatus(){
 			    		  System.out.println("Check final complaint detail by : " + projectLoginRole);
 			    		
 			    		
 			    		  checkStatus.click();
 			    		  page.waitForTimeout(4000);
 			    		  System.out.println("Entering Complaint Number : " + complaintNumber);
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
 			    		  }}
 			    	    
 			    		  
	    