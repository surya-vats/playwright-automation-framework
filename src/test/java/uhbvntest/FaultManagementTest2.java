package uhbvntest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import uhbvn.FaultManagementPage2;
import uhbvn.LoginPage;

public class FaultManagementTest2 {

    LoginPage loginPage = new LoginPage();
    FaultManagementPage2 faultManagementPage = new FaultManagementPage2();

    @BeforeClass
    public void setup() {

        loginPage.launchBrowser();
        loginPage.login();
    }

    @Test(priority = 1)
    public void verifyTC68_ComplaintAutoMappedWithLtFault() {

        System.out.println();
        System.out.println("********** TC_68 STARTED **********");

        faultManagementPage.selectProjectAndRole();

        faultManagementPage.createUnplannedPage();

        faultManagementPage.createUnplannedLtOutage();

        faultManagementPage.registerComplaintAndStoreComplaintNumber();

        faultManagementPage.verifyComplaintAutoMappedInPendingComplaintGrid();

        faultManagementPage.verifyComplaintAutoMappedWithLtFault();
    
        faultManagementPage.resolveLtFault();

        faultManagementPage.verifyComplaintRemovedFromPendingComplaintGrid();

        System.out.println();
        System.out.println("********** TC_68 PASSED **********");
    }
}