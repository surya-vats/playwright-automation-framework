package uhbvntest;
import org.testng.annotations.Test;
import uhbvn.LoginPage;
public class UhbvnLoginTest {
@Test(priority=1,description="Verify UHBVN login is working")
public void verifyUhbvnLogin() {
LoginPage login=new LoginPage();
login.launchBrowser();
login.login();
login.closeBrowser();
}
}