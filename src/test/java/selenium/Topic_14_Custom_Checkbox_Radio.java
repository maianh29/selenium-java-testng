package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 34 (phút 30)
//TC_05,6: https://docs.google.com/document/d/1kPgRirztWIC9R_XiZFNYI3E0KVWfrzf2x_Het5MRj3s/edit?tab=t.0#heading=h.wwwx6z3ydek3

public class Topic_14_Custom_Checkbox_Radio {
    WebDriver driver;
    JavascriptExecutor jsExecutor;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        jsExecutor = (JavascriptExecutor) driver;
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_05_Ubutun() throws InterruptedException {
        driver.get("https://login.ubuntu.com/");
        //Step 02 - Click vào radio button

        //1 - Thẻ input bị ẩn ko click đc - lại dùng để verify được
        //Thẻ input có thể verify selected
        //lỗi: Element <input id="id_new_user" name="user-intentions" type="radio"> is not clickable at point (116,402) because another element <label class="new-user"> obscures it
        //       By ubuntuRadio = By.xpath("//label[@for='id_new_user']/preceding-sibling::input");

        //2 - Thẻ input ko dùng để click chọn nữa - chỉ dùng để verify
        //Dùng thẻ label đại diện để click
        //Nhưng label lại không verify được
        //        By ubuntuRadio = By.xpath("//label[@for='id_new_user']");
        //        driver.findElement(ubuntuRadio).click();
        //        Thread.sleep(4000);
        //
        //        Assert.assertTrue(driver.findElement(ubuntuRadio).isSelected());

        //3 - Thẻ label để chọn - thẻ input dùng để verify
        //        By ubuntuRadio = By.xpath("//label[@for='id_new_user']");
        //        By ubuntuRadioInput = By.xpath("//label[@for='id_new_user']/preceding-sibling::input");
        //
        //        driver.findElement(ubuntuRadio).click();
        //        Thread.sleep(4000);
        //
        //        Assert.assertTrue(driver.findElement(ubuntuRadioInput).isSelected());

        //4 - ko dùng click của Selenium
        //Click = JS thì hạn chế sử dụng - bắt buộc sử dụng mới dùng
        //Vẫn define checkbox/ radio thành 1 Locator (ko có tách 1 element bằng nhiều cách bắt locator)
        By ubuntuRadioInput = By.xpath("//label[@for='id_new_user']/preceding-sibling::input");
        //Click
        jsExecutor.executeScript("arguments[0].click();", driver.findElement(ubuntuRadioInput));
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(ubuntuRadioInput).isSelected());


        //Step 03 - Click vào checkbox
        WebElement ubuntuCheckbox = driver.findElement(By.cssSelector("input#id_accept_tos"));
        jsExecutor.executeScript("arguments[0].click();",ubuntuCheckbox);
        Thread.sleep(2000);
        Assert.assertTrue(ubuntuCheckbox.isSelected());
    }

    @Test
    public void TC_06() throws InterruptedException {
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSfiypnd69zhuDkjKgqvpID9kwO29UCzeCVrGGtbNPZXQok0jA/viewform");
        Thread.sleep(3000);
        //Step 02 - Kiểm tra rdoBtn 'Cần Thơ' chưa đc chọn (isDisplay)
        WebElement canthoCity = driver.findElement(By.cssSelector("div[aria-label='Cần Thơ']"));
        Assert.assertEquals(canthoCity.getDomAttribute("aria-checked"),"false");

        //Step 03 - Click chọn
        canthoCity.click();

        //Step 04 - Kiểm tra radiobtn đã đc chọn (isDisplay)
        Assert.assertEquals(canthoCity.getDomAttribute("aria-checked"),"true");

        //chọn checkbox "Mì Quảng"
        WebElement quangCity = driver.findElement(By.cssSelector("div[aria-label='Mì Quảng']"));
        Assert.assertEquals(quangCity.getDomAttribute("aria-checked"),"false");
        quangCity.click();
        Assert.assertEquals(quangCity.getDomAttribute("aria-checked"),"true");
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
