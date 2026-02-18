package Tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.loginpage;

public class Logintest extends BaseClass {

    @Test
    public void validLoginTest() {
	   loginpage login = new loginpage(driver);
        login.login("Admin", "admin123");
        Assert.assertTrue(login.isLoginSuccessful(), "Login should be successful");
    }

    @Test
    public void invalidLoginTest() {
		loginpage login = new loginpage(driver);
        login.login("Admin", "wrongpass");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should be shown");
    }

    @Test
    public void blankLoginTest() {
		loginpage login = new loginpage(driver);
        login.login("", "");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should appear");
    }

    @Test
    public void loginPageUIValidation() {
		loginpage login = new loginpage(driver);
        Assert.assertTrue(login.isUsernameDisplayed());
        Assert.assertTrue(login.isLoginButtonDisplayed());
    }
}


