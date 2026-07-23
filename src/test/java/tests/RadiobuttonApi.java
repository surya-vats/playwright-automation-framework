package tests;




import org.testng.Assert;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import framework.BaseTest;
import framework.ControlAPI;
import framework.ControlRequest;
import framework.RequestBuilder;
import framework.UIUtil;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Locator;

public class RadiobuttonApi extends BaseTest {

    int formId = 34049;
    String requestId = "7289049067";
    String controlId = "110023";

    UIUtil ui;

 // ===== BASIC =====
    String expectedControlId = "109488";
    String expectedCaptiontext = "My Radio Button"; 
    String expectedDefaultValue = "mehta";
    String expectedEnabled = "Y";
    String expectedVisibility = "Y";

    // ===== CAPTION FONT =====
    String expectedCaptionFontSize = "10";
    String expectedCaptionFontStyle = "underline";
    String expectedCaptionFontColor = "#ffffff";
    String expectedCaptionFontFace = "Arial";
    String expectedCaptionBackgroundColor = "#aaaaaa";

    // ===== VALUE FONT =====
    String expectedValueFontSize = "22";
    String expectedValueFontStyle = "Italic";
    String expectedValueFontColor = "#c9e114";
    String expectedValueFontFace = "Helvetica";
    String expectedValueBackgroundColor = "#e22222";

    // ===== LAYOUT =====
    String expectedControlWidth = "5";
    String expectedCaptionType = "Left";
    String expectedOrientation = "vertical";

    // ===== EXTRA =====
    String expectedMaxLength = "3";

    // ================== SETUP ==================
    @BeforeClass
    public void setup() {

        System.out.println("\n=== STEP 1: UI LOGIN + NAVIGATION ===");

        ui = new UIUtil(page);
        ui.clickAdmin();
        ui.clickThreeDot();
        ui.radioButton();

        System.out.println("\n=== STEP 2: API HIT ===");

        ControlRequest.Changes ch = new ControlRequest.Changes();

     // ===== BASIC =====
     ch.CONTROL_ID = expectedControlId;
     ch.CAPTION = expectedCaptiontext;
    // ch.TO_BE_SAVED = expectedToBeSaved;
     ch.DEFAULT_VALUE = expectedDefaultValue;
     ch.ENABLED = expectedEnabled;
     ch.VISIBILITY = expectedVisibility;

     // ===== CAPTION FONT =====
     ch.CAPTION_FONT_SIZE = expectedCaptionFontSize;
     ch.CAPTION_FONT_STYLE = expectedCaptionFontStyle;
     ch.CAPTION_FONT_COLOR = expectedCaptionFontColor;
     ch.CAPTION_FONT_FACE = expectedCaptionFontFace;
     ch.CAPTION_BACKGROUND_COLOR = expectedCaptionBackgroundColor;

     // ===== VALUE FONT =====
     ch.VALUE_FONT_SIZE = expectedValueFontSize;
     ch.VALUE_FONT_STYLE = expectedValueFontStyle;
     ch.VALUE_FONT_COLOR = expectedValueFontColor;
   
     ch.VALUE_FONT_FACE = expectedValueFontFace;
     ch.VALUE_BACKGROUND_COLOR = expectedValueBackgroundColor;

     // ===== LAYOUT =====
     ch.CONTROL_WIDTH = expectedControlWidth;
     ch.CAPTION_TYPE = expectedCaptionType;
     ch.ORIENTATION = expectedOrientation;

     // ===== EXTRA =====
     ch.MAX_LENGTH = expectedMaxLength;
     
        ControlRequest req = RequestBuilder.build(formId, requestId, controlId, ch);

        APIResponse res = ControlAPI.post(request, req);
        
        ObjectMapper mapper = new ObjectMapper();
        try {
            String json = mapper.writeValueAsString(req);
            System.out.println(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Status Code: " + res.status());
        Assert.assertEquals(res.status(), 200);

        System.out.println("\n=== STEP 3: UI REFRESH ===");
        ui.radioButtonafterapi();

        System.out.println("\n=== SETUP DONE ===\n");
    }

 // ========= TEST 1 =========
    @Test(priority = 1, description = "Verify Caption Font Size is updated via API and reflected correctly on UI")
 
 public void verifyCaptionFontSize() {

        Locator label = page.locator("#lblCap" + controlId);

        String actualFontSizeFromUI = label
                .evaluate("el => getComputedStyle(el).fontSize")
                .toString();

        
        String expectedFontSizeFromAPI = expectedCaptionFontSize + "px";
        System.out.println("Expected Caption Font Size (API): " + expectedFontSizeFromAPI);
        System.out.println("Actual Caption Font Size (UI): " + actualFontSizeFromUI);

        Assert.assertEquals(
            actualFontSizeFromUI,
            expectedFontSizeFromAPI,
            "Font Size mismatch! API vs UI not matching"
        );
    }

    // ========= TEST 2 =========
    @Test(priority = 2, description = "Verify Caption Font Color is updated via API and reflected correctly on UI")
    public void verifyCaptionFontColor() {

        Locator label = page.locator("#lblCap" + controlId);

        String actualFontColor = label.evaluate("el => getComputedStyle(el).color").toString();

  
        String hex = expectedCaptionFontColor.replace("#", "");
        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);

        String expectedFontColor = "rgb(" + r + ", " + g + ", " + b + ")";
        
        
        System.out.println("Expected Caption Font Color (API): " + expectedFontColor);
        System.out.println("Actual  Caption Font Color (UI): " + actualFontColor);

        Assert.assertEquals(
            actualFontColor,
            expectedFontColor,
            "Font Color mismatch! API vs UI not matching"
        );
    }

    // ========= TEST 3 =========
    @Test(priority = 3, description = "Verify Caption Font Family is updated via API and reflected correctly on UI")
    public void verifyCaptionFontFamily() {

    	  Locator label = page.locator("#lblCap" + controlId);

    
    	    String actualFontFamilyFromUI = label
    	            .evaluate("el => getComputedStyle(el).fontFamily")
    	            .toString();

    	 
    	    String expectedFontFamilyFromAPI = expectedCaptionFontFace;

    	    System.out.println("Expected  Caption Font Family (API): " + expectedCaptionFontFace);
    	    System.out.println("Actual Caption Font Family (UI): " + actualFontFamilyFromUI);

    	    Assert.assertTrue(
    	    		actualFontFamilyFromUI.toLowerCase().contains(expectedCaptionFontFace.toLowerCase()),
    	        "Font Family mismatch! API vs UI not matching"
    	    );
    }

    // ========= TEST 4 =========
    @Test(priority = 4, description = "Verify Caption Font Style is updated via API and reflected correctly on UI")

 public void verifyCaptionFontStyle() {

     Locator label = page.locator("#lblCap" + controlId);

     String expectedFontStyleFromAPI = expectedCaptionFontStyle.toLowerCase();

 
     String actualFontStyleFromUI = "";

     if (expectedFontStyleFromAPI.equals("underline")) {

         actualFontStyleFromUI = label
                 .evaluate("el => getComputedStyle(el).textDecorationLine")
                 .toString();

     } else if (expectedFontStyleFromAPI.equals("italic")) {

         actualFontStyleFromUI = label
                 .evaluate("el => getComputedStyle(el).fontStyle")
                 .toString();

     } else if (expectedFontStyleFromAPI.equals("bold")) {

         actualFontStyleFromUI = label
                 .evaluate("el => getComputedStyle(el).fontWeight")
                 .toString();

       
         expectedFontStyleFromAPI = "700";
     }


     System.out.println("Expected  Caption Font Style (API): " + expectedFontStyleFromAPI);
     System.out.println("Actual Caption Font Style (UI): " + actualFontStyleFromUI);


     Assert.assertTrue(
         actualFontStyleFromUI.toLowerCase().contains(expectedFontStyleFromAPI),
         "Font Style mismatch! API vs UI not matching"
     );
 }

    // ========= TEST 5 =========
    @Test(priority = 5, description = "Verify Caption Background Color is updated via API and reflected correctly on UI")
    public void verifyCaptionBackgroundColor() {
        Locator label = page.locator("#lblCap" + controlId);

        String actualBackgroundColorFromUI = label
                .evaluate("el => getComputedStyle(el).backgroundColor")
                .toString();

        String hex = expectedCaptionBackgroundColor.replace("#", "");
        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);

        String expectedBackgroundColorFromAPI = "rgb(" + r + ", " + g + ", " + b + ")";
   
        System.out.println("Expected  Caption Background Color (API): " + expectedBackgroundColorFromAPI);
        System.out.println("Actual Caption Background Color (UI): " + actualBackgroundColorFromUI);

  
        Assert.assertEquals(
            actualBackgroundColorFromUI,
            expectedBackgroundColorFromAPI,
            "Background Color mismatch! API vs UI not matching"
        );
    }
    
 
    
    
    @Test(priority = 6, description = "Verify Value Font Size is updated via API and reflected correctly on UI")
    public void verifyValueFontSize() {
    	
    	  String valueText = expectedDefaultValue;

          Locator value = page.locator("#lbl" + valueText + "_" + controlId);

      

        String actualValueFontSizeFromUI = value
                .evaluate("el => getComputedStyle(el).fontSize")
                .toString();


        String expectedValueFontSizeFromAPI = expectedValueFontSize + "px";
        
 
        System.out.println("Expected Value Font Size (API): " + expectedValueFontSizeFromAPI);
        System.out.println("Actual Value Font Size (UI): " + actualValueFontSizeFromUI);

      
        Assert.assertEquals(
            actualValueFontSizeFromUI,
            expectedValueFontSizeFromAPI,
            "Value Font Size mismatch! API vs UI not matching"
        );
    }
    
    @Test(priority = 7, description = "Verify Value Font Color is updated via API and reflected correctly on UI")
    public void verifyValueFontColor() {

    	  String valueText = expectedDefaultValue;

          Locator value = page.locator("#lbl" + valueText + "_" + controlId);

        String actualValueColorFromUI = value
                .evaluate("el => getComputedStyle(el).color")
                .toString();

        String hex = expectedValueFontColor.replace("#", "");
        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);

        String expectedValueColorFromAPI = "rgb(" + r + ", " + g + ", " + b + ")";
 
        System.out.println("Expected Value Font Color (API): " + expectedValueColorFromAPI);
        System.out.println("Actual Value Font Color (UI): " + actualValueColorFromUI);

    
        Assert.assertEquals(
            actualValueColorFromUI,
            expectedValueColorFromAPI,
            "Value Font Color mismatch! API vs UI not matching"
        );
    }
   
  
    @Test(priority = 8, description = "Verify Value Font Family is updated via API and reflected correctly on UI")
    public void verifyValueFontFamily() {

        String valueText = expectedDefaultValue;

        Locator value = page.locator("#lbl" + valueText + "_" + controlId);

        String actualFontFamilyFromUI = value
                .evaluate("el => getComputedStyle(el).fontFamily")
                .toString()
                .toLowerCase()
                .replace("\"", "")
                .trim();

        System.out.println("Actual Value Font Family (UI): " + actualFontFamilyFromUI);
        System.out.println("Expected Value Font Family (API): " + expectedValueFontFace);

        boolean match = false;

        for (String font : actualFontFamilyFromUI.split(",")) {
            if (font.trim().equals(expectedValueFontFace.toLowerCase())) {
                match = true;
                break;
            }
        }

        Assert.assertTrue(match, "Font Family mismatch! Actual: " + actualFontFamilyFromUI);
    }
    @Test(priority = 9, description = "Verify Value Font Style is updated via API and reflected correctly on UI")
    public void verifyValueFontStyle() {

        String valueText = expectedDefaultValue;

        Locator value = page.locator("#lbl" + valueText + "_" + controlId);

        String expectedStyleFromAPI = expectedValueFontStyle.toLowerCase();
        String actualStyleFromUI = "";

        if (expectedStyleFromAPI.equals("underline")) {
            actualStyleFromUI = value
                    .evaluate("el => getComputedStyle(el).textDecorationLine")
                    .toString();
        } else if (expectedStyleFromAPI.equals("italic")) {
            actualStyleFromUI = value
                    .evaluate("el => getComputedStyle(el).fontStyle")
                    .toString();
        } else if (expectedStyleFromAPI.equals("bold")) {
            actualStyleFromUI = value
                    .evaluate("el => getComputedStyle(el).fontWeight")
                    .toString();

            expectedStyleFromAPI = "700"; // bold = 700
        }

        System.out.println("Expected Value Font Style (API): " + expectedStyleFromAPI);
        System.out.println("Actual Value Font Style (UI): " + actualStyleFromUI);

        Assert.assertTrue(
                actualStyleFromUI.toLowerCase().contains(expectedStyleFromAPI),
                "Font Style mismatch! API vs UI not matching"
        );
    }
 
    @Test(priority = 10, description = "Verify Value Background Color is updated via API and reflected correctly on UI")
    public void verifyValueBackgroundColor() {

        String valueText = expectedDefaultValue;

        Locator value = page.locator("#lbl" + valueText + "_" + controlId);

        String actualColorFromUI = value
                .evaluate("el => getComputedStyle(el).backgroundColor")
                .toString();

        String hex = expectedValueBackgroundColor.replace("#", "");
        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);

        String expectedColorFromAPI = "rgb(" + r + ", " + g + ", " + b + ")";

        System.out.println("Expected Value Background Color (API): " + expectedColorFromAPI);
        System.out.println("Actual Value Background Color (UI): " + actualColorFromUI);

        Assert.assertEquals(
                actualColorFromUI,
                expectedColorFromAPI,
                "Background Color mismatch! API vs UI not matching"
        );
    }
    
    @Test(priority = 11, description = "Verify Caption Text is updated via API and reflected correctly on UI")

 public void verifyCaptionText() {

    
     Locator label = page.locator("#lblCap" + controlId);

  
     String actualCaptionFromUI = label.textContent().trim();
     page.waitForTimeout(10000);
     String expectedCaptionFromAPI = expectedCaptiontext.trim();

     System.out.println("Expected Caption Text(API): " + expectedCaptionFromAPI);
     System.out.println("Actual Caption Text  (UI): " + actualCaptionFromUI);
     Assert.assertEquals(
         actualCaptionFromUI,
         expectedCaptionFromAPI,
         " Caption mismatch! API vs UI not matching"
     );
 }
    
    @Test(priority = 12, description = "Verify Default Value is updated via API and reflected correctly on UI")
 public void verifyDefaultValue() {

	    String valueText = expectedDefaultValue;

	    Locator value = page.locator("#lbl" + valueText + "_" + controlId);

	    String actualDefaultValueFromUI = value.textContent().trim();
	    String expectedDefaultValueFromAPI = expectedDefaultValue.trim();

	    System.out.println("Expected Default Value (API): " + expectedDefaultValueFromAPI);
	    System.out.println("Actual Default Value (UI): " + actualDefaultValueFromUI);

	    Assert.assertEquals(
	            actualDefaultValueFromUI,
	            expectedDefaultValueFromAPI,
	            "Default Value mismatch! API vs UI not matching"
	    );
	}
    

 @Test(priority = 13, description = "Verify Caption is aligned on LEFT side (UI)")

 public void verifyCaptionLeftAlignment() {

     Locator caption = page.locator("#lblCap" + controlId);

     // Get alignment from UI
     String actualAlignment = caption.evaluate("el => window.getComputedStyle(el).textAlign").toString().trim().toLowerCase();
     String expectedAlignment = "left";

     System.out.println("Expected Alignment (UI): " + expectedAlignment);
     System.out.println("Actual Alignment (UI): " + actualAlignment);
     Assert.assertTrue(
    		    actualAlignment.equals("left") || actualAlignment.equals("start"),
    		    "Caption is not aligned LEFT"
    		);
     
 }
}
 
