package wbomstest;
import org.testng.annotations.Test;
import wboms.MockServicePage;
import wboms.ComplaintGridPage;

public class ComplaintFlowTest {

@Test
public void runComplaintFlow() {

MockServicePage mock=new MockServicePage();

mock.completeComplaintFlow();

ComplaintGridPage grid=new ComplaintGridPage();

grid.setUp();
grid.selectProject();

grid.verifyLatestComplaintFromGrid();
//grid.page.pause();

grid.tearDown();

}

}