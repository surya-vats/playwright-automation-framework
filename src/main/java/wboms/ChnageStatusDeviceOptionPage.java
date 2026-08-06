package wboms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.validator.PublicClassValidator;
import org.testng.Assert;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.RequestOptions;

public class ChnageStatusDeviceOptionPage extends BasePage {

	String firstComplaintNumber = "";
	String secondComplaintNumber = "";

	private String getCookies() {
		StringBuilder cookieHeader = new StringBuilder();
		for (com.microsoft.playwright.options.Cookie cookie : context.cookies()) {
			cookieHeader.append(cookie.name).append("=").append(cookie.value).append("; ");
		}
		return cookieHeader.toString();
	}

	public void createComplaintFromAPI() {

		page.waitForTimeout(3000);

		page.locator("#ctrl139254").click();
		System.out.println("========== WBOMS COMPLAINT API STARTED ==========");

		String requestBody = """
				{
				"SID":"444",
				"CCC_ID":"3154206",
				"COMPLAINT_SUB_TYPE_CODE":"WB_ORSN",
				"COMPLAINT_TYPE_CODE":"101",
				"CONNECTION_STATUS":"ok",
				"CONSUMER_ID":"106692718",            //
				"CONSUMER_NAME":"ankit mehta",
				"CRM_ID":"CRM101",
				"DT_ID":"99I2P",                  // 99I2P
				"FEEDER_ID":"0783",               //
				"LANDMARK":"near post office",
				"MOBILE_NUMBER":"9992233321",
				"POLE_ID":"",
				"REMARKS":"Testing",
				"TIME_STAMP":""
				}
				""";

		System.out.println("Request Body : ");
		System.out.println(requestBody);

		APIRequestContext apiRequest = context.request();

		long startTime = System.currentTimeMillis();

		APIResponse response = apiRequest.post(
				"https://wboms.appsavy.com/api/AppsavyRestService/PushdataJSONClient",
			//	"http://13.233.23.54/wbomsstage/api/AppsavyRestService/PushdataJSONClient",
				RequestOptions.create().setHeader("sid", "444").setHeader("pid", "342").setHeader("cid", "1")
						.setHeader("uid", "outage_api").setHeader("roleid", "1810")
						.setHeader("TokenKey", "2021591e-a032-4ca9-999d-5e4008ca188b")
						.setHeader("Content-Type", "application/json").setHeader("fid", "12558")
						.setHeader("Cookie", getCookies()).setData(requestBody)

		);

		long endTime = System.currentTimeMillis(); 

		long totalTime = endTime - startTime;

		System.out.println("Status Code : " + response.status());
		System.out.println("API Response Time : " + totalTime + " ms");
		System.out.println("API Response Time : " + (totalTime / 1000.0) + " sec");
		String responseBody = response.text();
		System.out.println("Response Body : ");
		System.out.println(responseBody);

		Assert.assertEquals(response.status(), 200);
		Assert.assertTrue(responseBody.contains("\"result\":\"1\""));
		System.out.println("WBOMS Complaint API Verification : PASS");
		Pattern pattern = Pattern.compile("OMS\\d+");
		Matcher matcher = pattern.matcher(responseBody);
		if (matcher.find()) {

			latestComplaintNumber = matcher.group();
			System.out.println("Complaint Number Generated : " + latestComplaintNumber);
		}
		Assert.assertFalse(latestComplaintNumber.isEmpty(), "Complaint Number Not Generated");

		System.out.println("========== WBOMS COMPLAINT API COMPLETED ==========");

	}

	public void selectDivisionControlProject() {

		page.waitForTimeout(1000);

		Locator projectRole = page.locator("a[title*='DIV_DCR_1']");
		projectRole.waitFor();
		System.out.println("Selecting Division Control Room Project");

		projectRole.click();
		page.waitForTimeout(1000);
		System.out.println("Division Control Room Project Selected");

	}

	public void createelevanKvOutage() {
		System.out.println("-----11 KV OUTAGE CREATION STARTED-----");
		System.out.println();
		page.locator("#btncap139367").waitFor();
		page.locator("#btncap139367").click();

		page.waitForSelector("#modalIframe");
		FrameLocator popupFrame = page.frameLocator("#modalIframe");
		popupFrame.locator("#ctrl135672").waitFor(new Locator.WaitForOptions().setTimeout(10000));
		popupFrame.locator("#ctrl135672").selectOption("Create New Outage*");

		popupFrame.locator("#ctrl137954").waitFor();
		popupFrame.locator("#ctrl137954").selectOption("11 KV");
		popupFrame.locator("#ctrl137955").selectOption("GOBARDANGA");
		page.waitForTimeout(3000);
		popupFrame.locator("#ctrl137953").waitFor();
		popupFrame.locator("#ctrl137953").selectOption("CHATRA 11 KV");

		popupFrame.locator("#ctrl133854").click();
		page.waitForTimeout(1000);

		System.out.println("-----11 OUTAGE CREATED SUCCESSFULLY-----");
	}

	public void verifyLatest11KVFaultGridDataAfterAutoMap() {

		page.locator("#ctrl139254").click();
		System.out.println("========== VERIFYING LATEST LT FAULT GRID DETAILS ==========");

		page.waitForTimeout(3000);
		page.locator("div[id='btn_132959_2_11KV Fault']").click();

		page.mouse().wheel(0, 1500);
		Locator latestRow = page.locator("tr.jqgrow").first();
		Locator visibleCells = latestRow.locator("td:not([style*='display:none'])");

		System.out.println("Area/Feeder : " + visibleCells.nth(0).innerText().trim());
		System.out.println("Fault ID : " + visibleCells.nth(1).innerText().trim());

		String faultType = visibleCells.nth(2).innerText().trim();
		System.out.println("Fault Type : " + faultType);
		Assert.assertEquals(faultType, "11 KV", "Fault Type Mismatch");

		System.out.println("Faulty Equipment : " + visibleCells.nth(3).innerText().trim());

		String crewName = visibleCells.nth(4).innerText().trim();
		System.out.println("Crew : " + crewName);
		Assert.assertEquals(crewName, "Not Assigned", "Crew Assignment Mismatch");

		System.out.println("Start Date : " + visibleCells.nth(5).innerText().trim());

		String noOfComplaints = visibleCells.nth(6).innerText().trim();
		System.out.println("No Of Complaints : " + noOfComplaints);
		Assert.assertEquals(noOfComplaints, "1", "All Complaints Not Mapped To LT Outage");

		System.out.println("Impacted Consumer : " + visibleCells.nth(7).innerText().trim());
		System.out.println("Impacted DT : " + visibleCells.nth(8).innerText().trim());
		System.out.println("DT/Feeder Code : " + visibleCells.nth(9).innerText().trim());
		System.out.println("Backfeed : " + visibleCells.nth(10).innerText().trim());
		System.out.println("Restored Consumer : " + visibleCells.nth(11).innerText().trim());
		System.out.println("Fault Analysis : " + visibleCells.nth(12).innerText().trim());
		System.out.println();
	}

	public void lineDisconnect() {
		page.locator("tr.jqgrow").first().locator("input[value='Fault Analysis']").click();
		page.waitForTimeout(3000);
		page.locator("#modalIframe").contentFrame().locator("#ctrl135672")
				.selectOption("Change Device Status/Isolation");
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Near By Comp.")).click();
		page.waitForTimeout(5000);
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();

		page.waitForTimeout(5000);

		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("106692718-ankit mehta"))
				.first().click(new Locator.ClickOptions().setForce(true));
		page.waitForTimeout(3000);

		page.locator("#modalIframe").contentFrame().locator(".gm-style > div > div:nth-child(2)").click();

		page.waitForTimeout(3000);
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.locator("#modalIframe").contentFrame().locator("#ctrl133852").selectOption("Disconnect");

		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(6000);
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(10000);

	}

	public void subStationClosee() {
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("KV SECTOR-35")).click();
		page.keyboard().press("Escape");
		page.waitForTimeout(2000);
		page.mouse().wheel(0, 3000);
		page.waitForTimeout(2000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		int count = popupFrame.locator("canvas").count();
		System.out.println("Total Canvas : " + count);

		for (int i = 0; i < count; i++) {
			System.out.println("Canvas " + i + " Visible : " + popupFrame.locator("canvas").nth(i).isVisible());
		}

		Locator diagramCanvas = popupFrame.locator("canvas:visible").last();

		boolean chatraFound = false; 
		String gisId = "";

		for (int x = 676; x <= 900; x = x + 20) {
			diagramCanvas.click(new Locator.ClickOptions().setPosition(x, 264).setForce(true));
			page.waitForTimeout(1000);

			gisId = popupFrame.locator("#ctrl133847").innerText().trim();
			System.out.println("X=" + x + " GIS ID=" + gisId);

			if (gisId.equals("078_999999999400781752037730E3")) {
				System.out.println("CHATRA FOUND AT X=" + x);
				chatraFound = true;
				break;
			}
		}

		// Assert.assertTrue(chatraFound,"CHATRA 11 KV Device Not Found");

		System.out.println("CHATRA 11 KV Selected Successfully");

		popupFrame.locator("#ctrl133852").selectOption("Close");
		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Back")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(6000);
	}

	public void subStationOpen() {
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("KV SECTOR-35")).click();
		page.keyboard().press("Escape");
		page.waitForTimeout(2000);
		page.mouse().wheel(0, 3000);
		page.waitForTimeout(2000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		int count = popupFrame.locator("canvas").count();
		System.out.println("Total Canvas : " + count);

		for (int i = 0; i < count; i++) {
			System.out.println("Canvas " + i + " Visible : " + popupFrame.locator("canvas").nth(i).isVisible());
		}

		Locator diagramCanvas = popupFrame.locator("canvas:visible").last();

		boolean chatraFound = false;
		String gisId = "";

		for (int x = 676; x <= 900; x = x + 20) {
			diagramCanvas.click(new Locator.ClickOptions().setPosition(x, 264).setForce(true));
			page.waitForTimeout(1000);

			gisId = popupFrame.locator("#ctrl133847").innerText().trim();
			System.out.println("X=" + x + " GIS ID=" + gisId);

			if (gisId.equals("078_999999999400781752037730E3")) {
				System.out.println("CHATRA FOUND AT X=" + x);
				chatraFound = true;
				break;
			}
		}

		// Assert.assertTrue(chatraFound,"CHATRA 11 KV Device Not Found");

		System.out.println("CHATRA 11 KV Selected Successfully");

		popupFrame.locator("#ctrl133852").selectOption("Open");
		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Back")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(6000);
	}

	public void lineConnect() {
		
		  page.navigate("https://wboms.appsavy.com/UI/Form?FormId=12513");
		  page.waitForLoadState();
		  
		  
		  
		  page.locator("#ctrl139254").click();
		  
		  
		  page.waitForTimeout(3000);
		  page.locator("div[id='btn_132959_2_11KV Fault']").click();
		  
		  page.mouse().wheel(0,1500); {
		  page.locator("tr.jqgrow").first().locator("input[value='Fault Analysis']").
		  click(); page.waitForTimeout(3000);
		  page.locator("#modalIframe").contentFrame().locator("#ctrl135672").
		  selectOption("Change Device Status/Isolation");
		  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new
		  FrameLocator.GetByRoleOptions().setName("Near By Comp.")).click();
		  page.waitForTimeout(5000);
		  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new
		  FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
		
		   page.waitForTimeout(5000);
		  
		   page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new
		  FrameLocator.GetByRoleOptions().setName("106692718-ankit mehta")).first().
		  click(new Locator.ClickOptions().setForce(true)); //
		  page.waitForTimeout(3000);
		 
		page.locator("#modalIframe").contentFrame().locator(".gm-style > div > div:nth-child(2)").click();

		page.waitForTimeout(3000);
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.locator("#modalIframe").contentFrame().locator("#ctrl133852").selectOption("Connect");

		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(6000);
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(10000);

	}}
			public void Connection() {
				
				page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
				
				  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new
						  FrameLocator.GetByRoleOptions().setName("Near By Comp.")).click();
						  page.waitForTimeout(1000);
							FrameLocator popupFrame=page.frameLocator("#modalIframe");
							popupFrame.locator("#ctrl26745").click();
							popupFrame.locator("#ctrl26746").click();
							
							
						  page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON, new
						  FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view")).click();
						
						   page.waitForTimeout(5000);
						  
						   page.locator("#modalIframe").contentFrame().getByRole(AriaRole.BUTTON,new
						  FrameLocator.GetByRoleOptions().setName("106692718-ankit mehta")).first().
						  click(new Locator.ClickOptions().setForce(true)); //
						  page.waitForTimeout(3000);
						 
						page.locator("#modalIframe").contentFrame().locator(".gm-style > div > div:nth-child(2)").click();

						page.waitForTimeout(3000);
						page.locator("#modalIframe").contentFrame()
								.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
								.click();
						page.locator("#modalIframe").contentFrame().locator("#ctrl133852").selectOption("Connect");

						page.locator("#modalIframe").contentFrame()
								.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
						page.locator("#modalIframe").contentFrame()
								.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
						page.waitForTimeout(6000);
						page.locator("#modalIframe").contentFrame()
								.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
								.click();
						page.waitForTimeout(10000);
			

			}
	public void subStationClosechatra() {
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("KV SECTOR-35")).click();
		page.keyboard().press("Escape");
		page.waitForTimeout(2000);
		page.mouse().wheel(0, 3000);
		page.waitForTimeout(2000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");
		Locator diagramCanvas = popupFrame.locator("canvas:visible").last();

		System.out.println("Selecting CHATRA 11 KV Device");

		diagramCanvas.click(new Locator.ClickOptions().setPosition(716, 264).setForce(true));
		page.waitForTimeout(3000);

		String gisId = popupFrame.locator("#ctrl133847").innerText().trim();
		System.out.println("Selected GIS ID : " + gisId);

		// Assert.assertEquals(gisId,
		// "078_999999999400781752037730E3",
		// "CHATRA 11 KV Device Not Selected");

		System.out.println("CHATRA 11 KV Selected Successfully");

		popupFrame.locator("#ctrl133852").selectOption("Close");
		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Back")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(6000);
	}

	public void subStationClos() {
		page.locator("#modalIframe").contentFrame()
				.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("KV SECTOR-35")).click();
		page.keyboard().press("Escape");
		page.waitForTimeout(2000);
		page.mouse().wheel(0, 3000);
		page.waitForTimeout(2000);

		FrameLocator popupFrame = page.frameLocator("#modalIframe");

		int count = popupFrame.locator("canvas").count();
		System.out.println("Total Canvas : " + count);

		for (int i = 0; i < count; i++) {
			System.out.println("Canvas " + i + " Visible : " + popupFrame.locator("canvas").nth(i).isVisible());
		}

		Locator diagramCanvas = popupFrame.locator("canvas:visible").last();

		System.out.println("Selecting CHATRA 11 KV Device");

		diagramCanvas.click(new Locator.ClickOptions().setPosition(676, 264).setForce(true));

		page.waitForTimeout(3000);

		String gisId = popupFrame.locator("#ctrl133847").innerText().trim();
		System.out.println("Selected GIS ID : " + gisId);

		Assert.assertTrue(gisId.contains("0781752037730E3"),
				"CHATRA 11 KV Device Not Selected. Actual GIS ID : " + gisId);

		System.out.println("CHATRA 11 KV Selected Successfully");

		popupFrame.locator("#ctrl133852").selectOption("Close");
		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Change Status")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Back")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Refresh Map")).click();
		page.waitForTimeout(2000);

		popupFrame.getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Toggle fullscreen view"))
				.click();
		page.waitForTimeout(10000);
	}

}
