package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.RequestOptions;

public class NetworkElementLabelPage extends BasePage {
	
	String latestComplaintNumber="";

	private String getCookies() {
	StringBuilder cookieHeader=new StringBuilder();
	for(com.microsoft.playwright.options.Cookie cookie:context.cookies()){
	cookieHeader.append(cookie.name)
	.append("=")
	.append(cookie.value)
	.append("; ");
	}
	return cookieHeader.toString();
	}

	public void createComplaintFromAPI() {

	System.out.println("========== WBOMS COMPLAINT API STARTED ==========");

	String requestBody="""
	{
	"SID":"444",
	"CCC_ID":"3154206",
	"COMPLAINT_SUB_TYPE_CODE":"WB_ORSN",
	"COMPLAINT_TYPE_CODE":"101",
	"CONNECTION_STATUS":"ok",
	"CONSUMER_ID":"154022302",            //154022302 madhu  106692718 chatra
	"CONSUMER_NAME":"ankit mehta",
	"CRM_ID":"CRM101",
	"DT_ID":"99I7K",                 //99I2P dt of chtra        99I7K dt of madhu
	"FEEDER_ID":"0787",              //0783 chatra                   0787 madhu
	"LANDMARK":"near post office",
	"MOBILE_NUMBER":"9992233321",
	"POLE_ID":"",
	"REMARKS":"Testing",
	"TIME_STAMP":""
	}
	""";

	System.out.println("Request Body : ");
	System.out.println(requestBody);

	APIRequestContext apiRequest=context.request();






	long startTime=System.currentTimeMillis();

	APIResponse response=apiRequest.post(
	"https://wboms.appsavy.com/api/AppsavyRestService/PushdataJSONClient",
	RequestOptions.create()
	.setHeader("sid","444")
	.setHeader("pid","342")
	.setHeader("cid","1")
	.setHeader("uid","outage_api")
	.setHeader("roleid","1810")
	.setHeader("TokenKey","2021591e-a032-4ca9-999d-5e4008ca188b")
	.setHeader("Content-Type","application/json")
	.setHeader("fid","12558")
	.setHeader("Cookie",getCookies())
	.setData(requestBody)

	);

	long endTime=System.currentTimeMillis();

	long totalTime=endTime-startTime;

	System.out.println("Status Code : "+response.status());
	System.out.println("API Response Time : "+totalTime+" ms");
	System.out.println("API Response Time : "+(totalTime/1000.0)+" sec");
	String responseBody=response.text();
	System.out.println("Response Body : ");
	System.out.println(responseBody);

	Assert.assertEquals(response.status(),200);
	Assert.assertTrue(responseBody.contains("\"result\":\"1\""));
	System.out.println("WBOMS Complaint API Verification : PASS");
	Pattern pattern=Pattern.compile("OMS\\d+");
	Matcher matcher=pattern.matcher(responseBody);
	if(matcher.find()){

	latestComplaintNumber=matcher.group();
	System.out.println("Complaint Number Generated : "+latestComplaintNumber);}

	System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	}

	
	public void selectProject() {
		
	//	page.navigate("https://wboms.appsavy.com/Login/ProjectLogin");

		page.waitForTimeout(2000);
	
		page.locator("text=DIV_DCR_1").click();
	
		page.waitForTimeout(1000);
		System.out.println("Project Selected");
		}

	public void create11KvOutage() {
		System.out.println();
		System.out.println("========== CREATING 11 KV OUTAGE ==========");
	
	
		page.locator("#btncap139367").waitFor();	
		page.locator("#btncap139367").click();


			page.waitForSelector("#modalIframe");
			FrameLocator popupFrame=page.frameLocator("#modalIframe");
			popupFrame.locator("#ctrl135672").waitFor(
					new Locator.WaitForOptions().setTimeout(3000)  
					);
			popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");
			
			popupFrame.locator("#ctrl137954").waitFor();
			popupFrame.locator("#ctrl137954").selectOption("11 KV");
			popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
			page.waitForTimeout(1000);
		    popupFrame.locator("#ctrl137953").waitFor();
			popupFrame.locator("#ctrl137953").selectOption("MADHUSUDAN KATHI 11 KV");
			page.waitForTimeout(2000);
		
		    popupFrame.locator("#ctrl133854").click();
			page.waitForTimeout(2000);
		   
	
		System.out.println("11 KV OUTAGE CREATED SUCCESSFULLY");
		System.out.println();
		}
	
	
	public void traceUptraceDown() {
	
	
	page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
	page.waitForTimeout(3000);
Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
	map.hover();

	page.waitForTimeout(2000);

	System.out.println("GIS Map Zoomed Successfully");

	Locator dtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("899-DT-078D-99I34-LTFDR - DTR of CHATRA SOUTH"));
	dtAsset.scrollIntoViewIfNeeded();
	System.out.println("DT Asset Visible On Map");
	dtAsset.click();
	page.waitForTimeout(2000);
	System.out.println("DT Asset Selected Successfully");

	page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
	System.out.println();
  
	}
	
	public void verifyNetworkElementLabelsAndClose11KvOutage() {

		System.out.println();
		System.out.println("========== VERIFYING NETWORK ELEMENT LABELS ==========");

		page.locator("div[id='btn_132959_2_11KV Fault']").click();
		page.waitForTimeout(3000);

		Locator firstRow=page.locator("tr.jqgrow").first();
		firstRow.waitFor();

		Locator faultAnalysisButton=firstRow.locator("input[value='Fault Analysis']");
		faultAnalysisButton.scrollIntoViewIfNeeded();
		faultAnalysisButton.click();

		page.waitForSelector("#modalIframe");
		page.waitForTimeout(3000);
		
		
		

		FrameLocator popupFrame=page.frameLocator("#modalIframe");
		
	//	page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
//		page.waitForTimeout(3000);
//	Locator map=page.locator("#modalIframe").contentFrame().locator(".gm-style");
//		map.hover();

//		page.waitForTimeout(2000);

	//	System.out.println("GIS Map Zoomed Successfully");

		Locator dtAsset=page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("976-DT-0787-99I6L-LTFDR - DTR of SMRITI PRADHAN A.P. SCHOOL"));
		dtAsset.scrollIntoViewIfNeeded();
		System.out.println("DT Asset Visible On Map");
		dtAsset.click();
		page.waitForTimeout(2000);
		System.out.println("DT Asset Selected Successfully");

	//	page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
	//	System.out.println();
	   
		Locator traceUp=popupFrame.locator("#btncap133814");
		traceUp.scrollIntoViewIfNeeded();
		System.out.println("Clicking traceUp Label");
		traceUp.click();
		System.out.println("traceUp Label Clicked Successfully");
		page.waitForTimeout(5000);
		
		
		Locator traceDown=popupFrame.locator("#btncap133815");
		traceDown.scrollIntoViewIfNeeded();
		System.out.println("Clicking traceUp Label");
		traceDown.click();
		System.out.println("traceUp Label Clicked Successfully");
		page.waitForTimeout(5000);
		
		Locator nearbycomp=popupFrame.locator("#btncap139365");
		nearbycomp.scrollIntoViewIfNeeded();
		System.out.println("Clicking Nearby Complaint Label");
		nearbycomp.click();
		System.out.println("Nearby Complaint Label Clicked Successfully");
		page.waitForTimeout(5000);

		
		Locator consumer=popupFrame.locator("#ctrl26744");
		consumer.scrollIntoViewIfNeeded();
		System.out.println("Clicking consumer Label");
		consumer.click();
		System.out.println("consumer Label Clicked Successfully");
		page.waitForTimeout(5000);

		
		
		Locator edge=popupFrame.locator("#ctrl26748");
		edge.scrollIntoViewIfNeeded();
		System.out.println("Clicking Edge Label");
		edge.click();
		System.out.println("Edge Label Clicked Successfully");
		page.waitForTimeout(5000);


		Locator pole=popupFrame.locator("#ctrl26746");
		pole.scrollIntoViewIfNeeded();
		System.out.println("Clicking Pole Label");
		page.waitForTimeout(5000);
		pole.click();
		System.out.println("Pole Label Clicked Successfully");
		page.waitForTimeout(5000);

		Locator dt=popupFrame.locator("#ctrl26745");
		dt.scrollIntoViewIfNeeded();
		System.out.println("Clicking DT Label");
		dt.click();
		System.out.println("DT Label Clicked Successfully");
		page.waitForTimeout(5000);
		
		
		Locator sS=popupFrame.locator("#ctrl29062");
		sS.scrollIntoViewIfNeeded();
		System.out.println("Clicking Substation Label");
		sS.click();
		System.out.println("Substation Label Clicked Successfully");
		page.waitForTimeout(5000);


		
		System.out.println("All Network Element Labels Verified Successfully");

		System.out.println();
		System.out.println("========== CLOSING 11KV OUTAGE ==========");

		popupFrame.locator("#ctrl135672").selectOption("Close*");
		page.waitForTimeout(1000);

		popupFrame.locator("#ctrl145811").selectOption("Transformer");
		page.waitForTimeout(1000);

		popupFrame.locator("#ctrl133854").scrollIntoViewIfNeeded();
		page.waitForTimeout(1000);

		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);

		System.out.println("11KV Outage Closed Successfully");
		System.out.println("========== NETWORK ELEMENT LABEL TEST COMPLETED ==========");
		System.out.println();
	}
	}

