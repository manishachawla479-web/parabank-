package Tests;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import utilities.Utility_prop;

public class BaseClass {
	WebDriver driver;
	WebDriverWait wait;
  
  @BeforeSuite
  public void beforeSuite() throws IOException {
	  ChromeOptions options =new ChromeOptions();
	  options.addArguments("start-maximized");
	  driver = new RemoteWebDriver(
			  URI.create("http://192.168.1.114:4444/").toURL(),
			  options
			  );
			  		
	  
	 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  driver.get(Utility_prop.readProperty().getProperty("baseUrl"));
	  
  }

  @AfterSuite
  public void afterSuite() {
	  
  }

}
