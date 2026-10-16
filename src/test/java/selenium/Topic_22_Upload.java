package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.List;

//Topic 49,50
//https://docs.google.com/document/d/1If4zUnKjRCy7L26G4mlN4YFKdOJnK71SM4JOenygXvs

public class Topic_22_Upload {
    WebDriver driver;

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
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    //Chuyển qua 1 máy Windows khác chạy đc
    //Chuyển qua 1 máy Mac/Linux khác chạy đc
    //Chạy với browser nào trên OS nào cũng đc

    //TC 01 - Upload file by sendKeys
    @Test
    public void TC_01_SingleFile() throws InterruptedException {
        //Step 01 - Truy cập vào trang https://blueimp.github.io/jQuery-File-Upload/.
        driver.get("https://blueimp.github.io/jQuery-File-Upload/");

        //Step 02 - Sử dụng sendKeys để upload nhiều file cùng lúc trên 2 trình duyệt Firefox/Chrome.
        //Upload 3 file:
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(firstImagePath);
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(secondImagePath);
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(thirdImagePath);

        //Step 03 - Verify 3 file đã được load lên thành công.
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+firstImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+secondImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+thirdImage+"']")).isDisplayed());

        //Step 04 - Click button Start để upload cả 3 file.
        List<WebElement> starButtons = driver.findElements(By.cssSelector("table button.start"));

        for (WebElement starButton : starButtons) {
            starButton.click();
            Thread.sleep(1000);
        }

        //Step 05 - Sau khi upload thành công, verify cả 3 file đã được upload.
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+firstImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+secondImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+thirdImage+"']")).isDisplayed());
    }

    @Test
    public void TC_01_MultipleFile() throws InterruptedException {
        driver.get("https://blueimp.github.io/jQuery-File-Upload/");

        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(firstImagePath +"\n"+secondImagePath +"\n"+thirdImagePath);

        //Step 03 - Verify 3 file đã được load lên thành công.
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+firstImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+secondImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='"+thirdImage+"']")).isDisplayed());

        //Step 04 - Click button Start để upload cả 3 file.
        List<WebElement> starButtons = driver.findElements(By.cssSelector("table button.start"));

        for (WebElement starButton : starButtons) {
            starButton.click();
            Thread.sleep(1000);
        }

        //Step 05 - Sau khi upload thành công, verify cả 3 file đã được upload.
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+firstImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+secondImage+"']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='"+thirdImage+"']")).isDisplayed());
    }

    @Test
    public void TC_02_() {
        //TC 02 - Upload file by AutoIT (Windows)
        //Step 01 - Truy cập vào trang https://blueimp.github.io/jQuery-File-Upload/.
        //Step 02 - Sử dụng AutoIT để upload file trên 2 trình duyệt Firefox/Chrome.
        //Step 03 - Verify file đã được upload thành công.
    }

    @Test
    public void TC_03_ByRobotClass() throws AWTException, InterruptedException {
        driver.get("https://blueimp.github.io/jQuery-File-Upload/");

        // Mỗi file phải mở lại hộp thoại Open File
        for (String path : new String[]{firstImagePath, secondImagePath, thirdImagePath}) {
            driver.findElement(By.cssSelector("span.fileinput-button")).click();
            uploadByRobot(path);
            Thread.sleep(1000); // chờ hộp thoại đóng và file hiện trong bảng
        }

        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='" + firstImage + "']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='" + secondImage + "']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='" + thirdImage + "']")).isDisplayed());

        // findElement chỉ lấy nút Start đầu tiên, nên dùng findElements rồi click lần lượt
        List<WebElement> startButtons = driver.findElements(By.cssSelector("table button.start"));
        for (WebElement startButton : startButtons) {
            startButton.click();
            Thread.sleep(1000);
        }

        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='" + firstImage + "']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='" + secondImage + "']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@class='name']/a[text()='" + thirdImage + "']")).isDisplayed());
    }

    public void uploadByRobot(String filePath) throws AWTException {
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Robot robot = new Robot();
        robot.delay(1000); // chờ hộp thoại Open File hiện ra

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.delay(500);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
