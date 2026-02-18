package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Basepage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public Basepage(Object driver2) {
        this.driver = (WebDriver) driver2;
        this.wait = new WebDriverWait((WebDriver) driver2, Duration.ofSeconds(15));
    }

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void waitForPageLoad() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        wait.until(d -> js.executeScript("return document.readyState").equals("complete"));
    }
}
