package javaSDET.testng;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Topic_02_Assert {
    WebDriver driver;

    @Test
    public void assertion() {
        // AssertTrue: Khi kiểm tra 1 điều kiện mong đợi nó sẽ trả về là ĐÚNG
        // Các hàm trả về true/false
        // Selenium: isDisplayed() / isEnabled() / isSelected() / isMultiple()
        // User Defined
        Assert.assertTrue(driver.findElement(By.cssSelector("button.fhs-btn-login")).isDisplayed());

        // AssertFalse: Khi kiểm tra 1 điều kiện mong đợi nó sẽ trả về là SAI
        // Mong đợi Login button là disabled
        Assert.assertFalse(driver.findElement(By.cssSelector("button.fhs-btn-login")).isEnabled());

        // AssertEquals: kiểm tra 1 điều kiện mong đợi (expected) bằng với điều kiện thực tế (actual)
        // getText() / getAttribute() / getCss() / getTitle() / getURL() / ...
        Assert.assertEquals(driver.findElement(By.cssSelector("label[for='newsletter']")).getText(), "Đăng ký nhận bản tin");
        Assert.assertEquals(driver.findElement(By.cssSelector("input#newsletter")).getAttribute("placeholder"), "Nhập địa chỉ email của bạn");
        Assert.assertEquals(driver.findElements(By.xpath("//a[@href]")).size(), 424);
    }
}