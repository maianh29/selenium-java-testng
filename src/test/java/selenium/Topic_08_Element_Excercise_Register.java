package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic_08_Element_Excercise_Register {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    //Đề bài 2
    //https://docs.google.com/document/d/1G0QsiVDI5KfhNGKxE6a03bhn6KpvgDh69BTx2ttCO94/edit?tab=t.0

    @Test
    public void TC_01_Element() throws InterruptedException {
        //Áp dụng cho tất cả các loại element

        //Step 01 - Truy cập vào trang
        driver.get("https://login.mailchimp.com/signup/");

        //Empty data
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertEquals(driver.findElement(By.cssSelector("span#email-error")).getText(),"An email address must contain a single @.");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#new_username-error")).getText(),"Please enter a value");

        //Invalid Email
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#email")).sendKeys("automationfc@gmail@com");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));
        Assert.assertEquals(driver.findElement(By.cssSelector("span#email-error")).getText(),"An email address must contain a single @.");

        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#email")).clear();
        driver.findElement(By.cssSelector("input#email")).sendKeys("123@345.345");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));
        Assert.assertEquals(driver.findElement(By.cssSelector("span#email-error")).getText(),"The domain portion of the email address is invalid (the portion after the @: 345.345)");

        //Invalid Password - Lowercase
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#email")).sendKeys("automationfc@gmail.net");
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("auto");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertTrue(driver.findElement(By.cssSelector("li.lowercase-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.uppercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.number-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.special-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li[class='8-char not-completed']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.username-check.not-completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        //Invalid Password - Uppercase
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("AUTO");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertTrue(driver.findElement(By.cssSelector("li.lowercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.uppercase-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.number-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.special-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li[class='8-char not-completed']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.username-check.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        //Invalid Password - Number
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("123456");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertTrue(driver.findElement(By.cssSelector("li.lowercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.uppercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.number-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.special-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li[class='8-char not-completed']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.username-check.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        //Invalid Password - Special Char
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("!@#$%^");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertTrue(driver.findElement(By.cssSelector("li.lowercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.uppercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.number-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.special-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li[class='8-char not-completed']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.username-check.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        //Invalid Password - 8 Char
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("automation123");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertTrue(driver.findElement(By.cssSelector("li.lowercase-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.uppercase-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.number-char.completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.special-char.not-completed")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li[class='8-char completed']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("li.username-check.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        //Valid Password
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("input#new_password")).sendKeys("Automation123!@#");
        driver.findElement(By.cssSelector("button#create-account-enabled")).click();
        Thread.sleep(Duration.ofSeconds(2));

        Assert.assertFalse(driver.findElement(By.cssSelector("li.lowercase-char.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("li.uppercase-char.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("li.number-char.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("li.special-char.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("li[class='8-char completed']")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("li.username-check.completed")).isDisplayed());
        Assert.assertFalse(driver.findElement(By.cssSelector("input#marketing_newsletter")).isSelected());

        /*
        //Step 02 - Nhập dữ liệu vào trường Email
        driver.findElement(By.cssSelector("#email")).sendKeys("anh@gmail.com");
        //Trường Username tự động lấy dữ liệu từ Email truyền qua
        WebElement username = driver.findElement(By.cssSelector("#new_username"));
        username.click();
        Assert.assertEquals(username.getAttribute("value"), "anh@gmail.com");
*/
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
