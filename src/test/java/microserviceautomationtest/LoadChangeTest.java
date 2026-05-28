package microserviceautomationtest;




import org.testng.Assert;
import org.testng.annotations.Test;
import microserviceautomation.BaseTest;
import microserviceautomation.LoadChangePage;


public class  LoadChangeTest extends BaseTest {

	@Test(description = "Verify Complaint load change Flow Working Properly")
	public void testComplaintFlow() {

		LoadChangePage LoadChange =  new LoadChangePage(page);

	    LoadChange.performLoadChangeFlow();

	    System.out.println("========== LOAD CHANGE COMPLAINT FLOW WORKING FINE ==========");
	}
}