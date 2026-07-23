package wbomstest;
import org.testng.annotations.Test;
import wboms.ChnageStatusDeviceOptionPage2;
import wboms.LoginPage;
public class ChnageStatusDeviceOptionTest2 {
@Test(priority=1,description="Validate 11KV fault creation from CCC login and complaint creation through API for Change Status Device flow.")
public void validateChangeStatusDeviceOptionFlow() {
System.out.println();
System.out.println("********************************************************");
System.out.println("CHANGE STATUS DEVICE OPTION FLOW STARTED");
System.out.println("********************************************************");
LoginPage login=new LoginPage();
login.launchBrowser();

ChnageStatusDeviceOptionPage2 flow=new ChnageStatusDeviceOptionPage2();

flow.dtMdmDown();
login.login();
flow.selectDivisionControlProject();
flow.createComplaintFromAPI();
flow.verifyLatest11KVFaultGridDataAfterAutoMap();
flow.lineDisconnect();
flow.subStationClosee();   //light on karna
flow.subStationOpen();     // light off karna
flow.lineConnect();
//flow.subStationOpen();
System.out.println("********************************************************");
System.out.println("CHANGE STATUS DEVICE OPTION FLOW EXECUTED");
System.out.println("********************************************************");
System.out.println();
}


}  