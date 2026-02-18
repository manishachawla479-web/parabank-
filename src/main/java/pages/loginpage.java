package pages;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage extends Basepage {

    public loginpage(Object driver) {
        super(driver);
        PageFactory.initElements((SearchContext) driver, this);
        waitForPageLoad();
    }

    protected void waitForPageLoad() {
		// TODO Auto-generated method stub
		
	}

	// 🔹 Locators (OrangeHRM)
    @FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(css = ".oxd-alert-content-text")
    WebElement errorMessage;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardHeader;

    // 🔹 Actions
    public void login(String user, String pass) {
        waitForVisibility(username).clear();
        username.sendKeys(user);

        waitForVisibility(password).clear();
        password.sendKeys(pass);

        waitForClickability(loginButton).click();
    }

    // 🔹 Validation
    public boolean isLoginSuccessful() {
        try {
            return waitForVisibility(dashboardHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return waitForVisibility(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessageText() {
        return errorMessage.getText();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    public boolean isUsernameDisplayed() {
        return username.isDisplayed();
    }
}



