package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.mapComplaintOptionOnFaultPage;

public class mapComplaintOptionOnFaultTest {

@Test(priority=1,
description="TC-134 || TC-136 || TC-155 || TC-201 Covered - Validate LT complaint manual mapping with existing DT fault, crew allocation on DT outage, automatic crew synchronization on mapped complaint, and DT fault validation after mapping.")
public void validateLtComplaintMappingAndCrewSynchronizationFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-134 | TC-136 | TC-155 | TC-201 : LT COMPLAINT MAPPING AND CREW SYNCHRONIZATION FLOW");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

mapComplaintOptionOnFaultPage mapping=new mapComplaintOptionOnFaultPage();

mapping.createComplaintFromAPI();

mapping.selectProject();

mapping.verifyLatestComplaintFromGridBeforeMapping();

mapping.createDtOutage();

mapping.verifyDtFaultGridDataBeforeMapping();

mapping.assignCrewToDtOutage();

mapping.mapComplaintsWithFault();

mapping.verifyLatestComplaintFromGridAfterMapping();

mapping.verifyDtFaultGridDataAfterMapping();

mapping.closeDtOutageToMaintainTestIndependence();

login.closeBrowser();

System.out.println();
System.out.println("********************************************************");
System.out.println("TC-134 | TC-136 | TC-155 | TC-201 FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();

}
}