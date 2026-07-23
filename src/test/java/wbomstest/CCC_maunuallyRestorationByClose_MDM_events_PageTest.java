package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.CCC_maunuallyRestorationByClose_MDM_events_Page;
 

public class CCC_maunuallyRestorationByClose_MDM_events_PageTest extends BaseTest {
 
	@Test(priority = 0, description = "TC-97, TC-98")
	public void  verifyCCC_mdmEventClosure() throws InterruptedException {
		CCC_maunuallyRestorationByClose_MDM_events_Page mdmEventClosure=new CCC_maunuallyRestorationByClose_MDM_events_Page(page);
		mdmEventClosure.mdmFeederDown();

 
//		page.pause();
	}
 
 
}