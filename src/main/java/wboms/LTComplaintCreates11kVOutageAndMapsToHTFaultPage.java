package wboms;



import static org.testng.Assert.assertEquals;
 
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
 
public class LTComplaintCreates11kVOutageAndMapsToHTFaultPage extends BaseTest {
	String sid = "444";
	String cccId = "3154206";
	String subTypeCode = "WB_ORSN";
	String typeCode = "101";
	String connectionStatus = "ok";
	String consumerId = "154265592";
	String consumerName = "Consumer1";
	String crmId = "CRM101";
	String dtId = "99I2R";
	String feederId = "0783"; // chatra feeder
	String landmark = "near AKTU";
	String mobileNumber = "9899249846";
	String poleID = "P001";
	String remarks = "Testing Complaint creation";
	String timeStamp = "";
 
	public LTComplaintCreates11kVOutageAndMapsToHTFaultPage(Page page) {
		this.page = page;
	}
 
	public void createComplaintAPI() throws InterruptedException {
		System.out.println("testing.........");
//			createComplaint();
		pushComplaintData(sid, cccId, subTypeCode, typeCode, connectionStatus, consumerId, consumerName, crmId, dtId,
				feederId, landmark, mobileNumber, poleID, remarks, timeStamp);
 
	}
 
	public void roleChangetoDivisionControlRoom() {
		page.getByText("DIV_DCR_1[ Division Control").click();
//		        page.locator("[id='btn_132959_2_11KV Fault']").click();
 
	}
 
	public void Create11kv_outage() {
		System.out.println("-----11kv OUTAGE CREATION STARTED-----");
		page.locator("#usericon").click();
		page.locator("#btnbak").click();
		page.locator("#divinnerDiv15").click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Fault")).click();
 
		page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("19");
		page.locator("#modalIframe").contentFrame().locator("#div133854").click();
		page.locator("#modalIframe").contentFrame().locator("#ctrl137954").selectOption("2");
		page.locator("#modalIframe").contentFrame().locator("#ctrl137955").selectOption("1");
//		     page.locator("#modalIframe").contentFrame().locator("#ctrl137953").selectOption("078_999999993270781752037730E3");//dhamhati feeder
		page.locator("#modalIframe").contentFrame().locator("#ctrl137953")
				.selectOption("078_999999999400781752037730E3");// chatra feeder
		page.onceDialog(dialog -> {
			System.out.println(String.format("Dialog message: %s", dialog.message()));
			dialog.accept();
		});
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();
 
	}
 
	public void loginWithCCCRole() {
		page.locator(".dropdown-toggle").first().click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("   Back To Project List")).click();
 
		page.getByText("CCC_CCR_6[ CCC Control Room ]").click();
		
	}
 
	public void LTcomplaintTransferToHTteambyCCC() {
		page.locator("id=btn_132958_1_All Complaints").click();
		
		page.locator("#button_26665_1").click();
		page.locator("#modalIframe").contentFrame().locator("#ctrl135672").selectOption("5");
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Select")).click();
		page.onceDialog(dialog -> {
			System.out.println(String.format("Dialog message: %s", dialog.message()));
			dialog.accept();
//		        popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
//		        
//		        
//		        
//		        popupFrame.locator("#ctrl133854").click();
//		         
//		        FrameLocator popupFrame=page.frameLocator("#modalIframe");
 
		});
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName(" Submit")).click();
 
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Refresh")).click();
 
//	      assertThat(page.locator("#ctrl26658_1")).containsText("11 KV");
//		page.pause();
	}
 
	public void validationbyFaultID() {
 
		page.locator("#button_26648_1").click();
 
		page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513&dialog=Y");
 
		FrameLocator modalFrame = page.locator("#modalIframe").contentFrame();
//assertThat(modalFrame.locator("#ctrl149266")).containsText(expectedId);
 
		String firstId = modalFrame.locator("#ctrl149266").innerText().trim();
 
		page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513&dialog=Y");
		page.locator("#dialogModal span").nth(1).click();
 
		page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();
		page.locator("#button_26665_1").click();
 
		page.locator("#dialogModal span").nth(1).click();
		page.locator("[id=\"btn_132958_1_All\\ Complaints\"]").click();
 
		Locator complaintIdCell = page.locator("[id=\"\\31 \"]");
//assertThat(complaintIdCell).containsText(expectedId);
 
		String secondId = complaintIdCell.innerText().trim();
 
		assertEquals(firstId, secondId, "Complaint ID should be same in both places");
 
		page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");
		System.out.println("valiation sucess........");
 
	}
}
 

 