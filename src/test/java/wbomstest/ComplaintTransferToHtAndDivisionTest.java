package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintTransferToHtAndDivisionPage;
import wboms.LoginPage;

public class ComplaintTransferToHtAndDivisionTest {

@Test(priority = 1, description = "TC-53 & TC-54 Covered - Verify complaint is successfully transferred from LT to HT Team and received in Division Control Room dashboard")
public void verifyComplaintTransferToHtAndDivisionFlow() {

System.out.println("========== TC-53 & TC-54 COMPLAINT TRANSFER FLOW STARTED ==========");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

ComplaintTransferToHtAndDivisionPage transfer = new ComplaintTransferToHtAndDivisionPage();

transfer.createComplaintFromAPI(); 

transfer.selectProject(); 

transfer.verifyLatestComplaintFromGrid();

transfer.assignCrewToComplaint();
transfer.verifyLatestComplaintFromGrid();
transfer.transferToHTTeam();
transfer.backToProjectList();
transfer.selectDivisionControlProject();	
transfer.verifyComplaintFromDivisionRole();
login.closeBrowser();

System.out.println("TC-53 Verification : Complaint Successfully Transferred To HT Team");
System.out.println("TC-54 Verification : Complaint Successfully Available In Division Control Dashboard");
System.out.println("TC-53 & TC-54 : PASS");

System.out.println("========== TC-53 & TC-54 COMPLAINT TRANSFER FLOW COMPLETED SUCCESSFULLY ==========");

}
}