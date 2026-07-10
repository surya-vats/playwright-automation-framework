package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.MapExistingFaultOptionOnComplaintPage;

public class MapExistingFaultOptionOnComplaintTest {

@Test(priority=1,
description="TC-49 || TC-202 Covered - Validate complaint mapping with an existing DT fault using Map Existing Fault option, verify crew synchronization on mapped complaint, and validate DT fault details after mapping.")
public void validateExistingFaultMappingAndCrewSynchronizationFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-49 | TC-202 : EXISTING FAULT MAPPING AND CREW SYNCHRONIZATION FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

MapExistingFaultOptionOnComplaintPage mapping=new MapExistingFaultOptionOnComplaintPage();

mapping.createComplaintFromAPI();

mapping.selectProject();

mapping.verifyLatestComplaintFromGridBeforeMapping();

mapping.createDtOutage();

mapping.verifyDtFaultGridDataBeforeMapping();

mapping.assignCrewToDtOutage();

mapping.mapComplaintWithExistingFault();

mapping.verifyLatestComplaintFromGridAfterMapping();

mapping.verifyDtFaultGridDataAfterMapping();

mapping.closeDtOutageToMaintainTestIndependence();

login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-49 | TC-202 FLOW EXECUTED SUCCESSFULLY");
System.out.println("********************************************************");
System.out.println();

}
}