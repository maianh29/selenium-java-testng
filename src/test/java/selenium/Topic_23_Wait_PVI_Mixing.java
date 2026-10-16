package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Date;
import java.util.List;

//Topic 57

public class Topic_23_Wait_PVI_Mixing {
    WebDriver driver;
    WebDriverWait explicitWait;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
    }

    @Test
    public void TC_01_Only_Implicit() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //tìm element non-presen (ko có trong html,ui)
        try {
            System.out.println("Start time = " + new Date().toString());
            driver.findElement(By.cssSelector("input[name='name']"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            System.out.println("End time = " + new Date().toString());
        }
    }

    @Test
    public void TC_02_Only_Explicit() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        //tìm element non-presen (ko có trong html,ui)
        try {
            System.out.println("Start time = " + new Date().toString());
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='name']")));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            System.out.println("End time = " + new Date().toString());
        }
    }

    @Test
    public void TC_03_Mix_By() {
        //Equal = 5s
        //Less
        //More
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //Case 1
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        //Case 2,3, 4
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            System.out.println("Start time = " + new Date().toString());
            //Case 1 = 5s
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='name']")));

            //Case 2 = 15s
            List<WebElement> elements = driver.findElements(By.cssSelector("input[name='name']"));//vì nó pass nên chạy hết 10s thì tiếp
            explicitWait.until(ExpectedConditions.visibilityOfAllElements(elements));

            //Case 3 = 10s
            explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("input[name='name']")));

            //Case 4 = 10s
            WebElement element = driver.findElement(By.cssSelector("input[name='name']"));//vì fail luôn nên chỉ hết 10s
            explicitWait.until(ExpectedConditions.visibilityOf(element));//chưa chạy

        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            System.out.println("End time = " + new Date().toString());
        }
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
