package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.commons.codec.binary.Base64;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;
import org.openqa.selenium.devtools.latest.network.Network;
import org.openqa.selenium.devtools.latest.network.model.Headers;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


//Topic 36
//TC_11,12: https://docs.google.com/document/d/1kPgRirztWIC9R_XiZFNYI3E0KVWfrzf2x_Het5MRj3s/edit?tab=t.0#heading=h.lbp0v7vq2921

public class Topic_15_Authen_Alert {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    // Selenium version 3.x trở xuống: Work Around (Không có cách làm chính thức/không được hỗ trợ chính thức)
    // Selenium version 4.x trở lên: Có hỗ trợ chính thức nhưng chỉ dùng cho Chrome/Edge (Chromium)

    //C1: Sử dụng by pass qua link
    @Test
    public void TC_11_Authen_Alert() {
        //Step 01 - Truy cập vào trang
        //Step 02 - Handle authentication alert vs user/pass: admin/admin
        driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");

        //Step 03 - Verify message hiển thị sau khi login thành công:
        //Congratulations! You must have the proper credentials.
        Assert.assertTrue(driver.findElement(By.xpath("//p[contains(text()," +
                "'Congratulations! You must have the proper credentials.')]")).isDisplayed());
    }

    //dùng split
    @Test
    public void TC_11_1Authen_Alert() {
        driver.get("http://the-internet.herokuapp.com");

        String basicAuthenUrl = driver.findElement(By.xpath("//a[text()='Basic Auth']")).getDomProperty("href");
        //http://the-internet.herokuapp.com/basic_auth

        String[] urlSplit = basicAuthenUrl.split("//");
        basicAuthenUrl = urlSplit[0] + "//" + "admin:admin@" + urlSplit[1];
        //basicAuthenUrl = basicAuthenUrl.replace("//", "//admin:admin@");
        driver.get(basicAuthenUrl);

        //Step 03 - Verify message hiển thị sau khi login thành công:
        //Congratulations! You must have the proper credentials.
        Assert.assertTrue(driver.findElement(By.xpath("//p[contains(text()," +
                "'Congratulations! You must have the proper credentials.')]")).isDisplayed());
    }

    //C2: Sử dụng AutoIT (Chỉ demo cho máy dùng Windows)

    //C3: Dùng Chrome DevTools Protocol (Selenium 4)
    @Test
    public void TC_12_Authen_Alert() {
        //Get DevTool object
        DevTools devTools = ((HasDevTools) driver).getDevTools();

        //Start new session
        devTools.createSession();

        //Enable the Network domain of devtools
        devTools.send(Network.enable(Optional.empty(),
                                     Optional.empty(),
                                     Optional.empty(),
                                     Optional.empty(),
                                     Optional.empty()));

        //Encode username/password
        Map<String, Object> headers = new HashMap<String, Object>();
        String basicAuthen = "Basic " + new String(new Base64().encode(String.format("%s:%s", "admin", "admin").getBytes()));
        headers.put("Authorization", basicAuthen);

        //Set to Header
        devTools.send(Network.setExtraHTTPHeaders(new Headers(headers)));

        //Step 01 - Truy cập vào trang
        //Step 02 - Handle authentication alert vs user/pass: admin/admin
        driver.get("http://the-internet.herokuapp.com/basic_auth");

        //Step 03 - Verify message hiển thị sau khi login thành công.
        Assert.assertTrue(driver.findElement(By.xpath("//p[contains(text()," +
                "'Congratulations! You must have the proper credentials.')]")).isDisplayed());
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
