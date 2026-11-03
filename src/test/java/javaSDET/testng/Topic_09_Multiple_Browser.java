package javaSDET.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.reporters.FailedReporter;

import java.time.Duration;

public class Topic_09_Multiple_Browser {
    WebDriver driver;
    By emailTextBox = By.xpath("//*[@id='email']");
    By passTextBox = By.xpath("//*[@id='pass']");
    By loginButton = By.xpath("//*[@id='send2']");

    String username = "selenium_11_001@gmail.com";
    String password = "111111";
    String domainUrl;

    @BeforeClass
    @Parameters({"server","browser"})
    //@Optional("Firefox") đặt cạnh tham số để có giá trị mặc định khi quên truyền parameter trong XML, tránh test fail.
    public void beforeClass(String serverName, @Optional("Firefox") String browserName) {
        //If-Else
        if(serverName.equalsIgnoreCase("Dev")) {
            domainUrl = "dev.techpanda.org";
        } else if (serverName.equalsIgnoreCase("Testing")) {
            domainUrl = "testing.techpanda.org";
        }else if (serverName.equalsIgnoreCase("Staging")) {
            domainUrl = "staging.techpanda.org";
        }else if (serverName.equalsIgnoreCase("Production")) {
            domainUrl = "live.techpanda.org";
        }else {
            throw new RuntimeException("Server name not supported");
        }

        //Switch-Case
        switch (browserName){
            case "Chrome":
                driver = new ChromeDriver();
                break;
            case  "Firefox":
                driver = new EdgeDriver();
                break;
            case  "Edge":
                driver = new FirefoxDriver();
                break;
            default:
                new RuntimeException("Browser not supported");
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void loginOnMultipleBrowser(){
        driver.get("http://"+ domainUrl +"/index.php/customer/account/login");

        driver.findElement(emailTextBox).sendKeys(username);
        driver.findElement(passTextBox).sendKeys(password);
        driver.findElement(loginButton).click();
        Assert.assertTrue(driver.findElement(
                By.xpath("//div[@class='col-1']//p"))
                .getText().contains(username));
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
