package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Topic 52 (54p)
//Điều kiện 1: Element có trên UI và có trong HTML
//Điều kiện 2: Element ko có trên UI và có trong HTML
//Điều kiện 3: Element ko có trên UI và ko có trong HTML

public class Topic_23_Wait_PII_FindElement {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    //1 - findElement/s bị ảnh hưởng bởi implicitWait
    // Nếu có set timeout thì lấy mốc đó làm tổng time
    // Nếu ko set thì tổng time = 0

    @Test
    public void TC_01_FindElement() {
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");

        //Xét 3 TH để xem phản ứng và kết quả của từng TH khi sử dụng các hàm
        //TH1: Tìm nhưng thấy 1 element     => trả về element đó (đầu tiên)
        driver.findElement(By.cssSelector("input#email"));

        //TH2: Tìm nhưng thấy nhiều element => trả về element đầu tiên - các element còn lại ko quan tâm
        System.out.println(driver.findElement(By.cssSelector("input")).getDomAttribute("name"));

        //TH3: Tìm nhưng ko thấy element    => lặp lại tìm mỗi nửa giây
        // - tìm thấy -> trả về element đầu tiên (ko chờ hết time còn lại)
        // - ko thấy  -> đến giây cuối cùng (hết time) thì đánh fail step và trả về Exception NoSuchElementException
        driver.findElement(By.id("advice-required-entry-email"));

    }

    @Test
    public void TC_02_FindElements() {
        driver.get("https://live.techpanda.org/index.php/customer/account/login/");

        List<WebElement> elements;

        //TH1: Tìm nhưng thấy 1 element
        //Trả về 1 list element chứa 1 element đó
        elements = driver.findElements(By.cssSelector("input#email"));
        System.out.println(elements.size());

        //TH2: Tìm nhưng thấy nhiều element
        //Trả về 1 list element chứa nhiều element đó
        elements = driver.findElements(By.cssSelector("input"));
        System.out.println(elements.size());

        //TH3: Tìm nhưng ko thấy element    => lặp lại tìm mỗi nửa giây
        // - tìm thấy -> trả về số lượng element tương ứng (ko chờ hết time còn lại)
        // - ko thấy  -> đến giây cuối cùng (hết time) thì ko đánh fail step và trả về 1 List Element rỗng (empty/=0)
        elements = driver.findElements(By.cssSelector("input#selenium"));
        System.out.println(elements.size());
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
