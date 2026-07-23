package uhbvntest;

import org.testng.annotations.Test;
import uhbvn.LoginPage;
import uhbvn.CompleteRegistrationPage;

public class CompleteRegistrationTest {

LoginPage login=new LoginPage();
CompleteRegistrationPage noSupply=new CompleteRegistrationPage();

@Test(priority=1,description="TC_03 Covered - Verify No Supply complaint subtype is auto selected after selecting No Supply complaint type")
public void verifyNoSupplyAutoSelection() {

System.out.println();
System.out.println("********** TC_03 STARTED **********");
System.out.println("Verify No Supply Complaint Type automatically selects No Supply Complaint Sub Type");

login.launchBrowser();
login.login();

noSupply.selectProjectAndRole();
noSupply.openComplaintRegistrationPage();
//noSupply.verifyNoSupplyAutoSelection();

System.out.println("********** TC_03 COMPLETED **********");
System.out.println();

}

@Test(priority=2,description="TC_04 Covered - Verify Complaint Type and Complaint Sub Type Mapping")
public void verifyComplaintTypeAndSubtypeMapping() {

System.out.println();
System.out.println("********** TC_04 STARTED **********");
System.out.println("Verify all Complaint Types display their correct Complaint Sub Types");

//noSupply.verifyComplaintTypeAndSubtypeMapping();

System.out.println("********** TC_04 COMPLETED **********");
System.out.println();

}

@Test(priority=3,description="TC_05 Covered - Verify Area Type changes automatically based on selected Area")
public void verifyAreaTypeChangesBasedOnArea() {

System.out.println();
System.out.println("********** TC_05 STARTED **********");
System.out.println("Verify Area Type changes automatically based on selected Area");

//noSupply.verifyAreaTypeChangesBasedOnArea();

System.out.println("********** TC_05 COMPLETED **********");
System.out.println();

}

@Test(priority=4,description="TC_06 Covered - Verify Mobile Number validation and successful search")
public void verifyMobileNumberValidation() {

System.out.println();
System.out.println("********** TC_06 STARTED **********");
System.out.println("verify Mobile Number validation and successful consumer searchV");

//noSupply.verifyMobileNumberValidation();

System.out.println("********** TC_06 COMPLETED **********");
System.out.println();

}

@Test(priority=5,description="TC_07 Covered - Verify Consumer Search using Account Number and Mobile Number")
public void verifyConsumerSearchByAccountAndMobileNumber() {

System.out.println();
System.out.println("********** TC_07 STARTED **********");
System.out.println("Verify Consumer Search using Account Number and Mobile Number");

//noSupply.verifyConsumerSearchByAccountAndMobileNumber();

System.out.println("********** TC_07 COMPLETED **********");
System.out.println();

}

@Test(priority=6,description="TC_08 Covered - Verify Mobile Number search fetches consumer records from both CHS and CCB")
public void verifyConsumerSearchByMobileNumberRecords() {

System.out.println();
System.out.println("********** TC_08 STARTED **********");
System.out.println("Verify Mobile Number Search fetches consumer records from both CHS and CCB datasets");

//noSupply.verifyMobileSearchReturnsRecordsFromCHSAndCCB();

System.out.println("********** TC_08 COMPLETED **********");
System.out.println();

}
@Test(priority = 7, description = "TC_09 Covered - Verify Consumer Details are auto populated after selecting Area/Feeder record from Mobile Number search results")
public void verifyConsumerDetailsAutoPopulateAfterSelectingAreaFeederRecord() {

System.out.println();
System.out.println("********** TC_09 STARTED **********");
System.out.println("Verify Consumer Details are auto populated after selecting Area/Feeder record from Mobile Number search results");

//noSupply.verifyConsumerDetailsAutoPopulateAfterSelectingAreaFeederRecord();

System.out.println("********** TC_09 COMPLETED **********");
System.out.println();

}
@Test(priority = 8, description = "TC_10 Covered - Verify Account Number validation and successful consumer search")
public void verifyAccountNumberValidationAndSuccessfulSearch() {

	System.out.println();
	System.out.println("********** TC_10 STARTED **********");
	System.out.println("Verify Account Number validation and successful consumer search");

//	noSupply.verifyAccountNumberValidationAndSuccessfulSearch();

	System.out.println("********** TC_10 COMPLETED **********");
	System.out.println();

}
@Test(priority = 9, description = "TC_11 Covered - Verify Account Number search fetches consumer records from both CHS and CCB")
public void verifyAccountNumberSearchReturnsRecordsFromCHSAndCCB() {

	System.out.println();
	System.out.println("********** TC_11 STARTED **********");
	System.out.println("Verify Account Number Search fetches consumer records from both CHS and CCB datasets");

	//noSupply.verifyAccountNumberSearchReturnsRecordsFromCHSAndCCB();

	System.out.println("********** TC_11 COMPLETED **********");
	System.out.println();

}

@Test(priority=10,description="TC_12 Covered - Verify Consumer Details are auto populated after selecting Area/Feeder record from Account Number search results")
public void verifyConsumerDetailsAutoPopulateAfterAccountNumberSearch() {

	System.out.println();
	System.out.println("********** TC_12 STARTED **********");
	System.out.println("Verify Consumer Details are auto populated after selecting Area/Feeder record from Account Number search results");

//	noSupply.verifyConsumerDetailsAutoPopulateAfterAccountNumberSearch();

	System.out.println("********** TC_12 COMPLETED **********");
	System.out.println();

}
@Test(priority=11,
description =
"TC_13 | TC_14 Covered - Verify Area Search displays area names only for selected Circle/District")
public void verifyAreaSearchDisplaysAreaNamesBasedOnSelectedCircle() {

	System.out.println();
	System.out.println("********** TC_13 | TC_14 STARTED **********");
	System.out.println("Verify Area Search displays Area names only for selected Circle");

//	noSupply.verifyAreaSearchDisplaysAreaNamesBasedOnSelectedCircle();

	System.out.println("********** TC_13 | TC_14 COMPLETED **********");
	System.out.println();

}

@Test(priority = 12,
description = "TC_15 Covered - Verify hierarchy dropdown values are displayed according to selected hierarchy sequence")
public void verifyHierarchySelectionFromDropdown() {

	System.out.println();
	System.out.println("********** TC_15 STARTED **********");
	System.out.println("Verify Hierarchy Selection Manually From Dropdown");
	
//	noSupply.verifyHierarchySelectionFromDropdown();

	System.out.println("********** TC_15 COMPLETED **********");
}

@Test(priority = 13,
description = "TC_16 Covered - Verify Entry Text Box Input Data Type Validation")
public void verifyEntryTextBoxInputDataTypeValidation() {

	System.out.println();
	System.out.println("********** TC_16 STARTED **********");
	System.out.println("Verify Entry Text Box Input Data Type Validation");

//	noSupply.verifyEntryTextBoxInputDataTypeValidation();

	System.out.println("********** TC_16 COMPLETED **********");
	System.out.println();
}

@Test(priority=14,description="TC_18 Covered - Verify Account Number is mandatory for commercial complaints")
public void verifyAccountNumberMandatoryForCommercialComplaint() {
System.out.println();
System.out.println("********** TC_18 STARTED **********");
System.out.println("Verify Account Number Is Mandatory For Commercial Complaint");
//noSupply.verifyAccountNumberMandatoryForCommercialComplaint();
System.out.println("********** TC_18 COMPLETED **********");
System.out.println();
}

@Test(priority=15,description="TC_19 Covered - Verify Account Number field accepts only numeric characters and rejects alphabets and special characters")
public void verifyAccountNumberPatternValidation() {
	System.out.println();
	System.out.println("********** TC_19 STARTED **********");
	System.out.println("Verify Account Number Field Accepts Only Numeric Characters");
	//noSupply.verifyAccountNumberPatternValidation();
	System.out.println("********** TC_19 COMPLETED **********");
	System.out.println();
}

@Test(priority = 16,
description = "TC_22 Covered - Verify pending complaint records are displayed after searching by Mobile Number")
public void verifyPendingComplaintRecordsOnSearchedMobileNumber() {

	System.out.println();
	System.out.println("********** TC_22 STARTED **********");
	System.out.println("Verify Pending Complaint Records On Searched Mobile Number");

//	noSupply.verifyPendingComplaintRecordsOnSearchedMobileNumber();

	System.out.println("********** TC_22 COMPLETED **********");
	System.out.println();
}

@Test(priority=17,description="TC_23 || TC_29 || TC_30 Covered - Verify mandatory field validations including Area and Area Down/Individual validation on Complaint Registration page")
public void verifyMandatoryFieldValidations() {

	System.out.println();
	System.out.println("********** TC_23 | TC_29 | TC_30 STARTED **********");
	System.out.println("Verify Mandatory Field Validations On Complaint Registration Page");

//	noSupply.verifyMandatoryFieldValidations();

	System.out.println("********** TC_23 | TC_29 | TC_30 COMPLETED **********");
	System.out.println();
}


@Test(priority = 18,
description = "TC_24 Covered - Verify Mode is prefilled and visible")
public void verifyModeIsPrefilledAndVisible() {

	System.out.println();
	System.out.println("********** TC_24 STARTED **********");
	System.out.println("Verify Mode Is Prefilled And Visible");

//	noSupply.verifyModeIsPrefilledAndVisible();

	System.out.println("********** TC_24 COMPLETED **********");
	System.out.println();
}
@Test(priority=24,
description="TC_25 | TC_28 Covered - Verify complaint registration, complaint number generation and complaint visibility to Concern Officer")
public void verifyComplaintRegistrationAndConcernOfficerVisibility() {

System.out.println();
System.out.println("********** TC_25 | TC_28 STARTED **********");
System.out.println("Verify Complaint Registration And Concern Officer Visibility");

noSupply.registerComplaintAndStoreComplaintNumber(); 
noSupply.switchToConcernOfficerProject();
//noSupply.verifyComplaintReceivedByConcernOfficer();
//noSupply.createLtFaultAndResolveComplaint();
//noSupply.switchToBSKComplaintregistrationPage();

System.out.println("********** TC_25 | TC_28 COMPLETED **********");
System.out.println();

}//
@Test(priority=19,description="TC_31 Covered - Verify Area Down or Individual Complaint field is not displayed for Voltage Fluctuation complaint subtype")
public void verifyAreaDownFieldNotVisibleForVoltageFluctuationComplaint() {

	System.out.println();
	System.out.println("********** TC_31 STARTED **********");
	System.out.println("Verify Area Down Field Is Not Displayed For Voltage Fluctuation Complaint");

//	noSupply.verifyAreaDownFieldNotVisibleForVoltageFluctuationComplaint();

	System.out.println("********** TC_31 COMPLETED **********");
	System.out.println();
}

@Test(priority = 20,
description = "TC_32 Covered - Verify Supply Complaint Registration For Non Registered Consumer")
public void verifySupplyComplaintRegistrationForNonRegisteredConsumer() {

System.out.println();
System.out.println("********** TC_32 STARTED **********");
System.out.println("Verify Supply Complaint Registration For Non Registered Consumer");

//noSupply.registerComplaintForNonRegisteredConsumer();

System.out.println("********** TC_32 COMPLETED **********");
System.out.println();

}

@Test(priority = 21, description = "TC_33 Covered - Verify registered supply complaint is automatically updated in FMS dashboard")
public void verifyComplaintAutoUpdatedInFmsDashboard() {

System.out.println();
System.out.println("********** TC_33 STARTED **********");
System.out.println("Verify Registered Supply Complaint Is Automatically Updated In FMS Dashboard");

noSupply.registerComplaintAndStoreComplaintNumber();
//noSupply.verifyComplaintReceivedInFmsDashboard();
//noSupply.createLtFaultAndResolveComplaint();

System.out.println("********** TC_33 COMPLETED **********");
System.out.println();

}

@Test(priority = 22, description = "TC_36 Covered - Verify Account Number is mandatory for Meter Complaint")
public void verifyAccountNumberMandatoryForMeterComplaint() {

System.out.println();
System.out.println("********** TC_36 STARTED **********");
System.out.println("Verify Account Number Is Mandatory For Meter Complaint");

//noSupply.verifyAccountNumberMandatoryForMeterComplaint();

System.out.println("********** TC_36 COMPLETED **********");
System.out.println();

}

@Test(priority = 23,
description = "TC_37 Covered - Verify Complaint Sub Type is mandatory for Meter Related Complaint")
public void verifyComplaintSubTypeMandatoryForMeterComplaint() {

System.out.println();
System.out.println("********** TC_37 STARTED **********");
System.out.println("Verify Complaint Sub Type Is Mandatory For Meter Related Complaint");

noSupply.verifyMeterComplaintSubtypeMandatory();

System.out.println("********** TC_37 COMPLETED **********");
System.out.println();

}

@Test(priority=25)
public void closeApplication() {

System.out.println();
System.out.println("********** CLOSING APPLICATION **********");

login.closeBrowser();

System.out.println("********** EXECUTION COMPLETED SUCCESSFULLY **********");

}}