package wbomstest;

import org.testng.annotations.Test;

import wboms.FaultDashboardPage;
import wboms.LoginPage;

public class FaultDashboardTest {


	@Test(priority = 1,
			description = "  TC-76 || TC-77 || TC-78 || TC-80 Covered - Verify that the Confirmed Fault dashboard counts for 33KV, 11KV, DT and LT faults match the corresponding fault records displayed in the outage grid when the Confirmed Fault filter is selected.")public void verifyConfirmedFaultDashboard() {

System.out.println();
System.out.println("========== CONFIRMED FAULT DASHBOARD VALIDATION STARTED ==========");

LoginPage login=new LoginPage();
login.launchBrowser();
login.login();

FaultDashboardPage faultDashboard=new FaultDashboardPage();

faultDashboard.selectProject();
System.out.println();
System.out.println("========== TC-76 CONFIRMED FAULT VALIDATION ==========");

faultDashboard.readFaultCounts("CONFIRMED FAULT");

faultDashboard.validateThirtyThreeKvFaultCountAgainstGrid();
faultDashboard.validateElevenKvFaultCountAgainstGrid();
faultDashboard.validateDtFaultCountAgainstGrid();
faultDashboard.validateLtFaultCountAgainstGrid(); 

System.out.println(); 
System.out.println("========== TC-77 UNASSIGNED FAULT VALIDATION ==========");

faultDashboard.selectUnassignedFault();
faultDashboard.readFaultCounts("UNASSIGNED FAULT");

faultDashboard.validateThirtyThreeKvFaultCountAgainstGrid();
faultDashboard.validateElevenKvFaultCountAgainstGrid();
faultDashboard.validateDtFaultCountAgainstGrid();
faultDashboard.validateLtFaultCountAgainstGrid();

System.out.println();
System.out.println("========== TC-78 FAULT LOCATE PENDING VALIDATION ==========");

faultDashboard.selectFaultLocatePending();
faultDashboard.readFaultCounts("FAULT LOCATE PENDING");

faultDashboard.validateThirtyThreeKvFaultCountAgainstGrid();
faultDashboard.validateElevenKvFaultCountAgainstGrid();
faultDashboard.validateDtFaultCountAgainstGrid();
faultDashboard.validateLtFaultCountAgainstGrid();


System.out.println(); 
System.out.println("========== CONFIRMED FAULT DASHBOARD VALIDATION COMPLETED ==========");
System.out.println();
}}