package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_02_Template {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        //Arrange: Pre-Condition
        driver = new FirefoxDriver();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void TC_01_() {

    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
