package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_03_Locator {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        //Arrange: Pre-Condition
        //Mở browser
        driver = new FirefoxDriver();

        //Mở Page
        driver.get("https://live.techpanda.org/index.php/customer/account/create/");
    }

    @Test
    public void TC_01_Selenium_Locator() {
        //Action
        //Tìm element để thao tác

        /*
        By firstNameBy = By.id("firstName");
        driver.findElement(firstNameBy);
        */
        driver.findElements(By.id("firstName"));
        driver.findElement(By.className("customer-name-middlename"));
        driver.findElement(By.name("middlename"));
        driver.findElement(By.tagName("a"));
        driver.findElement(By.linkText("MY ACCOUNT"));
        driver.findElement(By.partialLinkText("SEARCH"));
        driver.findElement(By.cssSelector("input#password"));
        driver.findElement(By.xpath("//input[@id='email_address']"));
        //Assert
        //Message/ Text/ Data
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
