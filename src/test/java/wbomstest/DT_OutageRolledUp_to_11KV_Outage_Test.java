package wbomstest;




import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.DT_OutageRolledUp_to_11KV_Outage_Page;
 

public class DT_OutageRolledUp_to_11KV_Outage_Test extends BaseTest{
	@Test(priority = 0)
	public void VerfyDToutageRolledUp_to_11KVoutage() {
		DT_OutageRolledUp_to_11KV_Outage_Page DT_to_11Kv_rolledUp=new DT_OutageRolledUp_to_11KV_Outage_Page(page);
		DT_to_11Kv_rolledUp.loginWithCCCRole();
		DT_to_11Kv_rolledUp.CreateDT_outage("DT","GOBARDANGA", "DAMHATI 11 KV","PARUI PHE-II");
		DT_to_11Kv_rolledUp.readDT_FaultGridData();		
		DT_to_11Kv_rolledUp.CreateDT_outage("DT","GOBARDANGA", "DAMHATI 11 KV","PARUI PHE-I");
		DT_to_11Kv_rolledUp.readDT_FaultGridData();
		DT_to_11Kv_rolledUp.Create11kv_outage();
		DT_to_11Kv_rolledUp.read11KV_FaultGridData();
		DT_to_11Kv_rolledUp.roleChangetoCCC();
		DT_to_11Kv_rolledUp.DT1_RolledUpto_11KVoutage();
		DT_to_11Kv_rolledUp.DT2_RolledUpto_11KV_outage();
		DT_to_11Kv_rolledUp.roleChangetoDivisionControlRoom();
		DT_to_11Kv_rolledUp.read11KV_FaultGridData();
		DT_to_11Kv_rolledUp.roleChangetoCCC();
		DT_to_11Kv_rolledUp.readDT_FaultGridData();
	}
 
	
 
}