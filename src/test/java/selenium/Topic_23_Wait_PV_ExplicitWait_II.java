package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

//Topic 56

public class Topic_23_Wait_PV_ExplicitWait_II {
    WebDriver driver;
    WebDriverWait explicitWait;

    String uploadFilePath = System.getProperty("user.dir") + File.separator + "uploadFiles" + File.separator;

    String firstImage = "Original City.jpg";
    String secondImage = "Original Flower.jpg";
    String thirdImage = "Original imageupload.jpg";

    String firstImagePath = uploadFilePath + firstImage;
    String secondImagePath = uploadFilePath + secondImage;
    String thirdImagePath = uploadFilePath + thirdImage;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void TC_08_Upload() throws AWTException {
        driver.get("https://gofile.io");

        // Wait cho tất cả các loading Icon ở màn hiện taị đều ko còn xuất hiện
        explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("[class*='animate-']"))));

        // Wait cho File Manager đc thao tác (click)
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//main[@id='page']//span[text()='File Manager']//parent::span//parent::a"))).click();
        //driver.findElement(By.xpath("//main[@id='page']//span[text()='File Manager']//parent::span//parent::a")).click();

        // Wait cho tất cả các loading dữ liệu xong thì hiển thị button
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='fm-toolbar']//button[contains(., 'New folder')]"))).click();
        //driver.findElement(By.xpath("//div[@id='fm-toolbar']//button[contains(., 'New folder')]")).click();

        driver.findElement(By.cssSelector("input.input")).sendKeys("Selenium");
        driver.findElement(By.xpath("//button[contains(text(),'Create folder')]")).click();

        // 1. Chờ thông báo đang tạo folder
        Assert.assertEquals(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Creating “Selenium”…']"))).getText(), "Creating “Selenium”…");

        // 2. Chờ thông báo tạo folder thành công
        Assert.assertEquals(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Folder “Selenium” created']"))).getText(), "Folder “Selenium” created");

        Assert.assertTrue(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Selenium']"))).isDisplayed());
        driver.findElement(By.xpath("//p[text()='Selenium']")).click();

        // Wait cho tất cả các loading dữ liệu xong thì hiển thị button
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Upload files')]"))).click();
        explicitWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='file']")))
                .sendKeys(firstImagePath+"\n"+secondImagePath+"\n"+thirdImagePath);

        explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("div.h-full.rounded-full"))));

        // 3. Chờ thông báo upload folder thành công
        By uploadToast = By.cssSelector("p.leading-snug");
        Assert.assertEquals(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(uploadToast)).getText(), "3 files uploaded to \"Selenium\"");
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(uploadToast)));


        // Đóng hộp thoại File Upload nếu vẫn còn mở
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_ESCAPE);
        robot.keyRelease(KeyEvent.VK_ESCAPE);
        robot.delay(300);
        robot.keyPress(KeyEvent.VK_ESCAPE);
        robot.keyRelease(KeyEvent.VK_ESCAPE);

        //driver.findElement(By.xpath("//button[@aria-label='Clear finished uploads']")).click();

        // 4. Verify 3 file đã được load lên thành công.
        explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("p.truncate")));
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+firstImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+secondImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+thirdImage+"']")).isDisplayed());

        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[title='Parent folder']"))).click();
        Assert.assertTrue(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.truncate"))).isDisplayed());

        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Selenium']//ancestor::a/preceding-sibling::button"))).click();
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[aria-label='Delete selected']"))).click();
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn-danger"))).click();

        explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("svg.lucide-loader-circle"))));

        // 5. Chờ thông báo xóa folder xuất hiện
        By deleteToast = By.xpath("//p[text()='“Selenium” deleted']");
        Assert.assertEquals(explicitWait.until(ExpectedConditions.visibilityOfElementLocated(deleteToast)).getText(), "“Selenium” deleted");

        // 5.1. Chờ thông báo & folder biến mất
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//p[text()='Selenium']"))));
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(deleteToast)));
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
