
package microserviceautomationtest;

import org.testng.annotations.Test;

import microserviceautomation. CollectionPage;
import microserviceautomation.BaseTest;

public class CollectionTest  extends BaseTest {
	
	 @Test(description = "Verify Collection Flow Working Properly")
	    public void testComplaintFlow() {

		 CollectionPage coll = new CollectionPage (page);

	        coll.CollectionFlow();

	        System.out.println("========== COLLECTION COMPLAINT FLOW WORKING FINE ==========");
	    }
	}


