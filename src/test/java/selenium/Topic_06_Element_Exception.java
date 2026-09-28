package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_06_Element_Exception {
    WebDriver driver;

    //Sai - thời điểm
    //Lúc này browser chưa đc mở
    WebElement emailTextBox = driver.findElement(By.cssSelector("input#email_address"));

    //Chỉ là 1 biến để tham chiếu chưa đi tìm element
    By emaiAddressBy = By.cssSelector("input#email_address");
    @BeforeClass
    public void initBrowser(){
        //Sai - thời điểm
        //Lúc này browser chưa đc mở
        emailTextBox = driver.findElement(By.cssSelector("input#email_address"));

        driver = new FirefoxDriver();
        driver.get("https://live.techpanda.org/index.php");
    }

    @Test
    public void TC_01_() {
        //Sai - vị trí
        //Lúc này mở r nhưng đang ở trang Home ko có Email Address textbox
        emailTextBox = driver.findElement(By.cssSelector("input#email_address"));

        //Vào màn hình Register
        driver.get("https://live.techpanda.org/index.php/customer/account/create/");

        //Đúng
        emailTextBox = driver.findElement(By.cssSelector("input#email_address"));
        emailTextBox = driver.findElement(emaiAddressBy);

        //Vào màn hình Login
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");
        emailTextBox = driver.findElement(emaiAddressBy);
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
