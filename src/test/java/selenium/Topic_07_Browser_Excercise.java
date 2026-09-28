package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_07_Browser_Excercise {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
    }

    //Đề bài 1
    //https://docs.google.com/document/d/1G0QsiVDI5KfhNGKxE6a03bhn6KpvgDh69BTx2ttCO94/edit?tab=t.0

    @Test
    public void TC_01_Url() {
        //Step 01 - Truy cập vào trang
        driver.get("https://live.techpanda.org/");
        //Step 02 - Click MY ACCOUNT link tại footer
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Verify url của Login Page = http...
        Assert.assertEquals(driver.getCurrentUrl(),"https://live.techpanda.org/index.php/customer/account/login/");
        //Step 04 - Click CREATE AN ACCOUNT button
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();
        //Step 05 - Verify url của Register Page = http...
        Assert.assertEquals(driver.getCurrentUrl(),"https://live.techpanda.org/index.php/customer/account/create/");
    }

    @Test
    public void TC_02_Title() {
        //Step 01 - Truy cập vào trang
        driver.get("https://live.techpanda.org/");
        //Step 02 - Click MY ACCOUNT link tại footer
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Verify title của Login Page = Customer Login
        Assert.assertEquals(driver.getTitle(),"Customer Login");
        //Step 04 - Click CREATE AN ACCOUNT button
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();
        //Step 05 - Verify title của Register Page = Create New Customer Account
        Assert.assertEquals(driver.getTitle(),"Create New Customer Account");
    }

    @Test
    public void TC_03_Navigate() {
        //Step 01 - Truy cập vào trang
        driver.get("https://live.techpanda.org/");
        //Step 02 - Click MY ACCOUNT link tại footer
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Click CREATE AN ACCOUNT button
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();
        //Step 04 - Verify url của Register Page = http...
        Assert.assertEquals(driver.getCurrentUrl(),"https://live.techpanda.org/index.php/customer/account/create/");
        //Step 05 - Back lại trang Login Page
        driver.navigate().back();
        //Step 06 - Verify url của Login Page = http...
        Assert.assertEquals(driver.getCurrentUrl(),"https://live.techpanda.org/index.php/customer/account/login/");
        //Step 07 - Forward tới trang Register Page
        driver.navigate().forward();
        //Step 08 - Verify title của Register Page = Create New Customer Account
        Assert.assertEquals(driver.getTitle(),"Create New Customer Account");
    }

    @Test
    public void TC_04_Page_Source() {
        //Step 01 - Truy cập vào trang
        driver.get("https://live.techpanda.org/");
        //Step 02 - Click MY ACCOUNT link tại footer
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Verify Login Page chứa text
        Assert.assertTrue(driver.getPageSource().contains("Login or Create an Account"));
        //Step 04 - Click CREATE AN ACCOUNT button
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();
        //Step 05 - Verify Register Page chứa text
        Assert.assertTrue(driver.getPageSource().contains("Create an Account"));
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
