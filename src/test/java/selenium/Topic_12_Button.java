package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 32
//TC 01: https://docs.google.com/document/d/1kPgRirztWIC9R_XiZFNYI3E0KVWfrzf2x_Het5MRj3s/edit?tab=t.0#heading=h.zg8vyw1whenb

public class Topic_12_Button {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_01_Huawei() {
        driver.get("https://id5.cloud.huawei.com/CAS/portal/userRegister/regbyemail.html");

        By registerButton = By.cssSelector("div.hwid-btn.hwid-btn-primary.hwid-btn-reg.hwid-sel");

        //Verify button disable
        Assert.assertTrue(driver.findElement(registerButton).getDomProperty("className").contains("hwid-disabled"));
        Assert.assertTrue(driver.findElement(registerButton).getDomAttribute("class").contains("hwid-disabled"));

        //Verify button text
        Assert.assertEquals(driver.findElement(registerButton).getText(),"REGISTER");

        //Bachground color
        String registerBtnRgbColor = driver.findElement(registerButton).getCssValue("background");
        System.out.println(registerBtnRgbColor);

        String registerBtnHexColor = Color.fromString(registerBtnRgbColor).asHex();

        Assert.assertEquals(registerBtnHexColor,"#007dff");
        //Site khác
    }

    @Test
    public void TC_01_Button_Fahasa() {
        //Step 01
        driver.get("https://www.fahasa.com/customer/account/create");
        WebElement loginButtonElement = driver.findElement(By.cssSelector("button.fhs-btn-login"));

        //Step 02 - Navigate qua tab Đăng nhập
        driver.findElement(By.cssSelector("li.popup-login-tab-login")).click();

        //Step 03 - Verify "Đăng nhập" button là disabled
        Assert.assertFalse(loginButtonElement.isEnabled());

        //Step 04 - Verify "Đăng nhập" button có background color là màu xám
        String loginBtnRgbColor = loginButtonElement.getCssValue("background-color");
        Assert.assertEquals(Color.fromString(loginBtnRgbColor).asHex(),"#000000");

        //Step 05 - Input dữ liệu hợp lệ vào Email/ Mật khẩu textbox
        driver.findElement(By.cssSelector("input#login_username")).sendKeys("dam@gmail.com");
        driver.findElement(By.cssSelector("input#login_password")).sendKeys("Auto123!@#");

        //Step 06 - Verify "Đăng nhập" button là enable
        Assert.assertTrue(loginButtonElement.isEnabled());
        
        //Step 07 - Verify "Đăng nhập" button có background color là màu đỏ
        Assert.assertEquals(Color.fromString(loginBtnRgbColor).asHex().toUpperCase(),"#C92127");
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
