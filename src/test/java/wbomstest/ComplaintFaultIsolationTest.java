package wbomstest;

import org.testng.annotations.Test;

import wboms.ComplaintFaultIsolationPage;
import wboms.LoginPage;

public class ComplaintFaultIsolationTest {

@Test(priority = 1,
description = "TC-89 || TC-88 COVERED - Verify that 11KV fault with complaint is isolated into separate 11KV and DT faults")
public void verifyComplaintFaultIsolationFlow() {

System.out.println();
System.out.println("========== COMPLAINT FAULT ISOLATION FLOW STARTED ==========");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

ComplaintFaultIsolationPage faultIsolation=new ComplaintFaultIsolationPage(); 

faultIsolation.selectProject();

faultIsolation.elevanKvOutage();

faultIsolation.createComplaintFromAPI();
//faultIsolation.backToProjectList();
//faultIsolation.cccProject();


faultIsolation.verifyLatestComplaintFromGrid();

faultIsolation.elevanKvFaultGridData();

//faultIsolation.backToProjectList();
//faultIsolation.selectProject();
faultIsolation.isolateFaultFromElevenKv();
//faultIsolation.backToProjectList();
//faultIsolation.cccProject();
faultIsolation.verifyLatestComplaintFromGrid();
faultIsolation.elevanKvFaultGridData();
faultIsolation.dtFaultGridData();
//faultIsolation.backToProjectList();
//faultIsolation.selectProject();
faultIsolation.closeOutageToMaintainTestIndependence();
login.closeBrowser();


System.out.println();
System.out.println("========== COMPLAINT FAULT ISOLATION FLOW COMPLETED ==========");
System.out.println();
}
}