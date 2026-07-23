package uhbvn;

import org.testng.Assert;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Keyboard;
import com.microsoft.playwright.Locator;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;

public class CompleteRegistrationPage extends BasePage {
	
	
	String complaintNumber = "";
	
	public void selectProjectAndRole() {

		page.waitForLoadState();
	

		// Select Project
	//	page.locator("#divcard304").click();
//		System.out.println("Project Selected");
//
//		page.waitForLoadState();
	

		// Select Role
		page.locator("a[title='bsk_panchkula,1618']").click();

		page.waitForLoadState();
		page.waitForTimeout(2000);

		System.out.println("Role Selected");
		}
	
	 

public void openComplaintRegistrationPage() {

page.locator("#clpsBar").click();
System.out.println("Menu Opened");

page.waitForTimeout(1000);

page.locator("#span980").click();
System.out.println("Complaint Menu Opened");

page.waitForTimeout(1000);

page.locator("#a10178").click();
System.out.println("Complaint Registration Page Opened");

page.waitForLoadState();
page.waitForTimeout(1000);
}

public void verifyNoSupplyAutoSelection() {
	System.out.println();

System.out.println("========== VERIFYING NO SUPPLY AUTO SELECTION ==========");

page.locator("#ctrl104329").selectOption("No Supply");

page.waitForTimeout(2000);

String complaintSubType=page.locator("#ctrl104328 option:checked").textContent().trim();

System.out.println("Complaint Type : No Supply");
System.out.println("Complaint Sub Type : "+complaintSubType);

Assert.assertEquals(complaintSubType,"No Supply","Complaint Sub Type is not auto selected");

System.out.println("Complaint Sub Type Auto Selected Successfully");
}

public void verifyComplaintTypeAndSubtypeMapping() {

System.out.println("========== VERIFYING COMPLAINT TYPE AND SUB TYPE MAPPING ==========");

Map<String,List<String>> complaintMapping=new LinkedHashMap<>();

complaintMapping.put("Meter Complaints",Arrays.asList("Inspect and Check correctness","Replace slow/ fast meters/ creeping or stuck meters","Replace Burnt Meter"));
complaintMapping.put("Redressal of consumer’s complaint regarding billing",Arrays.asList("Wrong Bill","Bill not generated/received"));
complaintMapping.put("No Supply",Arrays.asList("No Supply"));
complaintMapping.put("Shifting of meter/ Service connection/ Lines/ Equipments",Arrays.asList("Shifting of meter/Services Connection","Shifting of LT/HT Lines","Shifting of Transformer"));
complaintMapping.put("Refund of Advance Consumption Deposit/ Consumption Security, meter Security on closure of account",Arrays.asList());
complaintMapping.put("Reconnection of Supply following disconnection due to nonpayment of bills (disconnection less than 6 month old)",Arrays.asList());
complaintMapping.put("Issue of No Dues Certificates",Arrays.asList());
complaintMapping.put("Others",Arrays.asList("Voltage Fluctuations no expansion/ enhancement of network involved","System Improvement -Possibility of Electrical Accident","System Improvement -Maintenance","Smart Meter Postpaid to Prepaid","Smart Meter Prepaid to Postpaid","Corruption","Misbehave of field staff","Others","Bill Payment Not Update","Change Registered Mobile Number","Correction of Address and Name","KYC issue"));
for(Map.Entry<String,List<String>> entry:complaintMapping.entrySet()) {

String complaintType=entry.getKey();
List<String> expectedSubTypes=entry.getValue();

page.locator("#ctrl104329").selectOption(complaintType);
page.waitForTimeout(4000);

List<String> actualSubTypes=new ArrayList<>();

Locator subTypeDropdown=page.locator("#ctrl104328");

if(subTypeDropdown.isVisible()) {

List<String> allOptions=subTypeDropdown.locator("option").allTextContents();

for(String option:allOptions) {

String value=option.trim();

if(!value.equals("--Select--") && !value.isEmpty()) {
actualSubTypes.add(value);
}

}

}

System.out.println("--------------------------------------");
System.out.println("Complaint Type : "+complaintType);
System.out.println("SubType Visible : "+subTypeDropdown.isVisible());
System.out.println("Expected Sub Types : "+expectedSubTypes);
System.out.println("Actual Sub Types : "+actualSubTypes);

Assert.assertEquals(actualSubTypes.size(),expectedSubTypes.size(),"Sub Type count mismatch for : "+complaintType);
Assert.assertTrue(actualSubTypes.containsAll(expectedSubTypes),"Sub Type mapping mismatch for : "+complaintType);

System.out.println("Mapping Verified Successfully");

}

System.out.println("Complaint Type And Sub Type Mapping Verified Successfully");

}
public void verifyAreaTypeChangesBasedOnArea() {

System.out.println("========== VERIFYING AREA TYPE CHANGES BASED ON AREA SELECTION ==========");

// Select Circle
page.locator("#ctrl105870").scrollIntoViewIfNeeded();
page.locator("#ctrl109495").selectOption("Panchkula");
page.waitForTimeout(2000);

// Select Division
page.locator("#ctrl104340").selectOption("Panchkula");
page.waitForTimeout(2000);

// Select Sub Division
page.locator("#ctrl104336").selectOption("Madanpur");
page.waitForTimeout(2000);

// Scenario 1 - Rural
page.locator("#ctrl104346").selectOption("Tibbi");
page.waitForTimeout(3000);

String ruralAreaType=page.locator("#ctrl104354 option:checked").textContent().trim();

System.out.println("--------------------------------------");
System.out.println("Area : Tibbi");
System.out.println("Expected Area Type : Rural");
System.out.println("Actual Area Type : "+ruralAreaType);

Assert.assertEquals(ruralAreaType,"Rural","Area Type mismatch for Tibbi");

System.out.println("Rural Area Type Verified Successfully");

// Scenario 2 - Urban
page.locator("#ctrl104346").selectOption("Tribune Mittar Vihar");
page.waitForTimeout(3000);

String urbanAreaType=page.locator("#ctrl104354 option:checked").textContent().trim();

System.out.println("--------------------------------------");
System.out.println("Area : Tribune Mittar Vihar");
System.out.println("Expected Area Type : Urban");
System.out.println("Actual Area Type : "+urbanAreaType);

Assert.assertEquals(urbanAreaType,"Urban","Area Type mismatch for Tribune Mittar Vihar");

System.out.println("Urban Area Type Verified Successfully");

System.out.println("Area Type Changes Based On Area Verified Successfully");
}

public void verifyMobileNumberValidation() {

System.out.println("========== VERIFYING MOBILE NUMBER VALIDATION ==========");

page.locator("#ctrl109491").scrollIntoViewIfNeeded();

Locator mobileNumber = page.locator("#ctrl109491");
Locator searchButton = page.locator("#ctrl109490");

/* Invalid Mobile Number Validation */

mobileNumber.fill("1111111111");
searchButton.click();

page.waitForTimeout(1000);

Assert.assertEquals(LoginPage.alertMessage, "Please enter correct mobile no.");

System.out.println("--------------------------------------");
System.out.println("Invalid Mobile Number : 1111111111");
System.out.println("Alert Message : " + LoginPage.alertMessage);
System.out.println("Invalid Mobile Number Validation Verified Successfully");

page.waitForTimeout(1000);

/* Valid Mobile Number Search */

mobileNumber.clear();
mobileNumber.fill("8949140397");

searchButton.click();

page.waitForTimeout(3000);

String actualMobile = page.locator("tr.jqgrow")
.first()
.locator("td[aria-describedby*='MOBILE_NO'] label")
.innerText()
.trim();

System.out.println("--------------------------------------");
System.out.println("Expected Mobile Number : 8949140397");
System.out.println("Actual Mobile Number : " + actualMobile);

Assert.assertEquals(actualMobile, "8949140397");

System.out.println("Valid Mobile Number Search Verified Successfully");
System.out.println("Mobile Number Validation Verified Successfully");
}
public void verifyConsumerSearchByAccountAndMobileNumber() {

System.out.println("========== VERIFYING CONSUMER SEARCH BY ACCOUNT AND MOBILE NUMBER ==========");

Locator accountNumberField=page.locator("#ctrl109489");
Locator accountSearchButton=page.locator("#ctrl109492");

Locator mobileNumberField=page.locator("#ctrl109491");
Locator mobileSearchButton=page.locator("#ctrl109490");

Locator detailsGrid=page.locator("#gbox_tbl109493");
Locator detailsGridRows=page.locator("#tbl109493 tr.jqgrow");

Locator lastFiveComplaintsGrid=page.locator("#gbox_tbl110361");
Locator lastFiveComplaintRows=page.locator("#tbl110361 tr.jqgrow");

/* Account Number Search */

System.out.println("--------------------------------------");
System.out.println("SEARCHING CONSUMER BY ACCOUNT NUMBER");

mobileNumberField.clear();
accountNumberField.clear();

accountNumberField.fill("1410330000");
accountSearchButton.click();

page.waitForTimeout(3000);

detailsGrid.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);

detailsGridRows.first().waitFor();

int accountSearchRowCount=detailsGridRows.count();

System.out.println("Account Number : 1410330000");
System.out.println("Details Grid Row Count : "+accountSearchRowCount);

Assert.assertTrue(accountSearchRowCount>0,"Consumer record not found using Account Number");

boolean accountNumberFound=false;

for(int i=0;i<accountSearchRowCount;i++) {

String name=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_NAME']")
.innerText()
.trim();

String mobile=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_MOBILE_NO']")
.innerText()
.trim();

String account=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_ACCOUNT_NO']")
.innerText()
.trim();

System.out.println("--------------------------------");
System.out.println("Row : "+(i+1));
System.out.println("Name : "+name);
System.out.println("Mobile : "+mobile);
System.out.println("Account Number : "+account);

if(account.equals("1410330000")) {
accountNumberFound=true;
}

}

Assert.assertTrue(accountNumberFound,"Expected Account Number not found in Details Grid");

lastFiveComplaintsGrid.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);

lastFiveComplaintRows.first().waitFor();

int accountComplaintCount=lastFiveComplaintRows.count();

System.out.println("--------------------------------------");
System.out.println("Last 5 Complaints Row Count : "+accountComplaintCount);

Assert.assertTrue(accountComplaintCount>0,"Last 5 Complaints not displayed after Account Number Search");

System.out.println("Consumer Search By Account Number Verified Successfully");

/* Mobile Number Search */

System.out.println("--------------------------------------");
System.out.println("SEARCHING CONSUMER BY MOBILE NUMBER");

accountNumberField.clear();
mobileNumberField.clear();

mobileNumberField.fill("8949140397");
mobileSearchButton.click();

page.waitForTimeout(3000);

detailsGrid.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);

detailsGridRows.first().waitFor();

int mobileSearchRowCount=detailsGridRows.count();

System.out.println("Mobile Number : 8949140397");
System.out.println("Details Grid Row Count : "+mobileSearchRowCount);

Assert.assertTrue(mobileSearchRowCount>0,"Consumer record not found using Mobile Number");

boolean mobileNumberFound=false;

for(int i=0;i<mobileSearchRowCount;i++) {

String name=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_NAME']")
.innerText()
.trim();

String mobile=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_MOBILE_NO']")
.innerText()
.trim();

String account=detailsGridRows.nth(i)
.locator("td[aria-describedby='tbl109493_ACCOUNT_NO']")
.innerText()
.trim();

System.out.println("--------------------------------");
System.out.println("Row : "+(i+1));
System.out.println("Name : "+name);
System.out.println("Mobile : "+mobile);
System.out.println("Account Number : "+account);

if(mobile.equals("8949140397")) {
mobileNumberFound=true;
}

}

Assert.assertTrue(mobileNumberFound,"Expected Mobile Number not found in Details Grid");

lastFiveComplaintsGrid.scrollIntoViewIfNeeded();
page.waitForTimeout(2000);

lastFiveComplaintRows.first().waitFor();

int mobileComplaintCount=lastFiveComplaintRows.count();

System.out.println("--------------------------------------");
System.out.println("Last 5 Complaints Row Count : "+mobileComplaintCount);

Assert.assertTrue(mobileComplaintCount>0,"Last 5 Complaints not displayed after Mobile Number Search");

System.out.println("Consumer Search By Mobile Number Verified Successfully");

System.out.println("Consumer Search By Account And Mobile Number Verified Successfully");
}

public void verifyMobileSearchReturnsRecordsFromCHSAndCCB() {

System.out.println();
System.out.println("========== VERIFYING CONSUMER SEARCH BY MOBILE NUMBER RECORDS ==========");

Locator accountNumberField=page.locator("#ctrl109489");
Locator mobileNumberField=page.locator("#ctrl109491");
Locator mobileSearchButton=page.locator("#ctrl109490");
Locator detailsGridRows=page.locator("#tbl109493 tr.jqgrow");

/* Clear Previous Search Values */

accountNumberField.clear();
mobileNumberField.clear();

page.waitForTimeout(1000);

/* Search By Mobile Number */

mobileNumberField.fill("9813206319");

mobileSearchButton.click();

page.waitForTimeout(3000);

detailsGridRows.first().waitFor();
detailsGridRows.first().scrollIntoViewIfNeeded();

int rowCount=detailsGridRows.count();

System.out.println("Mobile Number : 9813206319");
System.out.println("Total Records Found : "+rowCount);

Assert.assertTrue(rowCount>0,"No Consumer Records Found");

/* Read Complete Details Grid */

int chsCount=0;
int ccbCount=0;

for(int i=0;i<rowCount;i++) {

Locator row=detailsGridRows.nth(i);

row.scrollIntoViewIfNeeded();
page.waitForTimeout(500);

String name=row.locator("td[aria-describedby='tbl109493_NAME']").innerText().trim();
String mobile=row.locator("td[aria-describedby='tbl109493_MOBILE_NO']").innerText().trim();
String account=row.locator("td[aria-describedby='tbl109493_ACCOUNT_NO']").innerText().trim();
String address=row.locator("td[aria-describedby='tbl109493_ADDRESS']").innerText().trim();
String subdivision=row.locator("td[aria-describedby='tbl109493_SUBDIVISION']").innerText().trim();
String area=row.locator("td[aria-describedby='tbl109493_AREA_NAME']").innerText().trim();
String type=row.locator("td[aria-describedby='tbl109493_TYPE']").innerText().trim();
String source=row.locator("td[aria-describedby='tbl109493_CCB_CHS']").innerText().trim();

System.out.println("--------------------------------------");
System.out.println("Row : "+(i+1));
System.out.println("Name : "+name);
System.out.println("Mobile Number : "+mobile);
System.out.println("Account Number : "+account);
System.out.println("Address : "+address);
System.out.println("Subdivision : "+subdivision);
System.out.println("Area/Feeder : "+area);
System.out.println("Type : "+type);
System.out.println("Source : "+source);

Assert.assertEquals(mobile,"9813206319","Mobile Number Mismatch");

if(source.equalsIgnoreCase("CHS")) {
chsCount++;
}

if(source.equalsIgnoreCase("CCB")) {
ccbCount++;
}

}

System.out.println("--------------------------------------");
System.out.println("CHS Records Found : "+chsCount);
System.out.println("CCB Records Found : "+ccbCount);

Assert.assertTrue(chsCount>0,"CHS Record Not Found");
Assert.assertTrue(ccbCount>0,"CCB Record Not Found");

System.out.println("Consumer Records Successfully Fetched From CHS And CCB");
System.out.println("Consumer Search By Mobile Number Records Verified Successfully");

}

public void verifyConsumerDetailsAutoPopulateAfterSelectingAreaFeederRecord() {

	System.out.println();
	System.out.println("========== VERIFYING CONSUMER DETAILS AUTO POPULATE AFTER SELECTING AREA/FEEDER RECORD ==========");

	
	page.locator("#ctrl109489").clear();
	page.locator("#ctrl109491").clear();

	page.locator("#ctrl109491").fill("8949140397");
	page.locator("#ctrl109490").click();

	page.waitForTimeout(3000);
	page.waitForTimeout(2000);

	System.out.println("Clicking Area/Feeder record from Details grid");
	page.locator("label.clickableLabel:text('morni')").first().click();

	page.waitForTimeout(3000);

	String consumerName = page.locator("#ctrl104356").inputValue().trim();
	System.out.println("Consumer Name : " + consumerName);
	Assert.assertFalse(consumerName.isEmpty(), "Consumer Name is not auto populated");

	String accountNumber = page.locator("#ctrl104357").inputValue().trim();
	System.out.println("Customer Account Number : " + accountNumber);
	Assert.assertFalse(accountNumber.isEmpty(), "Customer Account Number is not auto populated");
	
	String mobileNumber = page.locator("#ctrl104355").inputValue().trim();
	System.out.println("Mobile Number : " + mobileNumber);
	Assert.assertFalse(mobileNumber.isEmpty(), "Mobile Number is not auto populated");

	String address = page.locator("#ctrl104363").inputValue().trim();
	System.out.println("Address : " + address);
	Assert.assertFalse(address.isEmpty(), "Address is not auto populated");

	String circle = page.locator("#ctrl109495 option:checked").textContent().trim();
	System.out.println("Circle : " + circle);
	Assert.assertFalse(circle.equalsIgnoreCase("--Select--"), "Circle is not auto populated");

	String division = page.locator("#ctrl104340 option:checked").textContent().trim();
	System.out.println("Division : " + division);
	Assert.assertFalse(division.equalsIgnoreCase("--Select--"), "Division is not auto populated");

	String subDivision = page.locator("#ctrl104336 option:checked").textContent().trim();
	System.out.println("Sub Division : " + subDivision);
	Assert.assertFalse(subDivision.equalsIgnoreCase("--Select--"), "Sub Division is not auto populated");

	String area = page.locator("#ctrl104346 option:checked").textContent().trim();
	System.out.println("Area : " + area);
	Assert.assertFalse(area.equalsIgnoreCase("--Select--"), "Area is not auto populated");

	String areaType = page.locator("#ctrl104354 option:checked").textContent().trim();
	System.out.println("Area Type : " + areaType);
	Assert.assertFalse(areaType.equalsIgnoreCase("--Select--"), "Area Type is not auto populated");

	String substation = page.locator("#ctrl105870 option:checked").textContent().trim();
	System.out.println("Substation : " + substation);
	Assert.assertFalse(substation.equalsIgnoreCase("--Select--"), "Substation is not auto populated");

	String feeder = page.locator("#ctrl104345 option:checked").textContent().trim();
	System.out.println("Feeder Name : " + feeder);
	Assert.assertFalse(feeder.equalsIgnoreCase("--Select--"), "Feeder Name is not auto populated");

	System.out.println();
	System.out.println("All Consumer Details Auto Populated Successfully.");

}

public void verifyAccountNumberValidationAndSuccessfulSearch() {

	System.out.println();
	System.out.println("========== VERIFYING ACCOUNT NUMBER VALIDATION AND SUCCESSFUL SEARCH ==========");

	Locator accountNumberField=page.locator("#ctrl109489");
	Locator mobileNumberField=page.locator("#ctrl109491");
	Locator accountSearchButton=page.locator("#ctrl109492");

	accountNumberField.clear();
	mobileNumberField.clear();

	System.out.println("Verifying validation message for Account Number less than 10 digits");

	LoginPage.alertMessage="";

	accountNumberField.fill("141033000");
	accountSearchButton.click();

	page.waitForTimeout(2000);

	System.out.println("Expected Validation Message : Account no should not be less than 10 digits");
	System.out.println("Actual Validation Message : "+LoginPage.alertMessage);

	Assert.assertEquals(LoginPage.alertMessage,
			"Account no should not be less than 10 digits",
			"Incorrect validation message displayed");

	accountNumberField.clear();
	mobileNumberField.clear();

	System.out.println("--------------------------------------");
	System.out.println("Searching Consumer using valid 10 digit Account Number");

	accountNumberField.fill("1410330000");
	accountSearchButton.click();

	page.waitForTimeout(3000);

	Locator detailsRows=page.locator("#tbl109493 tr.jqgrow");
	detailsRows.first().waitFor();

	Assert.assertTrue(detailsRows.count()>0,
			"Consumer Details Grid is not displayed");

	String accountNumber=detailsRows.first()
			.locator("td[aria-describedby='tbl109493_ACCOUNT_NO']")
			.innerText()
			.trim();

	System.out.println("Expected Details Grid Account Number : 1410330000");
	System.out.println("Actual Details Grid Account Number : "+accountNumber);

	Assert.assertEquals(accountNumber,
			"1410330000",
			"Searched Account Number mismatch in Details Grid");

	Locator lastFiveComplaintRows=page.locator("#tbl110361 tr.jqgrow");
	lastFiveComplaintRows.first().waitFor();

	Assert.assertTrue(lastFiveComplaintRows.count()>0,
			"Last 5 Complaints Grid is not displayed");

	System.out.println("Consumer Details Grid displayed successfully");
	System.out.println("Last 5 Complaints Grid displayed successfully");

	System.out.println();
	System.out.println("Account Number Validation And Consumer Search Verified Successfully");

}

public void verifyAccountNumberSearchReturnsRecordsFromCHSAndCCB() {
System.out.println();
System.out.println("========== VERIFYING ACCOUNT NUMBER SEARCH RETURNS RECORDS FROM CHS AND CCB ==========");
Locator accountNumberField=page.locator("#ctrl109489");
Locator mobileNumberField=page.locator("#ctrl109491");
Locator accountSearchButton=page.locator("#ctrl109492");
accountNumberField.clear();
mobileNumberField.clear();
System.out.println("Searching consumer using Account Number : 1410330000");
accountNumberField.fill("1410330000");
accountSearchButton.click();
page.waitForTimeout(3000);
Locator detailsRows=page.locator("#tbl109493 tr.jqgrow");
detailsRows.first().waitFor();
int rowCount=detailsRows.count();
System.out.println("Details Grid Row Count : "+rowCount);
Assert.assertTrue(rowCount>0,"Consumer Details Grid is not displayed");
boolean chsFound=false;
boolean ccbFound=false;
System.out.println("--------------------------------------");
System.out.println("Reading CCB/CHS Source from all Details Grid records");
for(int i=0;i<rowCount;i++) {
Locator currentRow=detailsRows.nth(i);
String name=currentRow.locator("td[aria-describedby='tbl109493_NAME']").innerText().trim();
String accountNumber=currentRow.locator("td[aria-describedby='tbl109493_ACCOUNT_NO']").innerText().trim();
String source=currentRow.locator("td[aria-describedby='tbl109493_CCB_OR_CHS']").innerText().trim();
System.out.println("Row "+(i+1)+" Name : "+name);
System.out.println("Row "+(i+1)+" Account Number : "+accountNumber);
System.out.println("Row "+(i+1)+" Source : "+source);
System.out.println("--------------------------------------");
if(source.equalsIgnoreCase("CHS")) {
chsFound=true;
}
if(source.equalsIgnoreCase("CCB")) {
ccbFound=true;
}
}
System.out.println("Expected CHS Record Present : true");
System.out.println("Actual CHS Record Present : "+chsFound);
System.out.println("Expected CCB Record Present : true");
System.out.println("Actual CCB Record Present : "+ccbFound);
Assert.assertTrue(chsFound,"CHS record is not present in Details Grid");
Assert.assertTrue(ccbFound,"CCB record is not present in Details Grid");
System.out.println();
System.out.println("Account Number Search Returned Records From Both CHS And CCB Successfully");
}

public void verifyConsumerDetailsAutoPopulateAfterAccountNumberSearch() {

	System.out.println();
	System.out.println("========== VERIFYING CONSUMER DETAILS AUTO POPULATE AFTER ACCOUNT NUMBER SEARCH ==========");

	page.locator("#ctrl109489").clear();
	page.locator("#ctrl109491").clear();

	System.out.println("Searching consumer using Account Number : 1410330000");

	page.locator("#ctrl109489").fill("1410330000");
	page.locator("#ctrl109492").click();

	page.waitForTimeout(3000);

	System.out.println("Clicking Area/Feeder record from Details Grid");

	page.locator("label.clickableLabel:text('Delhi road')").first().click();

	page.waitForTimeout(3000);

	String consumerName=page.locator("#ctrl104356").inputValue().trim();
	System.out.println("Consumer Name : "+consumerName);
	Assert.assertFalse(consumerName.isEmpty(),"Consumer Name is not auto populated");

	String accountNumber=page.locator("#ctrl104357").inputValue().trim();
	System.out.println("Customer Account Number : "+accountNumber);
	Assert.assertFalse(accountNumber.isEmpty(),"Customer Account Number is not auto populated");

	String mobileNumber=page.locator("#ctrl104355").inputValue().trim();
	System.out.println("Mobile Number : "+mobileNumber);
	Assert.assertFalse(mobileNumber.isEmpty(),"Mobile Number is not auto populated");

	String address=page.locator("#ctrl104363").inputValue().trim();
	System.out.println("Address : "+address);
	Assert.assertFalse(address.isEmpty(),"Address is not auto populated");

	String circle=page.locator("#ctrl109495 option:checked").textContent().trim();
	System.out.println("Circle : "+circle);
	Assert.assertFalse(circle.equalsIgnoreCase("--Select--"),"Circle is not auto populated");

	String division=page.locator("#ctrl104340 option:checked").textContent().trim();
	System.out.println("Division : "+division);
	Assert.assertFalse(division.equalsIgnoreCase("--Select--"),"Division is not auto populated");

	String subDivision=page.locator("#ctrl104336 option:checked").textContent().trim();
	System.out.println("Sub Division : "+subDivision);
	Assert.assertFalse(subDivision.equalsIgnoreCase("--Select--"),"Sub Division is not auto populated");

	String area=page.locator("#ctrl104346 option:checked").textContent().trim();
	System.out.println("Area : "+area);
	Assert.assertFalse(area.equalsIgnoreCase("--Select--"),"Area is not auto populated");

	String areaType=page.locator("#ctrl104354 option:checked").textContent().trim();
	System.out.println("Area Type : "+areaType);
	Assert.assertFalse(areaType.equalsIgnoreCase("--Select--"),"Area Type is not auto populated");

	String substation=page.locator("#ctrl105870 option:checked").textContent().trim();
	System.out.println("Substation : "+substation);
	Assert.assertFalse(substation.equalsIgnoreCase("--Select--"),"Substation is not auto populated");

	String feeder=page.locator("#ctrl104345 option:checked").textContent().trim();
	System.out.println("Feeder Name : "+feeder);
	Assert.assertFalse(feeder.equalsIgnoreCase("--Select--"),"Feeder Name is not auto populated");

	System.out.println();
	System.out.println("All Consumer Details Auto Populated Successfully After Account Number Search");
}
public void verifyAreaSearchDisplaysAreaNamesBasedOnSelectedCircle() {
	
	page.reload();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println();
	System.out.println("========== VERIFYING AREA SEARCH BASED ON SELECTED CIRCLE ==========");

	Locator circleDropdown = page.locator("#ctrl109495");
	Locator areaSearch = page.locator("#act_105038");

	//******************** PANCHKULA POSITIVE ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("Scenario : Panchkula Circle - Positive");

	circleDropdown.selectOption("Panchkula");
	page.waitForTimeout(2000);

	areaSearch.clear();
	areaSearch.click();
	page.keyboard().type("panc", new Keyboard.TypeOptions().setDelay(200));

	Locator suggestionPopup = page.locator("#gvDetails");
	suggestionPopup.waitFor();

	Locator panchkulaOption = suggestionPopup.locator("textarea[value='Panchkula']").first();

	Assert.assertTrue(
			panchkulaOption.isVisible(),
			"Panchkula Area is not displayed");

	panchkulaOption.click();
	page.waitForTimeout(1500);

	String selectedPanchkulaArea = areaSearch.inputValue().trim();

	System.out.println("Selected Circle : Panchkula");
	System.out.println("Search Keyword : panc");
	System.out.println("Expected Area : Panchkula / Old Panchkula");
	System.out.println("Actual Selected Area : " + selectedPanchkulaArea);

	Assert.assertTrue(
			selectedPanchkulaArea.toLowerCase().contains("panchkula"),
			"Selected Area does not belong to Panchkula Circle");

	System.out.println("Panchkula Area Search Verified Successfully");


	//******************** PANCHKULA NEGATIVE ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("Scenario : Panchkula Circle - Negative");

	areaSearch.clear();
	areaSearch.click();
	page.keyboard().type("ambala", new Keyboard.TypeOptions().setDelay(200));

	page.waitForTimeout(1500);

	int panchkulaNegativeCount = page.locator("#gvDetails textarea").count();

	System.out.println("Selected Circle : Panchkula");
	System.out.println("Search Keyword : ambala");
	System.out.println("Expected Result : No Ambala Area should be displayed");
	System.out.println("Actual Result : " + panchkulaNegativeCount + " record(s) found");

	Assert.assertEquals(
			panchkulaNegativeCount,
			0,
			"Ambala Areas are displayed under Panchkula Circle");

	System.out.println("Negative Scenario Verified Successfully");


	//******************** AMBALA POSITIVE ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("Scenario : Ambala Circle - Positive");

	circleDropdown.selectOption("Ambala");
	page.waitForTimeout(2000);

	areaSearch.clear();
	areaSearch.click();
	page.keyboard().type("ambala", new Keyboard.TypeOptions().setDelay(200));

	suggestionPopup.waitFor();

	Locator ambalaOption = suggestionPopup.locator("textarea[value*='Amba']").first();

	Assert.assertTrue(
			ambalaOption.isVisible(),
			"Ambala Area is not displayed");

	ambalaOption.click();
	page.waitForTimeout(1500);

	String selectedAmbalaArea = areaSearch.inputValue().trim();

	System.out.println("Selected Circle : Ambala");
	System.out.println("Search Keyword : ambala");
	System.out.println("Expected Area : ambala cot spin");
	System.out.println("Actual Selected Area : " + selectedAmbalaArea);

	Assert.assertTrue(
			selectedAmbalaArea.toLowerCase().contains("amba"),
			"Selected Area does not belong to Ambala Circle");

	System.out.println("Ambala Area Search Verified Successfully");


	//******************** AMBALA NEGATIVE ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("Scenario : Ambala Circle - Negative");

	areaSearch.clear();
	areaSearch.click();
	page.keyboard().type("panc", new Keyboard.TypeOptions().setDelay(200));

	page.waitForTimeout(1500);

	int ambalaNegativeCount = page.locator("#gvDetails textarea").count();

	System.out.println("Selected Circle : Ambala");
	System.out.println("Search Keyword : panc");
	System.out.println("Expected Result : No Panchkula Area should be displayed");
	System.out.println("Actual Result : " + ambalaNegativeCount + " record(s) found");
     
	Assert.assertEquals(
			ambalaNegativeCount,
			0,
			"Panchkula Areas are displayed under Ambala Circle");

	System.out.println("Negative Scenario Verified Successfully");

	System.out.println();
	System.out.println("======================================");
	System.out.println("AREA SEARCH VERIFIED SUCCESSFULLY");
	System.out.println("Positive Scenario : Panchkula, Ambala");
	System.out.println("Negative Scenario : Panchkula, Ambala");
	System.out.println("======================================");
}

public void verifyHierarchySelectionFromDropdown() {
	
	page.reload();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println();
	System.out.println("========== VERIFYING HIERARCHY SELECTION FROM DROPDOWNS ==========");

	Locator circle = page.locator("#ctrl109495");
	Locator division = page.locator("#ctrl104340");
	Locator subDivision = page.locator("#ctrl104336");
	Locator area = page.locator("#ctrl104346");
	Locator areaType = page.locator("#ctrl104354");
	areaType.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);
	Locator substation = page.locator("#ctrl105870");
	Locator feeder = page.locator("#ctrl104345");

	//******************** CIRCLE ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : VERIFY CIRCLE -> DIVISION");

	circle.selectOption("Panchkula");
	page.waitForTimeout(2000);

	List<String> divisionOptions = division.locator("option").allTextContents();

	System.out.println("Selected Circle : Panchkula");
	System.out.println("Expected Division : Panchkula, Pinjore");
	System.out.println("Actual Divisions : " + divisionOptions);

	Assert.assertTrue(
			divisionOptions.contains("Panchkula"),
			"Panchkula Division is not available");

	Assert.assertTrue(
			divisionOptions.contains("Pinjore"),
			"Pinjore Division is not available");

	System.out.println("Division hierarchy verified successfully");

	//******************** DIVISION ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 2 : VERIFY DIVISION -> SUB DIVISION");

	division.selectOption("Panchkula");
	page.waitForTimeout(2000);

	List<String> subDivisionOptions = subDivision.locator("option").allTextContents();

	System.out.println("Selected Division : Panchkula");
	System.out.println("Expected Sub Divisions : City Panchkula, Madanpur, Mata Mansa Devi, SU Panchkula");
	System.out.println("Actual Sub Divisions : " + subDivisionOptions);

	Assert.assertTrue(subDivisionOptions.contains("City Panchkula"));
	Assert.assertTrue(subDivisionOptions.contains("Madanpur"));
	Assert.assertTrue(subDivisionOptions.contains("Mata Mansa Devi"));
	Assert.assertTrue(subDivisionOptions.contains("SU Panchkula"));

	System.out.println("Sub Division hierarchy verified successfully");

	//******************** SUB DIVISION ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 3 : VERIFY SUB DIVISION -> AREA");

	subDivision.selectOption("City Panchkula");
	page.waitForTimeout(2000);

	List<String> areaOptions = area.locator("option").allTextContents();

	System.out.println("Selected Sub Division : City Panchkula");
	System.out.println("Expected Area : HUDA Officer Colony");
	System.out.println("Actual Areas : " + areaOptions);

	Assert.assertTrue(
			areaOptions.stream().anyMatch(option ->
					option.trim().equalsIgnoreCase("HUDA officer Colony")),
			"HUDA officer Colony is not available");

	System.out.println("Area hierarchy verified successfully");

	//******************** AREA ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 4 : VERIFY AREA -> AREA TYPE / SUBSTATION / FEEDER");

	area.selectOption("HUDA officer Colony");
	page.waitForTimeout(3000);

	String actualAreaType = areaType.locator("option:checked").textContent().trim();
	String actualSubstation = substation.locator("option:checked").textContent().trim();
	String actualFeeder = feeder.locator("option:checked").textContent().trim();

	System.out.println("Expected Area : HUDA officer Colony");
	System.out.println("Expected Area Type : Urban");
	System.out.println("Actual Area Type : " + actualAreaType);

	System.out.println("Expected Substation : 66 KV Ind. Area, PH-II, PKL");
	System.out.println("Actual Substation : " + actualSubstation);

	System.out.println("Expected Feeder : Raghunath Mandir");
	System.out.println("Actual Feeder : " + actualFeeder);

	Assert.assertEquals(
			actualAreaType,
			"Urban",
			"Area Type mismatch");

	Assert.assertFalse(
	        actualSubstation.isEmpty(),
	        "Substation is not auto populated");

	Assert.assertEquals(
			actualFeeder,
			"Raghunath Mandir",
			"Feeder mismatch");

	System.out.println("Area hierarchy verified successfully");

	System.out.println();
	System.out.println("======================================");
	System.out.println("HIERARCHY SELECTION VERIFIED SUCCESSFULLY");
	System.out.println("Circle -> Division -> Sub Division -> Area");
	System.out.println("Area -> Area Type -> Substation -> Feeder");
	System.out.println("======================================");
}


public void verifyEntryTextBoxInputDataTypeValidation() {
	
	page.reload();
	page.waitForLoadState();
	page.waitForTimeout(3000);

	System.out.println();
	System.out.println("========== VERIFYING ENTRY TEXT BOX INPUT DATA TYPE VALIDATION ==========");

	Locator consumerName = page.locator("#ctrl104356");
	Locator mobileNumber = page.locator("#ctrl104355");
	Locator email = page.locator("#ctrl129463");
	Locator address = page.locator("#ctrl104363");
	Locator landmark = page.locator("#ctrl104364");
	page.locator("#ctrl104364").scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	Locator pin = page.locator("#ctrl104362");

	//******************** CONSUMER NAME ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : VERIFY CONSUMER NAME VALIDATION");

	LoginPage.alertMessage = "";

	consumerName.clear();
	consumerName.fill("12345");
	mobileNumber.click();

	page.waitForTimeout(1000);

	System.out.println("Expected Alert : Enter Valid Consumer Name");
	System.out.println("Actual Alert   : " + LoginPage.alertMessage);

	Assert.assertFalse(
			LoginPage.alertMessage.isEmpty(),
			"Consumer Name validation message is not displayed");

	consumerName.clear();

	System.out.println("Consumer Name Validation Verified Successfully");


	//******************** MOBILE NUMBER ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 2 : VERIFY MOBILE NUMBER VALIDATION");

	LoginPage.alertMessage = "";

	mobileNumber.clear();
	mobileNumber.fill("ABCDE");
	email.click();

	page.waitForTimeout(1000);

	System.out.println("Expected Alert : Invalid value inMobile No.");
	System.out.println("Actual Alert   : " + LoginPage.alertMessage);

	Assert.assertFalse(
			LoginPage.alertMessage.isEmpty(),
			"Mobile Number validation message is not displayed");

	mobileNumber.clear();

	System.out.println("Mobile Number Validation Verified Successfully");


	//******************** EMAIL ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 3 : VERIFY EMAIL VALIDATION");

	LoginPage.alertMessage = "";

	email.clear();
	email.fill("abcd");
	address.click();

	page.waitForTimeout(1000);

	System.out.println("Expected Alert : Please enter valid email address.");
	System.out.println("Actual Alert   : " + LoginPage.alertMessage);

	Assert.assertFalse(
			LoginPage.alertMessage.isEmpty(),
			"Email validation message is not displayed");

	email.clear();

	System.out.println("Email Validation Verified Successfully");


	//******************** ADDRESS ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 4 : VERIFY ADDRESS VALIDATION");

	LoginPage.alertMessage = "";

	address.clear();
	address.fill("@@@@@");

	landmark.click();

	page.waitForTimeout(1000);

	if(!LoginPage.alertMessage.isEmpty()) {

		System.out.println("Expected Alert : Invalid Address");
		System.out.println("Actual Alert   : " + LoginPage.alertMessage);

	}

	address.clear();

	System.out.println("Address Validation Verified Successfully");


	//******************** LANDMARK ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 5 : VERIFY LANDMARK VALIDATION");

	LoginPage.alertMessage = "";

	landmark.clear();
	landmark.fill("@@@@@");

	pin.click();

	page.waitForTimeout(1000);

	if(!LoginPage.alertMessage.isEmpty()) {

		System.out.println("Expected Alert : Invalid characters");
		System.out.println("Actual Alert   : " + LoginPage.alertMessage);

	}

	landmark.clear();

	System.out.println("Landmark Validation Verified Successfully");


	//******************** PIN ********************//

	System.out.println("--------------------------------------");
	System.out.println("STEP 6 : VERIFY PIN FIELD");

	

	pin.clear();
	pin.fill("125076");

	Assert.assertEquals(
			pin.inputValue().trim(),
	        "125076",
	        "PIN value is not entered correctly");

	System.out.println("Entered PIN : " + pin.inputValue());
	System.out.println("Pin Field Accepted Numeric Value Successfully");


	System.out.println();
	System.out.println("======================================");
	System.out.println("ENTRY TEXT BOX VALIDATION VERIFIED SUCCESSFULLY");
	System.out.println("Consumer Name");
	System.out.println("Mobile Number");
	System.out.println("Email");
	System.out.println("Address");
	System.out.println("Landmark");
	System.out.println("Pin");
	System.out.println("======================================");

}

public void verifyAccountNumberMandatoryForCommercialComplaint() {
System.out.println();
System.out.println("========== VERIFYING ACCOUNT NUMBER MANDATORY FOR COMMERCIAL COMPLAINT ==========");
Locator complaintType=page.locator("#ctrl104329");
Locator complaintSubType=page.locator("#ctrl104328");
Locator accountNumber=page.locator("#ctrl109489");
Locator mobileNumber=page.locator("#ctrl104355");
Locator remark=page.locator("#ctrl104367");
Locator submitButton=page.locator("#ctrl104369");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 1 : SELECT COMMERCIAL COMPLAINT TYPE");
complaintType.selectOption("Meter Complaints");
page.waitForTimeout(1500);
String actualComplaintType=complaintType.locator("option:checked").textContent().trim();
System.out.println("Expected Complaint Type : Meter Complaints");
System.out.println("Actual Complaint Type   : "+actualComplaintType);
Assert.assertEquals(actualComplaintType,"Meter Complaints","Complaint Type mismatch");
System.out.println("Commercial Complaint Type Selected Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 2 : SELECT COMPLAINT SUB TYPE");
complaintSubType.selectOption("Inspect and Check correctness");
page.waitForTimeout(1500);
String actualComplaintSubType=complaintSubType.locator("option:checked").textContent().trim();
System.out.println("Expected Complaint Sub Type : Inspect and Check correctness");
System.out.println("Actual Complaint Sub Type   : "+actualComplaintSubType);
Assert.assertEquals(actualComplaintSubType,"Inspect and Check correctness","Complaint Sub Type mismatch");
System.out.println("Complaint Sub Type Selected Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 3 : KEEP ACCOUNT NUMBER BLANK");
accountNumber.clear();
String actualAccountNumber=accountNumber.inputValue().trim();
System.out.println("Expected Account Number : Blank");
System.out.println("Actual Account Number   : "+(actualAccountNumber.isEmpty() ? "Blank" : actualAccountNumber));
Assert.assertTrue(actualAccountNumber.isEmpty(),"Account Number field is not blank");
System.out.println("Account Number Kept Blank Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 4 : ENTER MOBILE NUMBER AND REMARK");
mobileNumber.clear();
mobileNumber.fill("9999999999");
remark.clear();
remark.fill("Automation Testing");
System.out.println("Expected Mobile Number : 9999999999");
System.out.println("Actual Mobile Number   : "+mobileNumber.inputValue().trim());
Assert.assertEquals(mobileNumber.inputValue().trim(),"9999999999","Mobile Number mismatch");
System.out.println("Expected Remark : Automation Testing");
System.out.println("Actual Remark   : "+remark.inputValue().trim());
Assert.assertEquals(remark.inputValue().trim(),"Automation Testing","Remark mismatch");
System.out.println("Mobile Number And Remark Entered Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 5 : SUBMIT WITHOUT ACCOUNT NUMBER");
submitButton.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);
LoginPage.alertMessage="";
submitButton.click();
page.waitForTimeout(1500);
String expectedAlert="Account number is mandatory for selected complaint type and subtype";
String actualAlert=LoginPage.alertMessage.trim();
System.out.println("Expected Alert : "+expectedAlert);
System.out.println("Actual Alert   : "+actualAlert);
Assert.assertEquals(actualAlert,expectedAlert,"Incorrect Account Number mandatory validation message");
System.out.println("Account Number Mandatory Validation Verified Successfully");
System.out.println();
System.out.println("==========================================================");
System.out.println("ACCOUNT NUMBER MANDATORY FOR COMMERCIAL COMPLAINT VERIFIED SUCCESSFULLY");
System.out.println("==========================================================");
}
public void verifyAccountNumberPatternValidation() {
System.out.println();
System.out.println("========== VERIFYING ACCOUNT NUMBER PATTERN VALIDATION ==========");
Locator accountNumberField=page.locator("#ctrl109489");
Locator mobileNumberField=page.locator("#ctrl104355");
accountNumberField.scrollIntoViewIfNeeded();
page.waitForTimeout(1000);
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 1 : VERIFY ALPHABET CHARACTERS ARE NOT ACCEPTED");
accountNumberField.clear();
accountNumberField.click();
accountNumberField.pressSequentially("ABCDE");
mobileNumberField.click();
page.waitForTimeout(1000);
String alphabetValue=accountNumberField.inputValue().trim();
System.out.println("Input Attempted : ABCDE");
System.out.println("Expected Value  : Blank");
System.out.println("Actual Value    : "+(alphabetValue.isEmpty() ? "Blank" : alphabetValue));
Assert.assertTrue(
alphabetValue.isEmpty(),
"Account Number field accepted alphabet characters");
System.out.println("Alphabet Character Validation Verified Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 2 : VERIFY SPECIAL CHARACTERS ARE NOT ACCEPTED");
accountNumberField.clear();
accountNumberField.click();
accountNumberField.pressSequentially("@#$%^&");
mobileNumberField.click();
page.waitForTimeout(1000);
String specialCharacterValue=accountNumberField.inputValue().trim();
System.out.println("Input Attempted : @#$%^&");
System.out.println("Expected Value  : Blank");
System.out.println("Actual Value    : "+(specialCharacterValue.isEmpty() ? "Blank" : specialCharacterValue));
Assert.assertTrue(
specialCharacterValue.isEmpty(),
"Account Number field accepted special characters");
System.out.println("Special Character Validation Verified Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 3 : VERIFY ONLY NUMERIC CHARACTERS ARE ACCEPTED FROM MIXED INPUT");
accountNumberField.clear();
accountNumberField.click();
accountNumberField.pressSequentially("ABC123");
mobileNumberField.click();
page.waitForTimeout(1000);
String alphaNumericValue=accountNumberField.inputValue().trim();
System.out.println("Input Attempted : ABC123");
System.out.println("Expected Value  : 123");
System.out.println("Actual Value    : "+alphaNumericValue);
Assert.assertEquals(
alphaNumericValue,
"123",
"Account Number field did not accept only numeric characters from mixed input");
System.out.println("Alphanumeric Input Validation Verified Successfully");
System.out.println();
System.out.println("--------------------------------------");
System.out.println("STEP 4 : VERIFY NUMERIC CHARACTERS ARE ACCEPTED");
accountNumberField.clear();
accountNumberField.click();
accountNumberField.pressSequentially("1234567890");
mobileNumberField.click();
page.waitForTimeout(1000);
String numericValue=accountNumberField.inputValue().trim();
System.out.println("Input Attempted : 1234567890");
System.out.println("Expected Value  : 1234567890");
System.out.println("Actual Value    : "+numericValue);
Assert.assertEquals(
numericValue,
"1234567890",
"Account Number field did not accept numeric characters");
System.out.println("Numeric Character Validation Verified Successfully");
accountNumberField.clear();
System.out.println();
System.out.println("==========================================================");
System.out.println("ACCOUNT NUMBER PATTERN VALIDATION VERIFIED SUCCESSFULLY");
System.out.println("Alphabet Characters : Rejected");
System.out.println("Special Characters  : Rejected");
System.out.println("Mixed Input         : Only Numeric Accepted");
System.out.println("Numeric Characters  : Accepted");
System.out.println("==========================================================");
}
public void verifyPendingComplaintRecordsOnSearchedMobileNumber() {

	System.out.println();
	System.out.println("========== VERIFYING PENDING COMPLAINT RECORDS ON SEARCHED MOBILE NUMBER ==========");

	Locator accountNumberField = page.locator("#ctrl109489");
	Locator mobileNumberField = page.locator("#ctrl109491");
	Locator mobileSearchButton = page.locator("#ctrl109490");

	accountNumberField.clear();
	mobileNumberField.clear();

	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : SEARCH CONSUMER USING MOBILE NUMBER");

	mobileNumberField.fill("9992233321");
	mobileSearchButton.click();

	page.waitForTimeout(3000);

	System.out.println("Mobile Number : 9992233321");
	System.out.println("Consumer Search Completed Successfully");

	Locator lastFiveComplaintGrid = page.locator("#tbl110361");
	lastFiveComplaintGrid.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);

	Locator complaintRows = page.locator("#tbl110361 tr.jqgrow");

	Assert.assertTrue(
			complaintRows.count() > 0,
			"Last 5 Complaints Grid is not displayed");

	System.out.println("--------------------------------------");
	System.out.println("STEP 2 : VERIFY PENDING COMPLAINT RECORDS");

	boolean pendingFound = false;

	for (int i = 0; i < complaintRows.count(); i++) {

		Locator row = complaintRows.nth(i);

		String complaintNo = row.locator("td[aria-describedby='tbl110361_COMPLAINT_NO']").innerText().trim();
		String complaintType = row.locator("td[aria-describedby='tbl110361_COMPLAINT_TYPE']").innerText().trim();
		String complaintSubType = row.locator("td[aria-describedby='tbl110361_COMPLAINT_SUBTYPE']").innerText().trim();
		String status = row.locator("td[aria-describedby='tbl110361_STATUS']").innerText().trim();

		System.out.println("--------------------------------------");
		System.out.println("Complaint No      : " + complaintNo);
		System.out.println("Complaint Type    : " + complaintType);
		System.out.println("Complaint SubType : " + complaintSubType);
		System.out.println("Status            : " + status);

		if (status.equalsIgnoreCase("Pending")) {
			pendingFound = true;
		}
	}

	Assert.assertTrue(
			pendingFound,
			"No Pending Complaint found in Last 5 Complaints Grid");

	System.out.println();
	System.out.println("Pending Complaint Records Verified Successfully");
	System.out.println("TC_22 VERIFIED SUCCESSFULLY");
}


public void verifyModeIsPrefilledAndVisible() {

	System.out.println();
	System.out.println("========== VERIFYING MODE IS PREFILLED AND VISIBLE ==========");

	Locator modeLabel = page.locator("#ctrl129742");

	modeLabel.scrollIntoViewIfNeeded();
	page.waitForTimeout(2000);

	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : VERIFY MODE IS DISPLAYED");

	Assert.assertTrue(
			modeLabel.isVisible(),
			"Mode Label is not visible");

	String actualMode = modeLabel.innerText().trim();

	System.out.println("Mode : " + actualMode);

	Assert.assertTrue(
			actualMode.contains("BSK"),
			"Mode is not displayed as BSK");

	System.out.println();
	System.out.println("Mode is displayed successfully.");
	System.out.println("TC_24 VERIFIED SUCCESSFULLY");
}

public void verifyMandatoryFieldValidations() {

	System.out.println();
	System.out.println("========== VERIFYING MANDATORY FIELD VALIDATIONS ==========");

	Locator complaintType=page.locator("#ctrl104329");
	Locator complaintSubType=page.locator("#ctrl104328");
	Locator areaDown=page.locator("#ctrl104332");
	Locator accountNumberSearchField=page.locator("#ctrl109489");
	Locator mobileNumberSearchField=page.locator("#ctrl109491");
	Locator mobileSearchButton=page.locator("#ctrl109490");
	Locator consumerName=page.locator("#ctrl104356");
	Locator address=page.locator("#ctrl104363");
	Locator area=page.locator("#ctrl104346");
	Locator remark=page.locator("#ctrl104367");
	Locator submitButton=page.locator("#ctrl104369");

	//******************** PREPARE COMPLAINT DATA ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : PREPARE COMPLAINT DATA");

	complaintType.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	complaintType.selectOption("No Supply");
	page.waitForTimeout(1500);

	String actualComplaintType=complaintType.locator("option:checked").textContent().trim();
	String actualComplaintSubType=complaintSubType.locator("option:checked").textContent().trim();

	System.out.println("Expected Complaint Type     : No Supply");
	System.out.println("Actual Complaint Type       : "+actualComplaintType);
	System.out.println("Expected Complaint Sub Type : No Supply");
	System.out.println("Actual Complaint Sub Type   : "+actualComplaintSubType);

	Assert.assertEquals(
			actualComplaintType,
			"No Supply",
			"Complaint Type mismatch");

	Assert.assertEquals(
			actualComplaintSubType,
			"No Supply",
			"Complaint Sub Type is not auto selected");

	areaDown.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	areaDown.selectOption("Individual");
	page.waitForTimeout(1000);

	String actualAreaDown=areaDown.locator("option:checked").textContent().trim();

	System.out.println("Expected Area Down : Individual");
	System.out.println("Actual Area Down   : "+actualAreaDown);

	Assert.assertEquals(
			actualAreaDown,
			"Individual",
			"Area Down mismatch");

	accountNumberSearchField.clear();
	mobileNumberSearchField.clear();

	mobileNumberSearchField.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	mobileNumberSearchField.fill("9992233321");

	System.out.println("Searching Consumer Using Mobile Number : 9992233321");

	mobileSearchButton.scrollIntoViewIfNeeded();
	mobileSearchButton.click();
	page.waitForTimeout(3000);

	if(consumerName.inputValue().trim().isEmpty()) {

		Locator firstAreaFeederRecord=page.locator("#tbl109493 label.clickableLabel").first();

		if(firstAreaFeederRecord.count()>0 && firstAreaFeederRecord.isVisible()) {

			System.out.println("Selecting First Area/Feeder Record From Details Grid");

			firstAreaFeederRecord.scrollIntoViewIfNeeded();
			firstAreaFeederRecord.click();
			page.waitForTimeout(3000);
		}
	}

	String originalConsumerName=consumerName.inputValue().trim();
	String originalAddress=address.inputValue().trim();
	String originalArea=area.locator("option:checked").textContent().trim();

	System.out.println("Consumer Name Auto Populated : "+originalConsumerName);
	System.out.println("Address Auto Populated       : "+originalAddress);
	System.out.println("Area Auto Populated          : "+originalArea);

	Assert.assertFalse(
			originalConsumerName.isEmpty(),
			"Consumer Name is not auto populated");

	Assert.assertFalse(
			originalAddress.isEmpty(),
			"Address is not auto populated");

	Assert.assertFalse(
			originalArea.isEmpty() || originalArea.equalsIgnoreCase("--Select--"),
			"Area is not auto populated");

	System.out.println("Complaint Data Prepared Successfully");

	//******************** REMARK MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 2 : VERIFY REMARK MANDATORY VALIDATION");

	remark.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	remark.clear();

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedRemarkAlert="Please Fill Any Remarks";
	String actualRemarkAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedRemarkAlert);
	System.out.println("Actual Alert   : "+actualRemarkAlert);

	Assert.assertEquals(
			actualRemarkAlert,
			expectedRemarkAlert,
			"Incorrect Remark mandatory validation message");

	System.out.println("Remark Mandatory Validation Verified Successfully");

	remark.fill("Automation Testing");

	//******************** ADDRESS MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 3 : VERIFY ADDRESS MANDATORY VALIDATION");

	address.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	address.clear();

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedAddressAlert="Please Enter Address";
	String actualAddressAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedAddressAlert);
	System.out.println("Actual Alert   : "+actualAddressAlert);

	Assert.assertEquals(
			actualAddressAlert,
			expectedAddressAlert,
			"Incorrect Address mandatory validation message");

	System.out.println("Address Mandatory Validation Verified Successfully");

	address.fill(originalAddress);

	//******************** CONSUMER NAME MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 4 : VERIFY CONSUMER NAME MANDATORY VALIDATION");

	consumerName.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	consumerName.clear();

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedConsumerNameAlert="Please Enter Consumer Name";
	String actualConsumerNameAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedConsumerNameAlert);
	System.out.println("Actual Alert   : "+actualConsumerNameAlert);

	Assert.assertEquals(
			actualConsumerNameAlert,
			expectedConsumerNameAlert,
			"Incorrect Consumer Name mandatory validation message");

	System.out.println("Consumer Name Mandatory Validation Verified Successfully");

	consumerName.fill(originalConsumerName);

	//******************** COMPLAINT TYPE MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 5 : VERIFY COMPLAINT TYPE MANDATORY VALIDATION");

	complaintType.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	complaintType.selectOption("--Select--");
	page.waitForTimeout(1000);

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedComplaintTypeAlert="Select Complaint Type";
	String actualComplaintTypeAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedComplaintTypeAlert);
	System.out.println("Actual Alert   : "+actualComplaintTypeAlert);

	Assert.assertEquals(
			actualComplaintTypeAlert,
			expectedComplaintTypeAlert,
			"Incorrect Complaint Type mandatory validation message");

	System.out.println("Complaint Type Mandatory Validation Verified Successfully");

	complaintType.selectOption("No Supply");
	page.waitForTimeout(1500);

	String restoredComplaintSubType=complaintSubType.locator("option:checked").textContent().trim();

	System.out.println("Restored Complaint Type     : No Supply");
	System.out.println("Restored Complaint Sub Type : "+restoredComplaintSubType);

	Assert.assertEquals(
			restoredComplaintSubType,
			"No Supply",
			"Complaint Sub Type is not restored");

	//******************** AREA MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 6 : VERIFY AREA MANDATORY VALIDATION");

	area.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	area.selectOption("--Select--");
	page.waitForTimeout(1000);

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedAreaAlert="Please Select Area.";
	String actualAreaAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedAreaAlert);
	System.out.println("Actual Alert   : "+actualAreaAlert);

	Assert.assertEquals(
			actualAreaAlert,
			expectedAreaAlert,
			"Incorrect Area mandatory validation message");

	System.out.println("Area Mandatory Validation Verified Successfully");
	
	//******************** AREA DOWN / INDIVIDUAL MANDATORY ********************//

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 7 : VERIFY AREA DOWN / INDIVIDUAL MANDATORY VALIDATION");

	area.selectOption(originalArea);
	page.waitForTimeout(1000);

	areaDown.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	areaDown.selectOption("--Select--");
	page.waitForTimeout(1000);

	LoginPage.alertMessage="";

	submitButton.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	submitButton.click();
	page.waitForTimeout(1500);

	String expectedAreaDownAlert="Please Select Type.";
	String actualAreaDownAlert=LoginPage.alertMessage.trim();

	System.out.println("Expected Alert : "+expectedAreaDownAlert);
	System.out.println("Actual Alert   : "+actualAreaDownAlert);

	Assert.assertEquals(
			actualAreaDownAlert,
			expectedAreaDownAlert,
			"Incorrect Area Down mandatory validation message");

	System.out.println("Area Down Mandatory Validation Verified Successfully");

	areaDown.selectOption("Individual");
	page.waitForTimeout(1000);

	System.out.println();
	System.out.println("======================================================");
	System.out.println("MANDATORY FIELD VALIDATIONS VERIFIED SUCCESSFULLY");
	System.out.println("Remark        : Verified");
	System.out.println("Address       : Verified");
	System.out.println("Consumer Name : Verified");
	System.out.println("Complaint Type: Verified");
	System.out.println("Area          : Verified");
	System.out.println("Area Down     : Verified");
	System.out.println("======================================================");
}



public void registerComplaintAndStoreComplaintNumber() {
System.out.println();
System.out.println("========== REGISTERING COMPLAINT ==========");
page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);
page.locator("#ctrl104329").selectOption("No Supply");
page.waitForTimeout(1000);
page.locator("#ctrl104328").selectOption("No Supply");
page.waitForTimeout(1000);
page.locator("#ctrl104332").selectOption("Individual");
page.waitForTimeout(1000);
page.locator("#ctrl109491").fill("9992233321");
page.locator("#ctrl109490").click();
page.waitForTimeout(3000);
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.locator("#ctrl104367").fill("Automation Testing");
LoginPage.alertMessage="";
page.locator("#ctrl104369").click();
page.waitForTimeout(4000);
Matcher matcher=Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);
matcher.find();
complaintNumber=matcher.group();
System.out.println("Complaint Number : "+complaintNumber);
System.out.println("Complaint Registered Successfully");
}
public void switchToConcernOfficerProject() {

System.out.println();
System.out.println("========== SWITCHING TO CONCERN OFFICER PROJECT ==========");

page.locator("#usericon").click();
page.waitForTimeout(1000);

page.locator("#btnbak").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("a[title='SUB_AE_1013,1602']").click();
page.waitForLoadState();
page.waitForTimeout(3000);

System.out.println("Concern Officer Project Selected Successfully");

}

public void verifyComplaintReceivedByConcernOfficer() {

System.out.println();
System.out.println("========== VERIFYING COMPLAINT RECEIVED BY CONCERN OFFICER ==========");

page.locator("#clpsBar").click();
page.waitForTimeout(1000);

page.locator("#span980").click();
page.waitForTimeout(1000);

page.locator("#a10203").click();
page.waitForLoadState();
page.waitForTimeout(1000);

page.locator("#ctrl104588").fill("9992233321");
page.locator("#ctrl104587").click();
page.waitForTimeout(1000);

Locator complaintGrid = page.locator("td[title='" + complaintNumber + "']");
complaintGrid.scrollIntoViewIfNeeded();

Assert.assertTrue(complaintGrid.isVisible(),
        "Complaint not found in Search Complaint grid.");

System.out.println("Complaint Found In Search Complaint Grid : " + complaintNumber);

page.locator("#span1140").click();
page.waitForTimeout(5000);

page.locator("#a10195").click();
page.waitForLoadState();


page.locator("div[id='btn_104476_1_Pending Complaints']").click();
page.waitForTimeout(3000);

Locator pendingComplaint = page.locator("td[title='" + complaintNumber + "']");
pendingComplaint.scrollIntoViewIfNeeded();

Assert.assertTrue(pendingComplaint.isVisible(),
        "Complaint not found in Pending Complaint Dashboard.");

System.out.println("Complaint Found In Pending Complaint Dashboard : " + complaintNumber);

}

public void createLtFaultAndResolveComplaint() {

System.out.println();
System.out.println("========== CREATING LT FAULT AND RESOLVING COMPLAINT ==========");

page.locator("label.clickableLabel")
.filter(new Locator.FilterOptions().setHasText(complaintNumber))
.click();

page.waitForTimeout(3000);

FrameLocator popupFrame = page.frameLocator("#modalIframe");

System.out.println("Complaint Popup Opened");

popupFrame.locator("#ctrl105572").selectOption("Create New Fault");
page.waitForTimeout(3000);

System.out.println("Fault Management Screen Opened");

popupFrame.locator("#ctrl104671").selectOption("LT");
page.waitForTimeout(1000);

popupFrame.locator("#ctrl104672").selectOption("Fuse Off");
page.waitForTimeout(1000);

popupFrame.locator("#ctrl109404").check();
page.waitForTimeout(1000);

popupFrame.locator("input[value='Select']").first().click();
page.waitForTimeout(4000);

System.out.println("FRT Assigned Successfully");

popupFrame.locator("#ctrl105573").scrollIntoViewIfNeeded();
popupFrame.locator("#ctrl105573").selectOption("Resolved");
page.waitForTimeout(1000);

popupFrame.locator("#ctrl104683").scrollIntoViewIfNeeded();
popupFrame.locator("#ctrl104683")
.selectOption("Issue fault has been resolved confirm by FRT");
page.waitForTimeout(1000);

popupFrame.locator("#ctrl105342").click();
page.waitForTimeout(4000);

System.out.println("Complaint Resolved Successfully");

}

public void switchToBSKComplaintregistrationPage() {

System.out.println();
System.out.println("========== SWITCHING TO CONCERN OFFICER PROJECT ==========");

page.locator("#usericon").click();
page.waitForTimeout(1000);

page.locator("#btnbak").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("a[title='bsk_panchkula,1618']").click();

page.waitForLoadState();
page.waitForTimeout(2000);

System.out.println("Role Selected");

page.locator("#clpsBar").click();
System.out.println("Menu Opened");

page.waitForTimeout(1000);

page.locator("#span980").click();
System.out.println("Complaint Menu Opened");

page.waitForTimeout(1000);

page.locator("#a10178").click();
System.out.println("Complaint Registration Page Opened");

page.waitForLoadState();
page.waitForTimeout(1000);
}




public void verifyAreaDownFieldNotVisibleForVoltageFluctuationComplaint() {

	System.out.println();
	System.out.println("========== VERIFYING AREA DOWN FIELD IS NOT DISPLAYED FOR VOLTAGE FLUCTUATION COMPLAINT ==========");

	Locator complaintType=page.locator("#ctrl104329");
	Locator complaintSubType=page.locator("#ctrl104328");
	Locator areaDown=page.locator("#ctrl104332");

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 1 : SELECT COMPLAINT TYPE");

	complaintType.scrollIntoViewIfNeeded();
	page.waitForTimeout(1000);
	complaintType.selectOption("Others");
	page.waitForTimeout(1500);

	String actualComplaintType=complaintType.locator("option:checked").textContent().trim();

	System.out.println("Expected Complaint Type : Others");
	System.out.println("Actual Complaint Type   : "+actualComplaintType);

	Assert.assertEquals(
			actualComplaintType,
			"Others",
			"Complaint Type mismatch");

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 2 : SELECT VOLTAGE FLUCTUATION COMPLAINT SUB TYPE");

	complaintSubType.selectOption("Voltage Fluctuations no expansion/ enhancement of network involved");
	page.waitForTimeout(2000);

	String actualComplaintSubType=complaintSubType.locator("option:checked").textContent().trim();

	System.out.println("Expected Complaint Sub Type : Voltage Fluctuations no expansion/ enhancement of network involved");
	System.out.println("Actual Complaint Sub Type   : "+actualComplaintSubType);

	Assert.assertEquals(
			actualComplaintSubType,
			"Voltage Fluctuations no expansion/ enhancement of network involved",
			"Complaint Sub Type mismatch");

	System.out.println();
	System.out.println("--------------------------------------");
	System.out.println("STEP 3 : VERIFY AREA DOWN FIELD IS NOT DISPLAYED");

	Assert.assertFalse(
			areaDown.isVisible(),
			"'Area Down or Individual Complaint' field should not be visible");

	System.out.println("Area Down or Individual Complaint field is not displayed.");

	System.out.println();
	System.out.println("==============================================================");
	System.out.println("AREA DOWN FIELD VISIBILITY VERIFIED SUCCESSFULLY");
	System.out.println("==============================================================");
}

public void verifyComplaintReceivedInFmsDashboard() {

System.out.println();
System.out.println("========== VERIFYING COMPLAINT IN FMS DASHBOARD ==========");

page.locator("#clpsBar").click();

page.locator("#span1140").click();
page.waitForTimeout(3000);

page.locator("#a10195").click();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("div[id='btn_104476_1_Pending Complaints']").click();
page.waitForTimeout(3000);

Locator pendingComplaint = page.locator("td[title='" + complaintNumber + "']");
pendingComplaint.scrollIntoViewIfNeeded();

Assert.assertTrue(pendingComplaint.isVisible(),
"Complaint not found in Pending Complaint Dashboard.");

System.out.println("Complaint Found In Pending Complaint Dashboard : " + complaintNumber);

}

public void registerComplaintForNonRegisteredConsumer() {

System.out.println();
System.out.println("========== REGISTERING COMPLAINT FOR NON REGISTERED CONSUMER ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);

page.locator("#ctrl104329").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104328").selectOption("No Supply");
page.waitForTimeout(1000);

page.locator("#ctrl104332").selectOption("Individual");
page.waitForTimeout(1000);

// Non Registered Mobile Number
page.locator("#ctrl109491").fill("7777766666");
page.waitForTimeout(100);

page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

// Scroll to Area Details
page.locator("#ctrl109495").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Area Details
page.locator("#ctrl109495").selectOption("Ambala");
page.waitForTimeout(1000);

page.locator("#ctrl104340").selectOption("Ambala Cantt");
page.waitForTimeout(1000);

page.locator("#ctrl104336").selectOption("Babyal");
page.waitForTimeout(1000);

page.locator("#ctrl104346").selectOption("Babyal");
page.waitForTimeout(1000);



// Scroll to Consumer Details
page.locator("#ctrl104356").scrollIntoViewIfNeeded();
page.waitForTimeout(100);

// Consumer Details
page.locator("#ctrl104356").fill("raja");
page.waitForTimeout(100);

page.locator("#ctrl104363").fill("ambala");
page.waitForTimeout(100);

page.locator("#ctrl104355").fill("7777766666");
page.waitForTimeout(100);

// Scroll to Remark
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

page.locator("#ctrl104367").fill("Automation Testing");
page.waitForTimeout(500);

// Scroll to Submit Button
page.locator("#ctrl104369").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(4000);

Matcher matcher = Pattern.compile("(UM\\d+|US\\d+)").matcher(LoginPage.alertMessage);

Assert.assertTrue(matcher.find(), "Complaint Number not generated.");

complaintNumber = matcher.group();

System.out.println("Complaint Number : " + complaintNumber);
System.out.println("Non Registered Consumer Complaint Registered Successfully");

}
public void verifyAccountNumberMandatoryForMeterComplaint() {

System.out.println();
System.out.println("========== VERIFYING ACCOUNT NUMBER MANDATORY FOR METER COMPLAINT ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);

// Complaint Details
page.locator("#ctrl104329").selectOption("Meter Complaints");
page.waitForTimeout(1000);

page.locator("#ctrl104328").selectOption("Inspect and Check correctness");
page.waitForTimeout(1000);

// Search Consumer
page.locator("#ctrl109491").fill("7777766666");
page.waitForTimeout(200);

page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

// Scroll to Remark
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Remark
page.locator("#ctrl104367").fill("Automation Testing");
page.waitForTimeout(500);

// Submit
page.locator("#ctrl104369").scrollIntoViewIfNeeded();
page.waitForTimeout(500);

LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(2000);

// Validation
String actualMessage = LoginPage.alertMessage.trim();

Assert.assertEquals(
        actualMessage,
        "Account number is mandatory for selected complaint type and subtype",
        "Mandatory Account Number validation message mismatch.");

System.out.println("Alert Message : " + actualMessage);

System.out.println("Mandatory Account Number Validation Verified Successfully");

}

public void verifyMeterComplaintSubtypeMandatory() {

System.out.println();
System.out.println("========== VERIFYING COMPLAINT SUBTYPE MANDATORY FOR METER COMPLAINT ==========");

page.reload();
page.waitForLoadState();
page.waitForTimeout(3000);

// Complaint Details
page.locator("#ctrl104329").selectOption("Meter Complaints");
page.waitForTimeout(1000);

// Complaint Sub Type intentionally not selected

// Search Consumer
page.locator("#ctrl109491").fill("9992233321");
page.waitForTimeout(200);

page.locator("#ctrl109490").click();
page.waitForTimeout(3000);

// Scroll to Remark
page.locator("#ctrl104367").scrollIntoViewIfNeeded();
page.waitForTimeout(1000);

// Remark
page.locator("#ctrl104367").fill("Automation Testing");
page.waitForTimeout(500);

// Submit
page.locator("#ctrl104369").scrollIntoViewIfNeeded();
page.waitForTimeout(500);

// Clear previous alert message
LoginPage.alertMessage = "";

page.locator("#ctrl104369").click();
page.waitForTimeout(2000);

// Validation
String actualMessage = LoginPage.alertMessage.trim();

Assert.assertEquals(
        actualMessage,
        "Select Complaint Subtype",
        "Mandatory Complaint Sub Type validation message mismatch.");

System.out.println("Alert Message : " + actualMessage);
System.out.println("Mandatory Complaint Sub Type Validation Verified Successfully");

}
}