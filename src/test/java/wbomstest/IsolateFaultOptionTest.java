package wbomstest;

import org.testng.annotations.Test;

import wboms.IsolateFaultOptionPage;
import wboms.LoginPage;

public class IsolateFaultOptionTest {

@Test(priority=1,description="Validate DT isolation from 11 KV outage using Isolate Fault option - TC-152 Covered")
public void validateIsolateFaultOptionFlow() {

System.out.println();
System.out.println("********************************************************");
System.out.println("ISOLATE FAULT OPTION FLOW STARTED");
System.out.println("********************************************************");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

IsolateFaultOptionPage isolateFault=new IsolateFaultOptionPage();

isolateFault.selectDivisionControlRoom();
isolateFault.create11KvOutage();
isolateFault.verifyLatestFaultFromGrid();
isolateFault.isolateDtFrom11Kv();
isolateFault.verifyDtFaultAfterIsolation(); 
isolateFault.close11KvOutageToMaintainTestIndependence();
isolateFault.switchToRole();  
isolateFault.selectControlRoom();  
isolateFault.closeDtOutageToMaintainTestIndependence();


System.out.println("********************************************************");
System.out.println("ISOLATE FAULT OPTION FLOW EXECUTED");
System.out.println("********************************************************");
}
}