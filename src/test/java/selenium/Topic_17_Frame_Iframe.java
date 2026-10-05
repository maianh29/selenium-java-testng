package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//TC10,11,12: https://docs.google.com/document/d/1IZn3_cDV95SRT7RuEl8NWjxw4IPmjwMpd38-HmXfgYM/edit?tab=t.0#heading=h.nxubs7msch54

public class Topic_17_Frame_Iframe {
    WebDriver driver;
    Select yearDropdown, residentDropdown, rateDropdown;
    JavascriptExecutor jsExecutor;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();

        jsExecutor = (JavascriptExecutor) driver;
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

//        //Tương tác với browser
//        //Windows
//        driver.switchTo().window("");
//
//        //Alert
//        driver.switchTo().alert();
//
//        //Frame (Iframe)
//        driver.switchTo().frame("");
//
//        //Cookies/ Log

    }

//Topic 40
    @Test
    public void TC_10_Iframe() {
        driver.get("https://toidicodedao.com/");

        //Switch từ site A qua iframe Facebook (site B)
        //C1: Index dễ thay đổi vị trí khi thêm/ sửa/ xóa
        driver.switchTo().frame("0");

        //C2: Name/ ID ko có hoặc ko duy nhất
        driver.switchTo().frame("f0b76167...");

        //C3: WebElement
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[title*='Facebook Social Plugin']")));

        //Element Link nằm trong iframe nên ko thể tìm thấy được tại màn hình Home của site A
        driver.findElement(By.xpath("//a[text()='Tôi đi code dạo']")).isDisplayed();

        String follower = driver.findElement(By.xpath("//a[text()='Tôi đi code dạo']/parent::div/following-sibling::div")).getText();
        Assert.assertTrue(follower.startsWith("397"));

        //Driver đang ở màn hình trong Facebook iframe muốn quay lại trước đó
        driver.switchTo().defaultContent();
        driver.findElement(By.cssSelector("div#content-sidebar input.search-field")).sendKeys("Selenium");
    }

//Topic 41

    @Test
    public void TC_10_1Iframe_JQuery() throws InterruptedException {
        driver.get("https://jqueryui.com/dialog/");

        //Switch vao iframe
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
        Assert.assertTrue(driver.findElement(By.cssSelector("div.ui-dialog")).isDisplayed());

        driver.findElement(By.cssSelector("button.ui-dialog-titlebar-close")).click();
        Thread.sleep(3000);
        Assert.assertFalse(driver.findElement(By.cssSelector("div.ui-dialog")).isDisplayed());

        driver.switchTo().defaultContent();

        driver.findElement(By.cssSelector("input[name='s']")).sendKeys("Dialog");
        Thread.sleep(3000);
    }

    //38p45
    @Test
    public void TC_11_Iframe_FormSite() throws InterruptedException {
        driver.get("https://www.formsite.com/templates/education/campus-safety-survey/");

        //Ban đầu trang chỉ có 1 ảnh => click ảnh form mới load => form đó mới là iframe (lazy load)
        driver.findElement(By.cssSelector("img[alt='Campus Safety Survey']")).click();
        Thread.sleep(3000);

        //driver.switchTo().frame("frame-one85593366");
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe#frame-one85593366")));

        //Step 2 - Chọn Year/ Resident/ Gender, nhấn Submit
        yearDropdown = new Select (driver.findElement(By.xpath("//label[contains(text(),'Year')]//following-sibling::select")));
        yearDropdown.selectByVisibleText("Senior");

        residentDropdown = new Select (driver.findElement(By.xpath("//label[contains(text(),'Residence')]//following-sibling::select")));
        residentDropdown.selectByVisibleText("South Dorm");

        WebElement genderRadio = driver.findElement(By.xpath("//label[text()='Male']//preceding-sibling::input"));
        jsExecutor.executeScript("arguments[0].click();", genderRadio);
        Thread.sleep(2000);

        rateDropdown = new Select (driver.findElement(By.xpath("//label[contains(string(),'Public Safety')]//following-sibling::select")));
        rateDropdown.selectByVisibleText("Good");

        Assert.assertTrue(driver.findElement(By.cssSelector("input.submit_button")).isDisplayed());

        driver.switchTo().defaultContent();
        Thread.sleep(3000);

        //Step 3 - Click Login button
        driver.findElement(By.cssSelector("nav.header--desktop-floater a.menu-item-login")).click();
        //Step 4 - Ko nhập dữ liệu click vào Login button tại form Login
        driver.findElement(By.cssSelector("button#login")).click();
        //Step 5 - Verify message lỗi được hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("div#message-error")).getText(),"Username and password are both required.");
    }

    @Test
    public void TC_12_Frame_HDFC_old() throws InterruptedException {
        driver.get("https://netbanking.hdfcbank.com/netbanking/");

        driver.switchTo().frame(driver.findElement(By.xpath("//frame")));

        driver.findElement(By.cssSelector("input[name='fldLoginUserId']")).sendKeys("john.terry");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("a.login-btn")).click();

        driver.switchTo().defaultContent();
        Thread.sleep(3000);

        driver.findElement(By.cssSelector("input#keyboard")).sendKeys("john.terry");
        driver.findElement(By.cssSelector("a.loginBtn")).click();
        Thread.sleep(3000);

        Assert.assertEquals(driver.findElement(By.cssSelector("p.error-msg")).getText(),"Please enter your password");
    }

    @Test
    public void TC_12_HDFC() {
        driver.get("https://netbanking.hdfcbank.com/netbanking/");
        //2 - Input vào Customer ID và click Countinue
        driver.findElement(By.cssSelector("input#username")).sendKeys("anh123");
        driver.findElement(By.cssSelector("input.login-button")).click();

        //3 - Verify Password textbox hiển thị
        Assert.assertTrue(driver.findElement(By.cssSelector("div#password-required-input-error")).getText().contains("Please enter your password"));
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
