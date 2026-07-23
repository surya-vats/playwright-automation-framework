package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.MapMultipleComplaintOptionOnFaultPage;

public class MapMultipleComplaintOptionOnFaultTest {

@Test(priority=1,
description="TC-203 Covered - Validate multiple LT complaints are manually mapped with an existing DT"
		+ " fault, verify crew synchronization across all mapped complaints, and validate DT fault "
		+ "details after mapping.")
public void validateMultipleComplaintMappingAndCrewSynchronizationFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-203 : MULTIPLE COMPLAINT MAPPING AND CREW SYNCHRONIZATION FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

MapMultipleComplaintOptionOnFaultPage mapping=
new MapMultipleComplaintOptionOnFaultPage();

mapping.createComplaintFromAPI();
mapping.createComplaintFromAPI();
mapping.createComplaintFromAPI();
mapping.createComplaintFromAPI();

mapping.selectProject();

mapping.verifyLatestComplaintsFromGridBeforeMapping();

mapping.createDtOutage();

mapping.verifyDtFaultGridDataBeforeMapping();

mapping.assignCrewToDtOutage();

mapping.mapMultipleComplaintsWithFault();

mapping.verifyLatestComplaintsFromGridAfterMapping();

mapping.verifyDtFaultGridDataAfterMapping();

mapping.closeDtOutageToMaintainTestIndependence();

login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-203 FLOW EXECUTED SUCCESSFULLY");
System.out.println("********************************************************");
System.out.println();

}
}