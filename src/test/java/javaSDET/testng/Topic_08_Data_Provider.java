package javaSDET.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic_08_Data_Provider {
    WebDriver driver;
    By emailTextBox = By.xpath("//*[@id='email']");
    By passTextBox = By.xpath("//*[@id='pass']");
    By loginButton = By.xpath("//*[@id='send2']");

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test(dataProvider = "user_pass")
    public void loginAndCheckout(String username, String password){
        driver.get("http://live.techpanda.org/index.php/customer/account/login");

        driver.findElement(emailTextBox).sendKeys(username);
        driver.findElement(passTextBox).sendKeys(password);
        driver.findElement(loginButton).click();
        Assert.assertTrue(driver.findElement(By.xpath("//div[@class='col-1']//p")).getText().contains(username));

        driver.findElement(By.xpath("//header[@id='header']//span[text()='Account']")).click();
        driver.findElement(By.xpath("//a[text()='Log Out']")).click();
    }

    @DataProvider(name="user_pass")
    public Object[][] UserAndPasswordData(){
        return new Object[][]{
                {"selenium_11_001@gmail.com","111111"},
                {"selenium_11_002@gmail.com","111111"},
                {"selenium_11_003@gmail.com","111111"}
        };
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
