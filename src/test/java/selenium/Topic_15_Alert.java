package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Topic 35
//TC_07,8,9: https://docs.google.com/document/d/1kPgRirztWIC9R_XiZFNYI3E0KVWfrzf2x_Het5MRj3s/edit?tab=t.0#heading=h.5ettdlnuwt3g

public class Topic_15_Alert {
    WebDriver driver;

    //Khi nào điều kiện xuất hiện thì mới khởi tạo
    Alert alert;
    Select select;

    JavascriptExecutor jsExecutor;
    WebDriverWait explicitWait;
    Actions actions;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();

        //Khởi tạo sau driver - vì tham số cần để khởi tạo nó lên có yêu cầu driver
        jsExecutor = (JavascriptExecutor) driver; //Ép kiểu tường minh
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_07_Accept_Alert() throws InterruptedException {
        //Step 01 - Truy cập vào trang
        driver.get("https://automationfc.github.io/basic-form/index.html");

        //Step 02 - Click vào button: Click for JS Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        //Chờ cho Alert được xuất hiện trong vòng 10s và switch qua Alert
        alert = explicitWait.until(ExpectedConditions.alertIsPresent());
        //alert = driver.switchTo().alert();
        Thread.sleep(2000);

        //Step 03 - Verify message hiển thị trong alert là: I am a JS Alert
        Assert.assertEquals(alert.getText(),"I am a JS Alert");

        //Step 04 - Accept alert và verify message hiển thị tại Result là: You clicked an alert successfully
        alert.accept();
        Thread.sleep(2000);
        Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(),"You clicked an alert successfully");
    }

    @Test
    public void TC_08_Confirm_Alert() throws InterruptedException {
        //Step 01 - Truy cập vào trang
        driver.get("https://automationfc.github.io/basic-form/index.html");

        //Step 02 - Click vào button: Click for JS Confirm
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        alert = explicitWait.until(ExpectedConditions.alertIsPresent());

        //Step 03 - Verify message hiển thị trong alert là: I am a JS Confirm
        Assert.assertEquals(alert.getText(),"I am a JS Confirm");
        Thread.sleep(2000);

        //Step 04 - Cancel alert và verify message hiển thị tại Result là: You clicked: Cancel
        alert.dismiss();
        Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(),"You clicked: Cancel");
    }

    @Test
    public void TC_08_1Confirm_Alert() throws InterruptedException {
        driver.get("https://live.techpanda.org/index.php/");

        driver.findElement(By.cssSelector("input#search")).sendKeys("Samsung Galaxy");
        driver.findElement(By.cssSelector("button.search-button")).click();

        alert = explicitWait.until(ExpectedConditions.alertIsPresent());
        Thread.sleep(2000);
        String alertText = alert.getText();

        Assert.assertTrue(alertText.contains("The information you have entered on this page will be " +
                             "sent over an insecure connection and could be read by a third party."));
        Assert.assertTrue(alertText.contains("Are you sure you want to send this information?"));
        alert.accept();
        Thread.sleep(2000);

        List<WebElement> products = driver.findElements(By.cssSelector("ul.products-grid>li"));
        Assert.assertEquals(products.size(),2);
    }

    @Test
    public void TC_09_Prompt_Alert() throws InterruptedException {
        //Step 01 - Truy cập vào trang: https://automationfc.github.io/basic-form/index.html
        driver.get("https://automationfc.github.io/basic-form/index.html");

        //Step 02 - Click vào button: Click for JS Prompt
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        alert = explicitWait.until(ExpectedConditions.alertIsPresent());

        //Step 03 - Verify message hiển thị trong alert là: I am a JS prompt
        Assert.assertEquals(alert.getText(),"I am a JS prompt");
        Thread.sleep(2000);

        //Step 04 - Nhập vào text bất kỳ (automationfc) và verify message hiển thị tại Result là: You entered: automationfc
        String name = "automationfc";
        alert.sendKeys(name);
        Thread.sleep(2000);
        alert.accept();
        Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(),"You entered: "+ name);
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
