package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.function.Function;

//Topic 58

public class Topic_23_Wait_PVII_Fluent {
    WebDriver driver;

    //1 - KHAI BÁO
    FluentWait<WebDriver> driverFluent;
    FluentWait<WebElement> driverElement;
    FluentWait<Boolean> driverBoolean;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
    }

    @Test
    public void TC_09() {
        driver.get("https://automationfc.github.io/fluent-wait/");

        WebElement countdown = waitAndFindElement("//div[@id='javascript_countdown_time']");

        Assert.assertTrue(countDownText(countdown));
    }

    private Boolean countDownText(WebElement element) {
        FluentWait<WebElement> driverElement = new FluentWait<WebElement>(element);

        driverElement.withTimeout(Duration.ofSeconds(longTimeout))
                .pollingEvery(Duration.ofMillis(100))
                .ignoring(NoSuchElementException.class);

        return driverElement.until(new Function<WebElement, Boolean>() {
            @Override
            public Boolean apply(WebElement element) {
                System.out.println(element.getText());
                return element.getText().endsWith("00");
            }
        });
    }

    @Test
    public void TC_10(){
        driver.get("https://automationfc.github.io/dynamic-loading/");
        waitAndFindElement("//div[@id='start']/button").click();

        Assert.assertEquals(waitAndGetText("//div[@id='finish']/h4"),"Hello World!");
    }

    //========== 1. LẤY RA TEXT CỦA 1 ELEMENT ==========
    private String waitAndGetText(String xpathLocator) {
        //1, 2 - KHAI BÁO & KHỞI TẠO
        FluentWait<WebDriver> driverFluent = new FluentWait<WebDriver>(driver);

        //3 - SET TIMEOUT
        // Cach 1
        //driverFluent.withTimeout(Duration.ofSeconds(10));
        //driverFluent.pollingEvery(Duration.ofMillis(100));
        //driverFluent.ignoring(NoSuchElementException.class);

        // Cach 2
        driverFluent.withTimeout(Duration.ofSeconds(longTimeout))
                .pollingEvery(Duration.ofMillis(pollingTimeout))
                .ignoring(NoSuchElementException.class);    // Nếu kiểm tra điều kiện chưa đáp ứng và gặp exception thì ignore

        //4 - ĐIỀU KIỆN
        return driverFluent.until(new Function<WebDriver, String>() {
            @Override
            public String apply(WebDriver webDriver) {
                //System.out.println("------------");
                String text = webDriver.findElement(By.xpath(xpathLocator)).getText();
                //System.out.println(text);
                return text;
            }
        });

        //Viết thành 1 đoạn code bao gồm cả 3 bước
        /*
        new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(100))
                .ignoring(NoSuchElementException.class)
                .until(new Function<WebDriver, String>() {
                    @Override
                    public String apply(WebDriver webDriver) {
                        return webDriver.findElement(By.cssSelector("")).getText();
                    }
                });
         */
    }

    //========== 2. TÌM 1 ELEMENT ==========
    //T: cần driver mới tìm element đc (R)
    //R: cái cần lấy ra (WebElement)
    private WebElement waitAndFindElement(String xpathLocator) {
        FluentWait<WebDriver> driverFluent = new FluentWait<WebDriver>(driver);

        driverFluent.withTimeout(Duration.ofSeconds(longTimeout))
                .pollingEvery(Duration.ofMillis(pollingTimeout))
                .ignoring(NoSuchElementException.class);

        return driverFluent.until(new Function<WebDriver, WebElement>() {
            @Override
            public WebElement apply(WebDriver webDriver) {
                return webDriver.findElement(By.xpath(xpathLocator));
            }
        });
    }

    //========== 3 ==========
    private WebElement waitElementVisible(String xpathLocator) {
        FluentWait<WebDriver> driverFluent = new FluentWait<WebDriver>(driver);

        driverFluent.withTimeout(Duration.ofSeconds(longTimeout))
                .pollingEvery(Duration.ofMillis(pollingTimeout))
                .ignoring(NoSuchElementException.class);

        return driverFluent.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath(xpathLocator)));
    }

    //========== 4 ==========
    private boolean isElementDisplayed(String xpathLocator) {
        FluentWait<WebDriver> driverFluent = new FluentWait<WebDriver>(driver);

        driverFluent.withTimeout(Duration.ofSeconds(longTimeout))
                .pollingEvery(Duration.ofMillis(pollingTimeout))
                .ignoring(NoSuchElementException.class);

        return driverFluent.until(new Function<WebDriver, Boolean>() {
            @Override
            public Boolean apply(WebDriver webDriver) {
                return waitElementVisible(xpathLocator).isDisplayed();
            }
        });
    }


    private long longTimeout = 15;  //Tổng time = 10s
    private long pollingTimeout = 100;  // 100ms tìm lại điều kiện 1 lần nếu ko thấy


    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
