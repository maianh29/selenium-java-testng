package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

//Topic 27
//Đề bài TC02: https://docs.google.com/document/d/1QRI6jdKoCiMB3K7s16f3jEtAVHICdROpw_t30RD8gac/edit?tab=t.0#heading=h.ug09q1wh87lo

public class Topic_09_Textbox_TextArea_II {
    WebDriver driver;
    WebDriverWait wait;
    String firstName, lastName, employeeID, userName, password, passportNumber, passportComment;
    By loadingIcon = By.cssSelector(".oxd-loading-spinner");

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        //Step 01 - Access vào trang
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        //Chờ cho element xuất hiện để thao tác trong 30s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        firstName = "Anh";
        lastName = "Nguyen";
        userName = "anh.nguyen" + new Random().nextInt(9999);
        password = "Anhnguyen123!@#";
        passportNumber = "123-456-789";
        passportComment = "123 P0 Box\nLos Angeles\nUSA";
    }

    @Test
    public void TC_02_Employee() throws InterruptedException {
        //Step 02 - Login vào hệ thống với User/ Pass: Admin/ admin123
        driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 03 - Mở trang PIM
        driver.findElement(By.xpath("//span[text()='PIM']/ancestor::li")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 04 - Mở trang Add Employee
        driver.findElement(By.xpath("//a[text()='Add Employee']/parent::li")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 05 - Nhập thông tin hợp lệ vào các textbox: FirstName/ LastName
        driver.findElement(By.cssSelector("input.orangehrm-firstname")).sendKeys(firstName);
        driver.findElement(By.cssSelector("input.orangehrm-lastname")).sendKeys(lastName);
        //Get dữ liệu từ EmployeeID textbox lưu vào biến để sử dụng cho các step sau
        employeeID = driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).getDomProperty("value");
        System.out.println("Employee ID = " + employeeID);

        //Click 'Create Login Details'
            //Handle các loading
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        driver.findElement(By.xpath("//p[text()='Create Login Details']/following-sibling::div//span")).click();

        //Nhập thông tin hợp lệ vào các textbox: Username/ Password/ Confirm Password
        driver.findElement(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input")).sendKeys(userName);
        driver.findElement(By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input")).sendKeys(password);
        driver.findElement(By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input")).sendKeys(password);

        //Step 06 - Click Save button
        driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
        Thread.sleep(4000);

        //Step 07 - Verify dữ liệu đã nhập ở màn hình Add Employee đúng với dữ liệu hiển thị ở trang Persional Detail
        //Verify text
        //Assert.assertEquals(driver.findElement(By.cssSelector("p.oxd-text--toast-message")).getText(),"Successfully Saved");
        Assert.assertTrue(driver.findElement(By.xpath("//div[contains(@class,'oxd-toast-content--success')]/p[text()='Successfully Saved']")).isDisplayed());

        //Loading Icon 1 (Add New Employee)
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));
        //Loading Icon 2 (Persional Details)
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        Assert.assertEquals(driver.findElement(By.cssSelector("input[name='firstName']")).getDomProperty("value"), firstName);
        Assert.assertEquals(driver.findElement(By.cssSelector("input[name='lastName']")).getDomProperty("value"), lastName);
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).getDomProperty("value"), employeeID);
        Assert.assertTrue(driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).isEnabled());

        //Step 08 - Click vào tab Immigration
        driver.findElement(By.xpath("//a[text()='Immigration']")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 09 - Click Add tại Assigned Immigration Records
        driver.findElement(By.xpath("//h6[text()='Assigned Immigration Records']/following-sibling::button[contains(string(),'Add')]")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 10 - Nhập dữ liệu vào Number/ Comments
        driver.findElement(By.xpath("//label[text()='Number']/parent::div/following-sibling::div/input")).sendKeys(passportNumber);
        driver.findElement(By.cssSelector("textarea")).sendKeys(passportComment);

        //click Save button
        driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
        //Verify text
        Assert.assertEquals(driver.findElement(By.cssSelector("p.oxd-text--toast-message")).getText(),"Successfully Saved");
        //Loading Icon (Immigration)
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 11 - Click vào icon Pencil (Edit)
        driver.findElement(By.xpath("//div[text()='" + passportNumber + "']/parent::div/following-sibling::div//i[contains(@class,'bi-pencil-fill')]")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 12 - Verify dữ liệu đã tạo hiển thị đúng
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Number']/parent::div/following-sibling::div/input")).getDomProperty("value"), passportNumber);
        Assert.assertEquals(driver.findElement(By.cssSelector("textarea")).getDomProperty("value"), passportComment);

        //Step 13 - Click vào tên User và chọn Logout
        driver.findElement(By.cssSelector("p.oxd-userdropdown-name")).click();
        driver.findElement(By.xpath("//a[text()='Logout']")).click();
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
