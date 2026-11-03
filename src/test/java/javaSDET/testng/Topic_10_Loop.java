package javaSDET.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

public class Topic_10_Loop {
    WebDriver driver;
    WebDriverWait explicitWait;
    Random rand;
    String firstName, lastName, fullName, emailAddress, password;
    Properties props = new Properties();
    String projectPath = System.getProperty("user.dir");
    FileOutputStream outputStream;

    @BeforeClass
    public void initBrowser() throws FileNotFoundException {
        driver = new FirefoxDriver();
        rand = new Random();
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofMillis(100));

        //driver = new FirefoxDriver();
        firstName = "Anh";
        lastName = "Nguyen";
        fullName = firstName + " " + lastName;
        password="123456";

        String path=projectPath+"\\src\\test\\java\\javaSDET\\dataTest\\user.properties";
        outputStream = new FileOutputStream(path);
    }

    @Test(invocationCount = 1)
    public void TC_01_Techpanda() throws InterruptedException, IOException {
        emailAddress = "anh.nguyen" + rand.nextInt(999) + "@gmail.vn";

        driver.get("https://live.techpanda.org/");
        driver.findElement(By.cssSelector("div.footer a[title='My Account']")).click();
        driver.findElement(By.cssSelector("a[title='Create an Account']")).click();

        driver.findElement(By.cssSelector("input#firstname")).sendKeys(firstName);
        driver.findElement(By.cssSelector("input#lastname")).sendKeys(lastName);
        driver.findElement(By.cssSelector("input#email_address")).sendKeys(emailAddress);
        driver.findElement(By.cssSelector("input#password")).sendKeys(password);
        driver.findElement(By.cssSelector("input#confirmation")).sendKeys(password);

        //Click REGISTER button
        driver.findElement(By.cssSelector("button[title='Register']")).click();

        explicitWait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // Tuyệt đối
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li.success-msg span")));
        Assert.assertEquals(driver.findElement((By.cssSelector("li.success-msg span"))).getText(),
                "Thank you for registering with Main Website Store.");

        String contactInfor= driver.findElement(By.xpath(
                "//h3[text()='Contact Information']/parent::div/following-sibling::div/p")).getText();

        // Tương đối
        Assert.assertTrue(contactInfor.contains(fullName) && contactInfor.contains(emailAddress));

        driver.findElement(By.xpath("//h3[text()='Contact Information']/following-sibling::a")).click();

        Assert.assertEquals(driver.findElement(By.id("firstname")).getAttribute("value"), firstName);
        Assert.assertEquals(driver.findElement(By.id("lastname")).getAttribute("value"), lastName);
        Assert.assertEquals(driver.findElement(By.id("email")).getAttribute("value"), emailAddress);

        // Logout
        driver.findElement(By.cssSelector("div.account-cart-wrapper>a")).click();

        driver.findElement(By.xpath("//a[@title='Log Out']")).click();

        explicitWait.until(ExpectedConditions.urlToBe("https://live.techpanda.org/index.php/"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://live.techpanda.org/index.php/");

        System.out.println("Email Address: " + emailAddress);
        System.out.println("Password: " + password);

        props.setProperty("email", emailAddress);
        props.setProperty("password", password);
        props.store(outputStream, null);

    }

    @AfterClass
    public void afterClass() throws IOException {
        driver.quit();
    }
}
