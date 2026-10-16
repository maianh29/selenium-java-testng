package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 55

public class Topic_23_Wait_PV_ExplicitWait_I {
    WebDriver driver;
    WebDriverWait explicitWait;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @Test
    public void TC_05_LessThan(){
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.get("https://automationfc.github.io/dynamic-loading/");

        //Trc khi click thì wait clickable (ko cần)
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button")));
        driver.findElement(By.cssSelector("button")).click();

        //1. loading icon đang hiển thị -> wait cho loading icon biến mất
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div#loading")));

        //hoặc

        //2. Trc khi getText thì wait for text
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4")));
        //explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("h4"),"Hello World!"));
        //explicitWait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h4"),"Hello World!"));
        Assert.assertEquals(driver.findElement(By.cssSelector("h4")).getText(),"Hello World!");
    }

    @Test
    public void TC_05_Equal(){
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://automationfc.github.io/dynamic-loading/");

        driver.findElement(By.cssSelector("button")).click();

        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div#loading")));

        Assert.assertEquals(driver.findElement(By.cssSelector("h4")).getText(),"Hello World!");
    }

    @Test
    public void TC_06_MoreThan(){
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://automationfc.github.io/dynamic-loading/");

        driver.findElement(By.cssSelector("button")).click();

        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4")));

        Assert.assertEquals(driver.findElement(By.cssSelector("h4")).getText(),"Hello World!");
    }

    @Test
    public void TC_07_Explicit(){
        driver.get("https://demos.telerik.com/aspnet-ajax/ajaxloadingpanel/functionality/explicit-show-hide/defaultcs.aspx");

        explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("span.label"),"No Selected Dates to display."));
        Assert.assertEquals(driver.findElement(By.cssSelector("span.label")).getText(),"No Selected Dates to display.");

        //explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td/a[text()='13']")));
        driver.findElement(By.xpath("//a[text()=13]")).click();

        // Waiting Loading icon biến mất
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.raDiv")));
        Assert.assertEquals(driver.findElement(By.cssSelector("span.label")).getText(),"Tuesday, October 13, 2026");

        driver.findElement(By.xpath("//a[text()=22]")).click();
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@class='rcSelected']/a[text()=22]")));

        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.RadCalendar")));
        explicitWait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("span.label"),"Thursday, October 22, 2026"));
        Assert.assertTrue(driver.findElement(By.cssSelector("span.label")).getText().contains("Thursday, October 22, 2026"));
        /*
        Assert.assertEquals(
                driver.findElement(By.cssSelector("span.label")).getText(),
                "Tuesday, October 13, 2026\nThursday, October 22, 2026"
        );

         */


    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
