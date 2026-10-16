package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 51,52
//https://docs.google.com/document/d/1YHmFR2m0aPi29TQJm67_DAUXGUajm5qF7qpCdyACyxg

//Điều kiện 1: Element có trên UI và có trong HTML
//Điều kiện 2: Element ko có trên UI và có trong HTML
//Điều kiện 3: Element ko có trên UI và ko có trong HTML

public class Topic_23_Wait_PI_Element_Status {
    WebDriver driver;
    WebDriverWait driverWait;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driverWait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void TC_01_Visible() {
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");

        driver.findElement(By.cssSelector("button#send2")).click();

        //Điều kiện 1: Element có trên UI và có trong HTML
        //Email Address error message xuất hiện

        //Wait
        driverWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("advice-required-entry-email")));

        //Verify
        Assert.assertTrue(driver.findElement(By.id("advice-required-entry-email")).isDisplayed());
    }

    @Test
    public void TC_02_Invisible_Element_Found_HTML() {
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");

        driver.findElement(By.cssSelector("button#send2")).click();

        driver.findElement(By.id("email")).sendKeys("anh@gmail.com");
        driver.findElement(By.cssSelector("button#send2")).click();

        //Điều kiện 2: Element ko có trên UI và có trong HTML
        //Email Address error message ko có trên UI nhưng vẫn còn trong HTML

        driverWait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("advice-required-entry-email")));
        //Assert.assertFalse(driver.findElement(By.id("advice-required-entry-email")).isDisplayed());
    }

    @Test
    public void TC_02_Invisible_Element_Not_Found_HTML() {
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");

        driver.findElement(By.cssSelector("button#send2")).click();

        driver.findElement(By.id("email")).sendKeys("anh@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("123456");
        driver.findElement(By.cssSelector("button#send2")).click();

        driver.switchTo().alert().accept();

        //Điều kiện 3: Element ko có trên UI và ko có trong HTML
        //Email Address error message ko có trên UI và ko còn trong HTML

        //Step này sẽ chạy lâu vì cần tìm element mà element lại ko có trên html
        //Chờ và tìm đi tìm lại cho đến khi hết timeout

        driverWait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("advice-required-entry-email")));

        // Đã fail ngay bước tìm Element rồi
        // Phần 1: driver.findElement(By.id("advice-required-entry-email"))
        // Tìm thấy element thì qua phần 2 - ko tìm thấy thì đánh fail
        // Phần 2: check isDisplayed()
        // Nếu có trên UI trả về true/ ko có trả về false
        // Phần 3: assert giá trị trả về
        //Assert.assertFalse(driver.findElement(By.id("advice-required-entry-email")).isDisplayed());
    }

    @Test
    public void TC_03_Presence() {
        //Điều kiện 1: Element có trên UI và có trong HTML
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");
        driver.findElement(By.cssSelector("button#send2")).click();
        driverWait.until(ExpectedConditions.presenceOfElementLocated(By.id("advice-required-entry-email")));

        //Điều kiện 2: Element ko có trên UI và có trong HTML
        driver.findElement(By.id("email")).sendKeys("anh@gmail.com");
        driver.findElement(By.cssSelector("button#send2")).click();
        driverWait.until(ExpectedConditions.presenceOfElementLocated(By.id("advice-required-entry-email")));


    }

    @Test
    public void TC_04_Staleness() {
        // Tại thời điểm A element đang xuất hiện = lưu element lại
        // Tại thời điểm B element ko còn xuất hiện trong HTML nữa = dùng element đã lưu tại thời điểm A check
        // element đó staleness tại thời điểm B
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");
        driver.findElement(By.cssSelector("button#send2")).click();

        WebElement emailErrorMessage = driver.findElement(By.id("advice-required-entry-email"));

        driver.findElement(By.id("email")).sendKeys("anh@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("123456");
        driver.findElement(By.cssSelector("button#send2")).click();
        driver.switchTo().alert().accept();

        //Điều kiện 3: Element ko có trên UI và ko có trong HTML
        driverWait.until(ExpectedConditions.stalenessOf(emailErrorMessage));
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
