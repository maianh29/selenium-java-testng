package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

//Topic 26
//Đề bài TC01: https://docs.google.com/document/d/1QRI6jdKoCiMB3K7s16f3jEtAVHICdROpw_t30RD8gac/edit?tab=t.0#heading=h.kahqnrvcqvkn

public class Topic_09_Textbox_TextArea_I {
    WebDriver driver;
    WebDriverWait wait;
    String firstName, lastName, fullName, emailAddress, password, reviewProduct;

    @BeforeClass
    public void initBrowser(){
        FirefoxOptions options = new FirefoxOptions();

        // Tắt cảnh báo gửi form từ HTTPS sang HTTP
        options.addPreference("security.warn_submit_secure_to_insecure", false);
        driver = new FirefoxDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //driver = new FirefoxDriver();
        firstName = "Anh";
        lastName = "Nguyen";
        fullName = firstName + " " + lastName;
        emailAddress = "anh.nguyen" + new Random().nextInt(999) + "@gmail.vn";
        password="123456";
        reviewProduct = "Good phone\n Best Quality";
    }

    @Test
    public void TC_01_() throws InterruptedException {
        //Step 01 - Truy cập vào trang
        driver.get("https://live.techpanda.org/");
        //Step 02 - Click MY ACCOUNT link tại footer
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Click CREATE AN ACCOUNT button
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();

        //Step 04 - Nhập thông tin hợp lệ vào tất cả các field:
        // First Name/ Last Name/ Email Address/ Password/ Confirm Password
        //- (Lưu ý: Tạo random cho dữ liệu tại field Email Address)
        driver.findElement(By.cssSelector("input#firstname")).sendKeys(firstName);
        driver.findElement(By.cssSelector("input#lastname")).sendKeys(lastName);
        driver.findElement(By.cssSelector("input#email_address")).sendKeys(emailAddress);
        driver.findElement(By.cssSelector("input#password")).sendKeys(password);
        driver.findElement(By.cssSelector("input#confirmation")).sendKeys(password);

        //Step 05 - Click REGISTER button
        driver.findElement(By.cssSelector("button[title='Register']")).click();
        //Thread.sleep(Duration.ofSeconds(5));

        //Step 06 - Verify message xuất hiện khi đăng kí thành công:
        // Thank you for registering with Main Website Store
        Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li.success-msg span"))).getText(), "Thank you for registering with Main Website Store.");

        //Step 07 - Verify User được tạo mới với thông tin:
        // Firstname/ Lastname/ Email hiển thị ở trang My Dashboard
        String contactInfor= driver.findElement(By.xpath("//h3[text()='Contact Information']/parent::div/following-sibling::div/p")).getText();
        Assert.assertTrue(contactInfor.contains(fullName));
        Assert.assertTrue(contactInfor.contains(emailAddress));

        //Step 08 - Chuyển qua tab Mobile
        driver.findElement(By.xpath("//a[text()='Mobile']")).click();

        //Step 09 - Bấm chọn sản phẩm Samsung Galaxy
        driver.findElement(By.cssSelector("a[title='Samsung Galaxy']")).click();

        //Step 10 - Chọn Add Your Review
        driver.findElement(By.xpath("//a[text()='Add Your Review']")).click();

        //Step 11 - Điền thông tin hợp lệ vào các field và Submit
        driver.findElement(By.xpath("//input[@id='Quality 1_4']")).click();
        driver.findElement(By.cssSelector("textarea#review_field")).sendKeys(reviewProduct);
        driver.findElement(By.cssSelector("input#summary_field")).sendKeys(reviewProduct);
        driver.findElement(By.cssSelector("input#nickname_field")).sendKeys(fullName);
        driver.findElement(By.cssSelector("button[title='Submit Review']")).click();

        //Step 11 - Verify message xuất hiện Your review has been accepted for moderation.
        Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li.success-msg span"))).getText(), "Your review has been accepted for moderation.");
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
