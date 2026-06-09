package wbomstest;



import org.testng.annotations.Test;

import wboms.BasePage;

import wboms.FaultyEquipmentValidationPage;
import wboms.LoginPage;

public class FaultyEquipmentValidationTest extends BasePage {

@Test(priority=1,description="Validate faulty equipment selection on map and auto populated asset details for 11KV outage")
public void validateFaultyEquipmentSelectionAndAutoPopulation() {

System.out.println("========== TC-83 & TC-84 STARTED ==========");

LoginPage login = new LoginPage();
login.launchBrowser();  
login.login();

FaultyEquipmentValidationPage faultPage=new FaultyEquipmentValidationPage();

faultPage.selectProject();

faultPage.elevanKvOutage();

faultPage.elevanKvFaultGridData();

faultPage.validateFaultyEquipmentAndAutoPopulatedDetails();

faultPage.elevanKvFaultGridData();

System.out.println("========== TC-83 & TC-84 COMPLETED ==========");
}
}