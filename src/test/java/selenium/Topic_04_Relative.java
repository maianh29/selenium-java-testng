package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_04_Relative {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.get("https://live.techpanda.org/index.php/catalogsearch/advanced/");
    }

    @Test
    public void TC_01_Selenium_Locator() {
        By expectedBy = RelativeLocator.with(By.tagName("input"))
                .below(By.id("sku"))
                .toLeftOf(By.id("price_to"));
        String attributeValue = driver.findElement(expectedBy).getDomAttribute("name");
        System.out.println(attributeValue);
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
