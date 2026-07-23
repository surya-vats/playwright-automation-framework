package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.outageCreation11kvByDivisionControlRoomPage;
 

 
public class outageCreation11kvByDivisionControlRoomTest extends BaseTest{

	@Test(priority = 0,description = "TC-57, TC-61, TC-62")//must not exist DAMHATI fault

	public void outageCreation_11kv_By_Division() throws InterruptedException {		

	outageCreation11kvByDivisionControlRoomPage outage=new outageCreation11kvByDivisionControlRoomPage(page);

	outage.outageCreation11kv();	

//	id="btncap139254"


	}

}

 