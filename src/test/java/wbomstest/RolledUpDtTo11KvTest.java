package wbomstest;

import org.testng.annotations.Test;
import wboms.LoginPage;
import wboms.RolledUpDtTo11KvPage;

public class RolledUpDtTo11KvTest {

@Test(priority=1,description="Verify multiple DT outages are rolled up into a single 11 KV outage and DT fault IDs are removed from DT grid after roll up - TC-148 Covered")
public void validateRolledUpDtTo11KvOutageFlow() {

System.out.println();
System.out.println("****** ROLLED UP DT TO 11 KV OUTAGE FLOW TEST STARTED ******");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

RolledUpDtTo11KvPage flow=new RolledUpDtTo11KvPage();

flow.selectProject();

flow.createDtOutage1();
flow.verify1stDtFaultGridData();

flow.createDtOutage2();
flow.verify2ndDtFaultGridData();

flow.switchToDivisionControlRoom();

flow.create11KvOutage();
flow.verify11KvFaultGridDataBeforeRolledUP();

flow.selectCccProject();

flow.rollUp1stDtFaultTo11Kv();
flow.rollUp2ndDtFaultTo11Kv();

flow.verifyDtFaultsRemovedAfterRollUp();

flow.switchToDivisionControlRoom();

flow.close11KvOutageToMaintainTestIndependence();
login.closeBrowser();

System.out.println();
System.out.println("****** ROLLED UP DT TO 11 KV OUTAGE FLOW TEST COMPLETED ******");
}
}