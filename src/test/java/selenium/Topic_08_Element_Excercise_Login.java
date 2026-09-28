package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_08_Element_Excercise_Login {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
    }

    //Đề bài 3
    //https://docs.google.com/document/d/1G0QsiVDI5KfhNGKxE6a03bhn6KpvgDh69BTx2ttCO94/edit?tab=t.0

    @Test
    public void TC_01_Displayed_Enabled_Selected() {
        //Displayed/ Enable: Áp dụng cho tất cả các loại element
        driver.get("https://www.fahasa.com/customer/account/login");

        // Chuyển qua tab ĐĂNG KÝ
        driver.findElement(By.cssSelector("li.popup-login-tab-register")).click();

        // Mong đợi hiển thị
        Assert.assertTrue(driver.findElement(By.cssSelector("input#register_phone")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("input#register_phone_otp")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("input#register_password")).isDisplayed());

        // Mong đợi ko hiển thị
        Assert.assertFalse(driver.findElement(By.cssSelector("input#login_username")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#login_password")).isDisplayed());

        // Mong đợi thao tác được
        Assert.assertTrue(driver.findElement(By.cssSelector("input#register_phone")).isEnabled());

        // Mong đợi ko thao tác
        Assert.assertFalse(driver.findElement(By.cssSelector("input#register_phone_otp")).isEnabled());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#register_password")).isEnabled());
        Assert.assertFalse(driver.findElement(By.cssSelector("button.fhs-btn-register")).isEnabled());

        driver.get("https://live.techpanda.org/index.php/customer/account/create/");

        //Selected: Áp dụng cho 3 loại Eelement: Checkbox, Radio button, Dropdown
        // Mong đợi nó chưa chọn
        Assert.assertFalse(driver.findElement(By.cssSelector("input#is_subscribed")).isSelected());
        driver.findElement(By.cssSelector("input#is_subscribed")).click();

        // nó chọn rồi
        Assert.assertTrue(driver.findElement(By.cssSelector("input#is_subscribed")).isSelected());
    }

    @Test
    public void TC_01_Login_Empty() {
        //Step 01 - Truy cập vào trang: http://live.techpanda.org/
        driver.get("http://live.techpanda.org/");
        //Step 02 - Click vào link "My Account" để tới trang đăng nhập
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Để trống Username/ Password

        //Step 04 - Click Login button
        driver.findElement(By.cssSelector("button[title='Login']")).click();
        //Step 05 - Verify error message xuất hiện tại 2 field:
        //This is a required field.*/
        Assert.assertEquals(driver.findElement(By.cssSelector(".validation-advice")).getText(),"This is a required field.");
    }

    @Test
    public void TC_02_Login_Invalid_Email() {
        //Step 01 - Truy cập vào trang: http://live.techpanda.org/
        driver.get("http://live.techpanda.org/");
        //Step 02 - Click vào link "My Account" để tới trang đăng nhập
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Nhập email invalid: 123434234@12312.123123/ password valid: 123456
        driver.findElement(By.cssSelector("input#email")).sendKeys("123434234@12312.123123");
        driver.findElement(By.cssSelector("input#pass")).sendKeys("123456");
        //Step 04 - Click Login button
        driver.findElement(By.cssSelector("button[title='Login']")).click();
        //Step 05 - Verify error message xuất hiện:
        //Please enter a valid email address. For example john.doe@domain.com
        Assert.assertEquals(driver.findElement(By.cssSelector(".validation-advice")).getText(),"Please enter a valid email address. For example johndoe@domain.com.");
    }

    @Test
    public void TC_03_Login_Invalid_Password() {
        //Step 01 - Truy cập vào trang: http://live.techpanda.org/
        driver.get("http://live.techpanda.org/");
        //Step 02 - Click vào link "My Account" để tới trang đăng nhập
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Nhập email correct and password invalid: automation@gmail.com / 123
        driver.findElement(By.cssSelector("input#email")).sendKeys("automation@gmail.com");
        driver.findElement(By.cssSelector("input#pass")).sendKeys("123");
        //Step 04 - Click Login button
        driver.findElement(By.cssSelector("button#send2")).click();
        //Step 05 - Verify error message xuất hiện:
        //Please enter 6 or more characters without leading or trailing spaces
        Assert.assertEquals(driver.findElement(By.cssSelector(".validation-advice")).getText(),"Please enter 6 or more characters without leading or trailing spaces.");
    }

    @Test
    public void TC_04_Login_Incorrect() {
        //Step 01 - Truy cập vào trang: http://live.techpanda.org/
        driver.get("http://live.techpanda.org/");
        //Step 02 - Click vào link "My Account" để tới trang đăng nhập
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        //Step 03 - Nhập email correct and password incorrect: automation@gmail.com / 123123123
        driver.findElement(By.cssSelector("input#email")).sendKeys("automation@gmail.com");
        driver.findElement(By.cssSelector("input#pass")).sendKeys("123123123");
        //Step 04 - Click Login button
        driver.findElement(By.cssSelector("button#send2")).click();
        //Step 05 - Verify error message xuất hiện: Invalid login or password.
        Assert.assertEquals(driver.findElement(By.cssSelector("li.error-msg span")).getText(),"Invalid login or password.");
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
