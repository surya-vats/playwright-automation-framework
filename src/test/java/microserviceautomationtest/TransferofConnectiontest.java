
package microserviceautomationtest;

import org.testng.Assert;
import org.testng.annotations.Test;
import microserviceautomation.BaseTest;
import microserviceautomation.Transferofconnectionpage;
import microserviceautomation.UIActions;

public class TransferofConnectiontest extends BaseTest {

	@Test(description = "Verify Complaint load change Flow Working Properly")
	public void testComplaintFlow() {

	    Transferofconnectionpage transfer =  new Transferofconnectionpage(page);

	    transfer.performTransferConnectionFlow();

	    System.out.println("========== TRANSFER OF CONNECTION COMPLAINT FLOW WORKING FINE ==========");
	}
}