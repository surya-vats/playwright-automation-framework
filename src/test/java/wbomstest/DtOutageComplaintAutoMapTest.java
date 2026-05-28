package wbomstest;

import org.testng.annotations.Test;

import wboms.DtOutageComplaintAutoMapPage;

public class DtOutageComplaintAutoMapTest {

    @Test(priority = 1, description = "Validate end-to-end DT outage complaint flow including complaint creation, DT outage mapping, "
    		+ "before and after complaint merge validation, complaint analysis workflow, and DT fault grid verification.")
    public void runDtOutageComplaintFlowTest() {

        System.out.println("****** DT OUTAGE COMPLAINT FLOW TEST STARTED ******");

        DtOutageComplaintAutoMapPage dt = new DtOutageComplaintAutoMapPage();
     dt.launchBrowser();
   dt.  openMockServicePage();
  dt. fillComplaintData();
  dt.loginToWboms();
  dt.selectProject();
 dt.verifyLatestComplaintFromGrid();
   dt.verifyDtOutageComplaintMapping();
 dt.verifyDtFaultGridData();
 
 
 dt.  openMockServicePage();
 dt. fillComplaintData();
 dt.openWbomsPage();
 dt.selectProject();
dt.verifyLatestComplaintFromGrid();
 
dt.verifyDtFaultGridData();

        System.out.println("****** DT OUTAGE COMPLAINT FLOW TEST COMPLETED ******");
    }
}