package wbomstest;



import org.testng.annotations.Test;

import wboms.BasePage;

import wboms.FaultyEquipmentValidationPage;
import wboms.LoginPage;

public class FaultyEquipmentValidationTest extends BasePage {

	@Test(priority=1,description="TC-83 & TC-84 || TC-170 Covered - Verify that the user can select a faulty DT asset from the map for an 11KV fault, mark it as faulty, and validate that the GIS Edge ID, Asset Name, Outage Status and Device Status are auto populated.")public void validateFaultyEquipmentSelectionAndAutoPopulation() {

System.out.println("========== TC-83 & TC-84 STARTED ==========");

LoginPage login = new LoginPage();
login.launchBrowser();  
login.login();

FaultyEquipmentValidationPage faultPage=new FaultyEquipmentValidationPage();

faultPage.selectProject();

faultPage.elevanKvOutage(); 

faultPage.verify11KvFaultGridDataBeforeFaultyEquipmentReporting();

faultPage.validateFaultyEquipmentAndAutoPopulatedDetails();

faultPage.reportSecondFaultyEquipment();
faultPage.verify11KvFaultGridDataAfterFaultyEquipmentReporting();
faultPage.verifySequenceOfEvent();
//faultPage.closeOutageToMaintainTestIndependence();

	  

System.out.println("========== TC-83 & TC-84 COMPLETED ==========");
}
}