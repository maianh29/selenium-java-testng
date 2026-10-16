package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.function.Function;

//Topic 59

public class Topic_23_Wait_PVIII_Page_Ready {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
    }

    @Test
    public void TC_01_() {
        driver.get("https://admin-demo.nopcommerce.com/admin/");


        driver.findElement(By.cssSelector("input#Email")).clear();
        driver.findElement(By.cssSelector("input#Email")).sendKeys("admin@yourstore.com");
        driver.findElement(By.cssSelector("input#Password")).clear();
        driver.findElement(By.cssSelector("input#Password")).sendKeys("admin");
        driver.findElement(By.cssSelector("button.login-button")).click();

        Assert.assertTrue(isPageLoadSuccess());

        driver.findElement(By.xpath("//a[text()='Logout']")).click();

        Assert.assertEquals(driver.findElement(By.cssSelector("div.page-title>h1")).getText(),"Admin area demo");
    }

    @Test
    public void TC_02_() {
        driver.get("https://api.orangehrm.com/");

        Assert.assertTrue(isLoadingInvisible());

        Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='OrangeHRM REST API Documentation']")).isDisplayed());
    }

    public boolean isPageLoadSuccess() {
        FluentWait<WebDriver> fluentWait = new FluentWait(driver);
        fluentWait.withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(100))
                .ignoring(JavascriptException.class);

        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        // Điều kiện 1
        ExpectedCondition<Boolean> jQueryLoad = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return (Boolean) jsExecutor.executeScript("return (window.jQuery != null) && (jQuery.active === 0);");
            }
        };

        // Điều kiện 2
        ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return jsExecutor.executeScript("return document.readyState").toString().equals("complete");
            }
        };
        return fluentWait.until(jQueryLoad) && fluentWait.until(jsLoad);
    }

    private boolean isLoadingIconInvisible() {
        FluentWait<WebDriver> fluentWait = new FluentWait(driver);

        fluentWait.withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(100))
                .ignoring(NoSuchElementException.class);

        return fluentWait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                //ko hiển thị
                try{
                    return !driver.findElement(By.cssSelector("div.spinner")).isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException elementDisappeared) {
                    return true;
                }

            }
        });
    }

    public boolean isLoadingInvisible(){
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(15), Duration.ofMillis(100));
        return webDriverWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.spinner")));
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
