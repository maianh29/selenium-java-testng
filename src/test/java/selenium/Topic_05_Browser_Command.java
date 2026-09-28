package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class Topic_05_Browser_Command {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void TC_01_() {
        //Tương tác với Browser
        //driver.

        //1 - Truyền trực tiếp
        driver.get("https://live.techpanda.org/"); // ***

        //2 - Truyền gián tiếp
        String loginPageUrl = "https://live.techpanda.org/";
        driver.get(loginPageUrl);

        //Đóng Browser (đóng hết tab)
        driver.quit(); // ***

        //Tìm 1 element
        driver.findElement(By.cssSelector("")); // ***

        //Tìm nhiều element giống nhau
        driver.findElements(By.cssSelector("")); // ***

        //Lấy ra Url của page hiện tại
        driver.getCurrentUrl();

        //Lấy ra Title của page hiện tại
        driver.getTitle();

        //Lấy ra source code (HTML/ CSS/ JS/..) của page hiện tại
        driver.getPageSource();

        //================ Handle Tab/ Windows ================
        //Lấy ra Window/ Tab ID của page hiện tại
        String loginWindowID = driver.getWindowHandle();

        //Lấy ra Window/ Tab ID của tất cả các window/ tab khác
        driver.getWindowHandles();

        //Đóng 1 tab/ windown hiện tại đang đứng
        driver.close();

        //Switch qua 1 Window/ Tab
        driver.switchTo().window(loginWindowID);
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.switchTo().newWindow(WindowType.TAB);

        //================ Timeout ================
        //Chờ cho việc tìm element thành công trong khoảng thời gian cho trước
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); // ***
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        //Chờ cho việc 1 page load thành công trong khoảng thời gian cho trước
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));

        //Chờ cho đoạn script được thực thi thành công trong khoảng thời gian cho trước
        //Chỉ áp dụng cho thư viện: JavascriptExecutor
        driver.manage().timeouts().scriptTimeout(Duration.ofMillis(3000));

        driver.manage().timeouts().getScriptTimeout();
        driver.manage().timeouts().getPageLoadTimeout();
        driver.manage().timeouts().getImplicitWaitTimeout();

        //================ Browser Window ================
        //Phóng to, thu nhỏ, tràn viền Browser lên khi chạy
        driver.manage().window().maximize(); // ***
        driver.manage().window().fullscreen();
        driver.manage().window().minimize();

        //Vị trí của Browser trên màn hình
        driver.manage().window().setPosition(new Point(0,768));
        driver.manage().window().getPosition();

        //Kích thước của Browser
        driver.manage().window().setSize(new Dimension(1366, 768));
        driver.manage().window().getSize();

        //================ Log ================
        //Lấy ra tất cả các loại logType
        Set<String> logType = driver.manage().logs().getAvailableLogTypes();
        //Lấy ra 1 loại bất kỳ
        driver.manage().logs().get(LogType.DRIVER);
        driver.manage().logs().get(LogType.BROWSER);
        driver.manage().logs().get(LogType.PERFORMANCE);
        //driver.manage().logs().get(LogType.CLIENT);
        //driver.manage().logs().get(LogType.SERVER);
        //driver.manage().logs().get(LogType.PROFILER);

        //================ Cookies ================
        //Lấy ra tất cả các loại Cookies
        Set<Cookie> allCookies = driver.manage().getCookies();
        for (Cookie cookie : allCookies) {
            //Set cookie cho 1 page bất kì
            driver.manage().addCookie(cookie);

            //Xóa từng cái
            driver.manage().deleteCookie(cookie);
        }

        //Xóa hết toàn bộ
        driver.manage().deleteAllCookies();

        //================ Alert ================
        driver.switchTo().alert().accept();
        driver.switchTo().alert().getText();
        driver.switchTo().alert().dismiss();

        //================ Frame ================
        driver.switchTo().frame("");
        driver.switchTo().frame(0);
        driver.switchTo().frame(driver.findElement(By.cssSelector("")));

        driver.switchTo().defaultContent();
        driver.switchTo().parentFrame();
        driver.switchTo().activeElement();

        //================ Navigation ================
        //Tải lại trang hiện tại (F5)
        driver.navigate().refresh();

        //Quay lại trang trước đó
        driver.navigate().back();

        //Tiến tới trang tiếp theo
        driver.navigate().forward();

        //Mở ra page URL
        driver.navigate().to("https://live.techpanda.org/");



        //Tương tác với Element
        //driver.findElement(By.cssSelector(""))
    }

    @Test
    public void TC_02_() {

    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
