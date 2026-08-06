package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.FaultManagementPage;
import uhbvn.LoginPage;

public class FaultManagementTest {

    LoginPage login;
    FaultManagementPage faultManagementPage;

    @BeforeClass
    public void setup() {

        login = new LoginPage();

        login.launchBrowser();
        login.login();
    

        faultManagementPage = new FaultManagementPage();
    }
    @Test(
    	    priority = 1,
    	    description = "Verify Complete End-to-End Fault Management Workflow: Select Project & Role, Store Pending Complaint Count, Register Complaint, Verify Pending Complaint Count Increment (TC_74), Verify Complaint Availability & FRT Auto Allocation (TC_34 & TC_61), Verify Grid Color Coding (TC_72), Verify Complaint SLA (4 Hours) (TC_65), Create 11 KV Fault with Mandatory Validations (TC_64), Verify Fault Details (TC_60), Update Estimated Time (TC_77), Verify Updated Estimated Time in LT Fault Grid (TC_82), Verify Fault SLA (12 Hours), Resolve Complaint and Verify Complaint Removal from Fault Dashboard"
    	)
    	public void verifyFaultManagementFlow_TC34_TC60_TC61_TC64_TC65_TC72_TC74_TC77_TC82() {

    	System.out.println();
    	System.out.println("==================================================================");
    	System.out.println("TC_34, TC_60, TC_61, TC_64, TC_65, TC_72, TC_74, TC_77 & TC_82 FAULT MANAGEMENT FLOW STARTED");    	System.out.println("==================================================================");

    	// Role Selection
    	faultManagementPage.selectProjectAndRole();
    	
    	// Store Pending Complaint Count Before Complaint Registration (TC_74)
    	faultManagementPage.storePendingComplaintCountBeforeComplaintRegistration();
    	
    	

    	// Complaint Registration
    	faultManagementPage.openComplaintRegistrationPage();
    	faultManagementPage.registerComplaintAndStoreComplaintNumber();
    	
    	
    	// Verify Pending Complaint Count After Complaint Registration (TC_74)
    	faultManagementPage.verifyPendingComplaintCountAfterComplaintRegistration();

    	// Verify Complaint in Fault Dashboard
    	faultManagementPage.verifyPendingComplaintGridDetails();
    	
    	// TC_72 - Grid Color Coding
    	faultManagementPage.verifyGridColorCoding();


    	// Verify Complaint SLA Time (4 Hours)
    	faultManagementPage.verifySlaTimeForComplaint();

    	// Create 11 KV Fault & Verify Mandatory Validations
    	faultManagementPage.create11kvFaultAndVerifyMandatoryValidations();

    	// Verify Fault Details in Dashboard
    	faultManagementPage.verifyFaultDetailsAfterCreation();
    	
    	faultManagementPage.updateEstimatedTimeForFault();

    	faultManagementPage.verifyUpdatedEstimatedTimeInLtFaultGrid();

    	// Verify Fault SLA Time (12 Hours)
    	faultManagementPage.verifySlaTimeForFault();

    	// Resolve Complaint
    	faultManagementPage.resolveComplaint();

    	// Verify Complaint Removed from Dashboard
    	faultManagementPage.verifyComplaintRemovedFromPendingComplaintGrid();

    	System.out.println();
    	System.out.println("==================================================================");
    	System.out.println("TC_34, TC_60, TC_61, TC_64, TC_65, TC_72, TC_74, TC_77 & TC_82 EXECUTED SUCCESSFULLY");   
    	System.out.println("==================================================================");
    }
    
	/*
	 * @Test( priority = 2, description =
	 * "Verify TC_62 & TC_63 - Existing Fault Mapping with Two Complaints and Fault Resolution"
	 * ) public void verifyTC62_TC63_FaultMappingFlow() {
	 * 
	 * System.out.println();
	 * System.out.println("==================================================");
	 * System.out.println("TC_62 & TC_63 FAULT MAPPING FLOW STARTED");
	 * System.out.println("==================================================");
	 * 
	 * 
	 * // Register Two Complaints
	 * faultManagementPage.registerTwoComplaintsAndStoreComplaintNumbers();
	 * 
	 * // Verify Both Complaints In Fault Dashboard
	 * faultManagementPage.verifyBothComplaintsPresentInFaultDashboard();
	 * 
	 * // Create Fault For First Complaint
	 * faultManagementPage.createFaultForFirstComplaint();
	 * 
	 * // Map Existing Fault For Second Complaint
	 * faultManagementPage.mapExistingFaultForSecondComplaint();
	 * 
	 * // Verify Both Complaints Mapped
	 * faultManagementPage.verifyBothComplaintsMappedWithExistingFault();
	 * 
	 * // Resolve Mapped Fault faultManagementPage.resolveMappedFault();
	 * 
	 * // Verify Both Complaints Removed
	 * faultManagementPage.verifyBothComplaintsRemovedFromFaultDashboard();
	 * 
	 * System.out.println();
	 * System.out.println("==================================================");
	 * System.out.println("TC_62 & TC_63 EXECUTED SUCCESSFULLY");
	 * System.out.println("=================================================="); }
	 */
	@Test(priority = 3)
	public void closeApplication() {

		System.out.println();
		System.out.println("********** CLOSING APPLICATION **********");

		login.closeBrowser();

		System.out.println("********** EXECUTION COMPLETED SUCCESSFULLY **********");
	
    }
	
}
