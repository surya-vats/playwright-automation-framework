package wbomstest;



import org.testng.Assert;

import org.testng.annotations.Test;

import wboms.BaseTest;
import wboms.CreateUserPage_LDAP_Yes;
 

 
 
public class CreateUserTest_LDAP_Yes extends BaseTest{	

	int loginAttempt=0;

	@Test(priority = 0)

	public void loginAndcreateNewUser() {

		// 1. Create the object by passing the 'page' variable

        CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

        // 2. Call the methods

        ldapPage.LDAP_Registration();

	}

	@Test(priority = 1)

	public void loginNewUserValidCredentials() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("123456");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 2)

	public void loginNewUserValidUsernameInvalidPass_Blank() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="Enter Password.";

		String ActualAlertText=ldapPage.LoginNewUser("");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 3)

	public void loginNewUserValidUsernameInvalidPass_whitespaces() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("   ");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 4)

	public void loginNewUserInvalidUsernameInvalidPass_reversepass() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("654321");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 5)

	public void loginNewUserInvalidUsernameInvalidPass_alphabets() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("abcdef");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 6)

	public void loginNewUserInvalidUsernameInvalidPass_AllCaps() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("abcdef");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

	@Test(priority = 5)

	public void loginNewUserInvalidUsernameInvalidPass_longerthan8char() {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="No such username or password";

		String ActualAlertText=ldapPage.LoginNewUser("abcdefABCDEF123432");  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

	}

//	@Test(priority = 4)

//	public void loginNewUserInvalidUsernameValidPass() {

//		// 1. Create the object by passing the 'page' variable

//		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

//		// 2. Call the methods

//		String ExpectedAlertText="No such username or password";

//		String ActualAlertText=ldapPage.LoginNewUser();  

//		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

//		

//	}

//	@Test(priority = 2)

	public void loginNewUser2() throws InterruptedException {

		// 1. Create the object by passing the 'page' variable

		CreateUserPage_LDAP_Yes ldapPage = new CreateUserPage_LDAP_Yes(page);        

		// 2. Call the methods

		String ExpectedAlertText="New password length must be greater or equal to 8 characters , must contain at least one digit and one special character";

		String ActualAlertText=ldapPage.LoginNewUser2();  

		Assert.assertEquals(ActualAlertText, ExpectedAlertText, "The login alert text did not match!...No such username or password");

		Thread.sleep(2000);

		}
 
 
}

 