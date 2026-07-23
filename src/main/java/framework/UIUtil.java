package framework;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class UIUtil {

    private Page page;

    public UIUtil(Page page) {
        this.page = page;
    }

    public void clickAdmin() {
       
    	page.locator("text=ADMIN").first().click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public void clickThreeDot() {
        Locator menuBtn = page.locator("#clpsBar");
        menuBtn.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        menuBtn.click();
    }

	
    public void ApiUiTesting() {
   
    	page.locator("a[href*='FormId=34050']").click();
        // important wait (double load handle)
        page.waitForLoadState(LoadState.NETWORKIDLE);
        page.waitForURL("**FormId=34050**");

      
    }
    
    public void headingLabel()
    {
    	
    //	page.locator("#span11773").click();
    //	page.locator("#a33768").click();
    	page.locator("#a34049").click();
    	
    }
    
    public void HeadinglabelafterApi() {
        page.locator("#usericon").click();
        page.locator("#btnbak").click();
        page.locator("text=ADMIN[ ADMIN ]").click();
        page.locator("#clpsBar").click();
       // page.locator("#span11773").click();
    //	page.locator("#a33768").click();
        page.locator("#a34049").click();
    	
        
    
    }
    
    
    
    public void textbox()
    {
    	
    //	page.locator("#span11773").click();
    //	page.locator("#a33762").click();
    	page.locator("#a34049").click();
    	
    }
    
    public void textboxafterapi() {
        page.locator("#usericon").click();
        page.locator("#btnbak").click();
        page.locator("text=ADMIN[ ADMIN ]").click();
        page.locator("#clpsBar").click();
      //  page.locator("#span11773").click();
    //	page.locator("#a33762").click();
     page.locator("#a34049").click();
    	
        
     
    }
    
    public void multilineTextbox()
    {
    	
    //	page.locator("#span11773").click();
    //	page.locator("#a33767").click();
   	page.locator("#a34049").click();
    	
    }
    
    public void multilinetextboxafterapi() {
        page.locator("#usericon").click();
        page.locator("#btnbak").click();
        page.locator("text=ADMIN[ ADMIN ]").click();
        page.locator("#clpsBar").click();
       // page.locator("#span11773").click();
    	//page.locator("#a33767").click();
      page.locator("#a34049").click();
    	  }
       
    public void radioButton()
    {
    	
    	//page.locator("#span11773").click();
      //	page.locator("#a33766").click();
    	page.locator("#a34049").click();
    	
    }
    
    public void radioButtonafterapi() {
        page.locator("#usericon").click();
        page.locator("#btnbak").click();
        page.locator("text=ADMIN[ ADMIN ]").click();
        page.locator("#clpsBar").click();
   //   page.locator("#span11773").click();
        //	page.locator("#a33766").click();
    	page.locator("#a34049").click();
  
    	  }
       
    
  
}