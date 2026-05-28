package wbomstest;

import org.testng.annotations.Test;

import wboms.MockServicePage;
import wboms.ComplaintGridPage;
import wboms.CrewAssignPage;

public class CrewAssignmentFlowTest {

    @Test
    public void runCrewAssignmentFlow() {

   

       MockServicePage mock = new MockServicePage();

       mock.completeComplaintFlow();



    

        ComplaintGridPage grid = new ComplaintGridPage();

        grid.setUp();
        grid. selectProject();
        grid.verifyLatestComplaintFromGrid();


        CrewAssignPage crew = new CrewAssignPage(grid.page);
        crew.assignCrewToComplaint();


       grid.verifyLatestComplaintFromGrid();
        grid.tearDown();
    }
}