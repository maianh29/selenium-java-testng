package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 54 (54p)

public class Topic_23_Wait_PIV_ExplicitWait_Method {
    // Biến Global
    WebDriver driver;
    //wait tường minh
    WebDriverWait explicitWait;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();   //new xong sẽ có dữ liệu
        
        //Khởi tạo 1 biến WebDriverWait với tổng time là 5s - polling time là 0.5s (mặc định)
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        //Khởi tạo 1 biến WebDriverWait với tổng time là 5s - polling time là 0.1s
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5), Duration.ofMillis(100));
    }

    @Test
    public void TC_01_Method() {
        //Visible: Chờ cho 1/ nhiều element xuất hiện/ hiển thị
        //Lưu ý tham số của hàm
        explicitWait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector(""))));
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("")));

        explicitWait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.cssSelector("")) ));
        explicitWait.until(ExpectedConditions.visibilityOfAllElements(driver.findElement(By.cssSelector("input#email")) ,
                                                                        driver.findElement(By.cssSelector("input#pass"))));

        explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("")));

        //Invisible
        explicitWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(""))));
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("")));

        explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("")) ));
        explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElement(By.cssSelector("input#email")) ,
                driver.findElement(By.cssSelector("input#pass"))));

        explicitWait.until(ExpectedConditions.invisibilityOfElementWithText(By.cssSelector(""),"Hello World"));

        //Presence + Staleness
        explicitWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("")));
        explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("")));

        //Clickable
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("")));
        explicitWait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector(""))));

        //Selected
        explicitWait.until(ExpectedConditions.elementToBeSelected(By.cssSelector("")));
        explicitWait.until(ExpectedConditions.elementToBeSelected(driver.findElement(By.cssSelector(""))));

        //Frame/ Alert
        explicitWait.until(ExpectedConditions.alertIsPresent());
        explicitWait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("")));

        //and/ or/ not
        explicitWait.until(ExpectedConditions.and(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("")),
                ExpectedConditions.elementToBeClickable(By.cssSelector(""))
        ));

        explicitWait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("")),
                ExpectedConditions.elementToBeClickable(By.cssSelector(""))
        ));

        explicitWait.until(ExpectedConditions.not(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(""))));

        //Title/ URL
        explicitWait.until(ExpectedConditions.titleIs(""));
        explicitWait.until(ExpectedConditions.titleContains("Hello World"));

        explicitWait.until(ExpectedConditions.urlToBe("https://www.google.com"));
        explicitWait.until(ExpectedConditions.urlContains("/dynamic-loading/"));

        //Attribute/ Property
        explicitWait.until(ExpectedConditions.attributeToBe(By.cssSelector(""),"value","Enter to textbox"));
        explicitWait.until(ExpectedConditions.attributeContains(By.cssSelector(""),"value","Enter to textbox"));

        explicitWait.until(ExpectedConditions.domAttributeToBe(driver.findElement(By.cssSelector("")),"value","Enter to textbox" ));
        explicitWait.until(ExpectedConditions.domPropertyToBe(driver.findElement(By.cssSelector("")),"value","Enter to textbox" ));

        //Number
        explicitWait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector(""),15));
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
