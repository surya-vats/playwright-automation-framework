package wbomstest;



import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.HTcomplaintClosureByConsumerSideIssueActionPage;
 

 
public class HTcomplaintClosureByConsumerSideIssueActionTest extends BaseTest{

	//pre-requisites: close all 11kv fault

	@Test(priority = 0, description = "TC-11, created HT complaint and and check it is available in the al comaplint grid")

	public void verifyHTComplaintsCreatedByAPI() {

		HTcomplaintClosureByConsumerSideIssueActionPage ht_Complaint=new HTcomplaintClosureByConsumerSideIssueActionPage(page);

		try {

			ht_Complaint.createComplaintAPI();

		} catch (InterruptedException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		}

//		page.pause();


	}
 
	}

 