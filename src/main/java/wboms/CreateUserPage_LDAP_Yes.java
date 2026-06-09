package wboms;



import java.util.Random;
 
import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
public class CreateUserPage_LDAP_Yes extends BaseTest {

    String LDAP = "Yes"; // case sensitive (Yes/No)

    // 1. Make the variable STATIC so it is shared across all instances of this class

    static String sharedMobile; 

 
    public CreateUserPage_LDAP_Yes(Page page) {

    	this.page=page;

        // 2. ONLY generate a new number if one hasn't been generated yet

        if (sharedMobile == null) {

            sharedMobile = generateIndianMobileNumber();

        }

    }   
 
    public void LDAP_Registration() {       

        userCreation(sharedMobile);       

    }
 
    public String  LoginNewUser(String pass) {    

       return  loginNewUser(sharedMobile,pass);

    }   

    public String  LoginNewUser2() {    

    	return  loginNewUser2(sharedMobile);

    }   
 
    public String generateIndianMobileNumber() {

        Random random = new Random();

        StringBuilder mobileNumber = new StringBuilder();
 
        // 1. Pick a valid starting digit (6, 7, 8, or 9)

        int[] validStartingDigits = {6, 7, 8, 9};

        int firstDigit = validStartingDigits[random.nextInt(validStartingDigits.length)];

        mobileNumber.append(firstDigit);
 
        // 2. Generate the remaining 9 digits (0 through 9)

        for (int i = 0; i < 9; i++) {

            mobileNumber.append(random.nextInt(10)); 

        }
 
        return mobileNumber.toString();

    }
 
    public void userCreation(String mobile) {       

        page.getByTitle("admin,1809").click();

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Outage OUTAGE")).click();

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars")).click();

        page.getByPlaceholder("Search").click();

        page.getByPlaceholder("Search").fill("user");

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("User Creation").setExact(true)).click();

        page.locator("#ctrl148114").selectOption("12500");

        page.locator("#ctrl148113").selectOption("1");

        page.locator("#ctrl148116").selectOption("1");

        page.locator("#ctrl148119").selectOption("");

        page.locator("#ctrl148119").selectOption("4");

        page.getByText("Division--Select--HABRA (O").click();

        page.locator("#ctrl148115").selectOption("");

        page.locator("#ctrl148115").selectOption("1");

        page.locator("#ctrl148117").selectOption("2");

        page.locator("#ctrl148127").selectOption("1888");

        page.locator("#ctrl148162").click();

        page.locator("#ctrl148162").fill("Aditya");

        page.locator("#ctrl148131").click();

        page.locator("#ctrl148131").fill(mobile);

        page.locator("#ctrl148129").click();

        page.locator("#ctrl148129").fill(mobile);

        System.out.println("Random mobile Number used in Registration: " + mobile);

        page.locator("#ctrl148163").selectOption(LDAP);

        // 1. Set up the listener FIRST (Before you click Save)

        page.onDialog(dialog -> {

            System.out.println("Alert text was: " + dialog.message());          

            dialog.accept(); 

        });
 
        page.locator("#ctrl148141").click();

    }
 
//    public void  loginNewUser(String mobile){

//        page.navigate("https://wboms.appsavy.com/");

//        page.getByPlaceholder("UserID").click();

//        page.getByPlaceholder("UserID").fill(mobile);

//        

//        

//        System.out.println("Mobile number used in Login: " + mobile);

//        

//        page.getByPlaceholder("Password").click();

//        page.getByPlaceholder("Password").fill("123456");

//        page.onceDialog(dialog -> {

//            System.out.println(String.format("Dialog message: %s", dialog.message()));

//            

//        });

//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

//        

//    }

    public String loginNewUser(String mobile, String pass){

        page.navigate("https://wboms.appsavy.com/");

        page.getByPlaceholder("UserID").fill(mobile);

        page.getByPlaceholder("Password").fill(pass);
 
        // 1. Create an empty String array of size 1 outside the block

        String[] alertMessage = new String[1];
 
        // 2. Set up the listener

        page.onceDialog(dialog -> {

            // 3. Save the dialog message into the first slot of the array

        	System.out.println(String.format("Dialog message: %s", dialog.message()));

            alertMessage[0] = dialog.message();

//            dialog.accept(); // Don't forget to accept/dismiss it!

        });
 
        // 4. Click the button to trigger the alert

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();
 
        // 5. Read the variable outside the block!

        System.out.println("The text on alert popup is : " + alertMessage[0]);

//        page.pause();

        return alertMessage[0];

    }

    public String loginNewUser2(String mobile){

//    	page.navigate("https://wboms.appsavy.com/");

    	 page.locator("#txtoldpassword").click();

         page.locator("#txtoldpassword").fill("123456");

         page.locator("#txtnewpassword").click();

         page.locator("#txtnewpassword").fill("Sandeep@123");

         page.locator("#retypepassword").click();

         page.locator("#retypepassword").fill("Sandeep@123");

         page.onceDialog(dialog -> {

           System.out.println(String.format("Dialog message: %s", dialog.message()));

           dialog.dismiss();

         });

         page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Change Password")).click();

//    	////////////////////////////////////////

////    	page.getByPlaceholder("UserID").fill(mobile);

////    	page.getByPlaceholder("Password").fill("123456");

////    	

////    	// 1. Create an empty String array of size 1 outside the block

    	String[] alertMessage = new String[1];

//    	

//    	// 2. Set up the listener

    	page.onceDialog(dialog -> {

    		// 3. Save the dialog message into the first slot of the array

    		System.out.println(String.format("Dialog message: %s", dialog.message()));

    		alertMessage[0] = dialog.message();

//            dialog.accept(); // Don't forget to accept/dismiss it!

    	});

//    	

    	// 4. Click the button to trigger the alert

    	page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

    	// 5. Read the variable outside the block!

    	System.out.println("The text on alert popup is : " + alertMessage[0]);

    	page.pause();

    	return alertMessage[0];

    }

}
 