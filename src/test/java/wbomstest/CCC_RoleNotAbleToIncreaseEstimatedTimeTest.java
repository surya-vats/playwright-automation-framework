package wbomstest;

import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.CCC_RoleNotAbleToIncreaseEstimatedTimePage;

public class CCC_RoleNotAbleToIncreaseEstimatedTimeTest extends BaseTest{

	//pre-requisites: close all DT and 11kv fault 

	@Test(priority = 0)

	public void verifyCCCisNotAbletoIncreaseTheEstimatedTime() throws Exception {

		CCC_RoleNotAbleToIncreaseEstimatedTimePage CCCRole=new CCC_RoleNotAbleToIncreaseEstimatedTimePage(page);

		CCCRole.createComplaintAPI();		

		CCCRole.selectRoleLoginAndIncreaseTheTime();

//		page.pause();

	}

	@Test(priority = 1)

	public void verifyCCCisNotAbletoDecreaseTheEstimatedTime() throws Exception {

		CCC_RoleNotAbleToIncreaseEstimatedTimePage CCCRole=new CCC_RoleNotAbleToIncreaseEstimatedTimePage(page);

//		CCCRole.createComplaintAPI();		

		CCCRole.selectRoleLoginAndDecreaseTheTime();

	}
 
}

 