
package wbomstest;
import org.testng.annotations.Test;
import wboms.MockServicePage;
import wboms.ComplaintGridPage;
import wboms.CrewAssignPage;
import wboms.CrewCompleteProcessPage;
public class CrewCompleteProcessTest {
@Test ( priority = 1,description = "Validate end-to-end crew completion process including complaint creation, complaint assignment, crew allocation,"
		+ " latest complaint verification, and crew completion workflow validation.")
public void runCrewCompleteProcessTest() {
System.out.println("****** CREW COMPLETE PROCESS TEST STARTED ******");

MockServicePage mock=new MockServicePage();
mock.completeComplaintFlow();

ComplaintGridPage grid=new ComplaintGridPage();
grid.setUp();
grid.selectProject();
grid.verifyLatestComplaintFromGrid();

CrewAssignPage crewAssign=new CrewAssignPage(grid.page);
crewAssign.assignCrewToComplaint();
grid.verifyLatestComplaintFromGrid();


CrewCompleteProcessPage crewProcess=new CrewCompleteProcessPage(grid.page);
crewProcess.startCrewCompleteProcess();

System.out.println("****** CREW COMPLETE PROCESS TEST COMPLETED ******");
System.out.println();

}
}