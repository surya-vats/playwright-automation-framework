package wbomstest;



import org.testng.Assert;

import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.CreateUserPage_LDAP_No;
 

 
public class CreateUserTest_LDAP_No extends BaseTest{	

	@Test(priority = 0)

	public void loginAndcreateNewUser() {

		// 1. Create the object by passing the 'page' variable

        CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

        // 2. Call the methods

        ldapPage.LDAP_Registration();      

	}

	@Test(priority = 1)

	public void loginNewUserInvalidPasswordOnlyAlphabets() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

//		ldapPage.LoginNewUser( mobile, String pass);

//		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser("abcdef");

//		page.pause();


	}

	@Test(priority = 2)

	public void loginNewUserInvalidPasswordSpecialCharecter() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

//		ldapPage.LoginNewUser( mobile, String pass);

//		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser("!@#$%^");

	}

	@Test(priority = 3)

	public void loginNewUserInvalidPassword_BlankValue() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

//		ldapPage.LoginNewUser( mobile, String pass);

//		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser("");

	}

	@Test(priority = 4)

	public void loginNewUserInvalidPassword_WhiteSpaces() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

//		ldapPage.LoginNewUser( mobile, String pass);

//		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser("         ");

	}

	@Test(priority = 5)

	public void loginNewUserValidCredentials() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

//		ldapPage.LoginNewUser( mobile, String pass);

//		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser("123456");


	}

	@Test(priority = 6)

	public void resetPasswordNewUserValidUserAndBothPasswordMismatch() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

		String ExpectedAlertText="Enter Password.";

		ldapPage.ResetPassword2();  

	}

	@Test(priority = 7)

	public void resetPasswordNewUserValidUsername2() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);        

		// 2. Call the methods

		String ExpectedAlertText="Enter Password.";

	ldapPage.ResetPassword("Test@123");  

//	page.pause();

		}

 
	@Test(priority = 8)

	public void reloginAfterChnagedPassword1() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_No ldapPage = new CreateUserPage_LDAP_No(page);    

		ldapPage.ReloginAfterChnagingPass("Test@123");


//		page.locator("#lblProjectName").waitFor(new com.microsoft.playwright.Locator.WaitForOptions().setTimeout(5000));

//        return "SUCCESSFUL_LOGIN";

	}
 
 
}

 