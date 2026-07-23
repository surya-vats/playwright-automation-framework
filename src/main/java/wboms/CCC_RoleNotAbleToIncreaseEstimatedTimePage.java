package wboms;



import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
 
import io.restassured.response.Response;
 
public class CCC_RoleNotAbleToIncreaseEstimatedTimePage extends BaseTest {
	String sid="444";
	  String cccId="3154206";
	  String subTypeCode="WB_ORSN";
	  String typeCode ="101";
	  String connectionStatus="ok";
	  String consumerId="154265595";
	  String consumerName="Consumer1";
	  String crmId="CRM101";
	  String dtId="99I2P";
	  String feederId="0783";
	  String landmark="near AKTU";
	  String mobileNumber="9899249846";
	  String poleID="P001";
	  String remarks="Testing Complaint creation";
	  String timeStamp="";
	 public CCC_RoleNotAbleToIncreaseEstimatedTimePage(Page page){
		 this.page=page;
	 }
	 public void createComplaintAPI() throws InterruptedException {
			System.out.println("testing.........");
			Response apiResponse=pushComplaintData(sid, 
	                cccId, 
	                subTypeCode, 
	                typeCode, 
	                connectionStatus, 
	                consumerId, 
	                consumerName, 
	                crmId, 
	                dtId, 
	                feederId, 
	                landmark, 
	                mobileNumber, 
	                poleID, 
	                remarks, 
	                timeStamp);
			 System.out.println("API Response Body:");
			    apiResponse.prettyPrint();
	}
	public void  EstimatedTimeincrementbyCCCRole(){
		   page.locator("#divinnerDiv9").click();
		      page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");
		      page.locator("#divinnerDiv9").click();
//		      page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();
		      page.locator("div[id='btn_132958_1_All Complaints']").click();
 
		      page.locator("#button_26665_2").click();
//		      
//		      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("7");
//		      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("7");
//		      page.locator("#button_27349_4").click();
//		      page.locator("#modalIframe").contentFrame().locator("#button_27349_4").click();

		      page.locator("#modalIframe").contentFrame().locator("#ctrl139372").click();
		      page.locator("#modalIframe").contentFrame().getByText("1440").click();
		 System.out.println("testing CCC role time updation........");
		 // Row where Fault Type is exactly "Not Assigned"
	      Locator row = page.locator(
	        "tr:has(td:has-text(\"Not Assigned\"))"
	      ).first();
 
	      // Click Complaint Analysis button in that same row
	      row.getByRole(
	        AriaRole.BUTTON,
	        new Locator.GetByRoleOptions().setName("Complaint Analysis")
	      ).click();
	 }
	public void selectRoleLoginAndIncreaseTheTime() {
		 page.getByText("CCC_CCR_6[ CCC Control Room ]").click();
		 page.locator("div[id='btn_132958_1_All Complaints']").click();
	      page.locator("#button_26665_1").click();
	      page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("8");
	      page.locator("#modalIframe").contentFrame().locator("#ctrl139372").click();   
	      String ETR_MInutes=  "2000";
	   page.locator("#modalIframe").contentFrame().locator("#ctrl139372").fill(ETR_MInutes);
	   System.out.println("ETR_MInutes: "+ETR_MInutes);
	   String actualMinutes = page.frameLocator("#modalIframe").locator("#ctrl147616").innerText().trim();
//	   page.frameLocator("#modalIframe").locator("td[role='gridcell'][title='SELECT_LINEMAN'] input[value='Select']").click();

		System.out.println("ActualMinutes: "+actualMinutes);
	      page.locator("#modalIframe").contentFrame().locator("#ctrl139372").fill("2000");
	      page.onceDialog(dialog -> {
	        System.out.println(String.format("Dialog message: %s", dialog.message()));
	        dialog.accept();
	      });
	      page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();
	}
	public void selectRoleLoginAndDecreaseTheTime() {
//		page.getByText("CCC_CCR_6[ CCC Control Room ]").click();
//		page.locator("div[id='btn_132958_1_All Complaints']").click();
//		page.locator("#button_26665_1").click();
//		page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("8");
//		page.locator("#modalIframe").contentFrame().locator("#ctrl139372").click();   
		String ETR_MInutes=  "1000";
		page.locator("#modalIframe").contentFrame().locator("#ctrl139372").fill(ETR_MInutes);
		System.out.println("ETR_MInutes: "+ETR_MInutes);
		String actualMinutes = page.frameLocator("#modalIframe").locator("#ctrl147616").innerText().trim();
//		   page.frameLocator("#modalIframe").locator("td[role='gridcell'][title='SELECT_LINEMAN'] input[value='Select']").click();
		System.out.println("ActualMinutes: "+actualMinutes);
		page.locator("#modalIframe").contentFrame().locator("#ctrl139372").fill("2000");
		page.onceDialog(dialog -> {
			System.out.println(String.format("Dialog message: %s", dialog.message()));
			dialog.accept();
		});
		page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();
	}
 
}