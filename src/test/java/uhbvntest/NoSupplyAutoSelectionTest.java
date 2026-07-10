package uhbvntest;

import org.testng.annotations.Test;
import uhbvn.LoginPage;
import uhbvn.NoSupplyAutoSelectionPage;

public class NoSupplyAutoSelectionTest {

@Test(priority=1,description="TC_03 Covered - Verify No Supply complaint subtype is auto selected after selecting No Supply complaint type")
public void verifyNoSupplyAutoSelection() { 

System.out.println();
System.out.println("********** TC_03 NO SUPPLY AUTO SELECTION STARTED **********");

LoginPage login=new LoginPage();

login.launchBrowser();
login.login();


NoSupplyAutoSelectionPage noSupply=new NoSupplyAutoSelectionPage();
noSupply.selectProjectAndRole();
noSupply.openComplaintRegistrationPage();
noSupply.verifyNoSupplyAutoSelection();

login.closeBrowser();

System.out.println("********** TC_03 NO SUPPLY AUTO SELECTION COMPLETED **********");
System.out.println();
}
}