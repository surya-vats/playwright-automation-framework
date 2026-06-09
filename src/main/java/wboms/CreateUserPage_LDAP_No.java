package wboms;



import java.util.Random;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
 
import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;
 
public class CreateUserPage_LDAP_No extends BaseTest {

    String LDAP = "No"; // case sensitive (Yes/No)

    // 1. Make the variable STATIC so it is shared across all instances of this class

    static String sharedMobile; 

    static String randomPass; 

 
    public CreateUserPage_LDAP_No(Page page) {

    	this.page=page;

        // 2. ONLY generate a new number if one hasn't been generated yet

        if (sharedMobile == null) {

            sharedMobile = generateIndianMobileNumber();

        }

        if (randomPass == null) {

        	randomPass = generatePassSixCharecter();

        }

    }   
 
    public void LDAP_Registration() {       

        userCreation(sharedMobile);       

    }
 
    public String  LoginNewUser(String pass) {    

       return  loginNewUser(sharedMobile,pass);

    }   

    public void   ResetPassword(String password) {    

    	ResetPassword_NewUser(password);

//    	System.out.println("33........................."+res);

//    	page.pause();

    }   

    public void   ResetPassword2() {    

    	ResetPassword2_NewUser();

//    	System.out.println("33........................."+res);

//    	page.pause();

    }   

    public void   ReloginAfterChnagingPass(String password) {    

    	loginNewUserByChangedPassword(sharedMobile,password);

    }   

//    public String  LoginNewUser2() {    

//    	return  loginNewUser2(sharedMobile);

//    	

//    }   
 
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

    public String generatePassSixCharecter() {

    	String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890!@#$%^&*()_+";

        StringBuilder sb = new StringBuilder();

        Random random = new Random();
 
        for (int i = 0; i < 6; i++) {

            int index = random.nextInt(alphabet.length());

            sb.append(alphabet.charAt(index));

        }
 
        return sb.toString(); // Returns something like "aBxdEf"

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


        return alertMessage[0];

    }

    public void  ResetPassword_NewUser(String password){

//    	page.navigate("https://wboms.appsavy.com/");

    	 page.locator("#txtoldpassword").click();

         page.locator("#txtoldpassword").fill("123456");

         page.locator("#txtnewpassword").click();

         page.locator("#txtnewpassword").fill(password);

         page.locator("#retypepassword").click();

         page.locator("#retypepassword").fill(password);

         System.out.println("Pass for relogin is: "+password);

         page.onceDialog(dialog -> {

           System.out.println(String.format("Dialog message: %s", dialog.message()));

//           dialog.dismiss();

         });

         page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Change Password")).click();

    }    

    public void  ResetPassword2_NewUser(){

//    	page.navigate("https://wboms.appsavy.com/");

    	page.locator("#txtoldpassword").click();

    	page.locator("#txtoldpassword").fill("123456");

    	page.locator("#txtnewpassword").click();

    	page.locator("#txtnewpassword").fill("Test@123");

    	page.locator("#retypepassword").click();

    	page.locator("#retypepassword").fill("Test@1234");

//    	System.out.println("Pass for relogin is: "+password);

    	page.onceDialog(dialog -> {

    		System.out.println(String.format("Dialog message: %s", dialog.message()));

//           dialog.dismiss();

    	});

    	page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Change Password")).click();

    }    

    public void loginNewUserByChangedPassword(String mobile,String password) {

    	 page.getByPlaceholder("UserID").click();

         page.getByPlaceholder("UserID").fill(mobile);

         page.getByPlaceholder("Password").click();

         page.getByPlaceholder("Password").fill(password);

         System.out.println("167.......................................");

         page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" LOG IN")).click();

   page.getByText("Welcome to").click();

         assertThat(page.locator("#lblProjectName")).containsText("Welcome to");         

    }



}
 