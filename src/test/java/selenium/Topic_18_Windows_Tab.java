package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

//Topic 42
//TC13,14,16: https://docs.google.com/document/d/1IZn3_cDV95SRT7RuEl8NWjxw4IPmjwMpd38-HmXfgYM/edit?tab=t.0#heading=h.srfbst1tqv4y

public class Topic_18_Windows_Tab {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        //Chờ cho element xuất hiện để thao tác trong 30s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_13_() throws InterruptedException {
        //Step 01 - Truy cập vào trang
        driver.get("https://automationfc.github.io/basic-form/index.html");
        //Lấy ra Window ID của tab hiện tại mà driver đang đứng
        String githubID = driver.getWindowHandle();

        //============================= GOOGLE =============================
        //Step 02 - Click "GOOGLE" link -> Switch qua tab mới
        driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
        Thread.sleep(2000);
        switchToWindowByID(githubID);

        //Step 03 - Kiểm tra title của window mới = Google
        Assert.assertEquals(driver.getTitle(), "Google");
        driver.findElement(By.cssSelector("textarea[name='q']")).sendKeys("Donald Trump");
        Thread.sleep(2000);

        //Step 04 - Switch về parent window
        switchToWindowByTitle("Selenium WebDriver");
        Thread.sleep(2000);

        //============================= FACEBOOK =============================
        //Step 05 - Click "FACEBOOK" link -> Switch qua tab mới
        driver.findElement(By.xpath("//a[text()='FACEBOOK']")).click();
        Thread.sleep(2000);
        switchToWindowByTitle("Facebook");

        //Step 06 - Kiểm tra title của window mới = Facebook - điền email, pass
        Assert.assertEquals(driver.getTitle(), "Facebook");
        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("automationfc.vn@gmail.com");
        driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("123456789");

        //Step 07 - Switch về parent window
        switchToWindowByTitle("Selenium WebDriver");
        Thread.sleep(2000);

        //============================= TIKI =============================
        //Step 08 - Click "TIKI" link -> Switch qua tab mới
        driver.findElement(By.xpath("//a[text()='TIKI']")).click();
        Thread.sleep(2000);
        switchToWindowByTitle("Tiki - Mua hàng online giá tốt, hàng chuẩn, ship nhanh");

        //Step 09 - Kiểm tra title của window mới = "Tiki - Mua hàng online giá tốt, hàng chuẩn, ship nhanh"
        Assert.assertEquals(driver.getTitle(), "Tiki - Mua hàng online giá tốt, hàng chuẩn, ship nhanh");

        //============================= BACK =============================
        //Step 10 - Close tất cả cửa sổ/tab ngoại trừ parent
        closeAllWindow(githubID);

        //Step 11 - Kiểm tra đã quay về parent window thành công (title / url)
        Assert.assertEquals(driver.getTitle(),"Selenium WebDriver");
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationfc.github.io/basic-form/index.html");
    }

    //Chỉ áp dụng với 2 Window/Tab
    public void switchToWindowByID(String windowID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(windowID)) {
                driver.switchTo().window(id);
            }
        }
    }

    //2 Window/ Tab trở lên
    private void switchToWindowByTitle(String title) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            System.out.println("Window ID = " + id);
            driver.switchTo().window(id);

            String pageTitle = driver.getTitle();
            System.out.println("Window Title = " + pageTitle);
            if (pageTitle.equals(title)) {
                break;
            }
        }
    }

    private void closeAllWindow(String windowID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(windowID)) {
                driver.switchTo().window(id);   //Switch sang window cần đóng
                driver.close();     //đóng window hiện tại
            }
        }
        driver.switchTo().window(windowID);     //Quay lại parent window
    }

    @Test
    public void TC_14_TechPanda() throws InterruptedException {
        //Step 01 - Truy cập vào trang: http://live.techpanda.org/
        driver.get("http://live.techpanda.org/");

        //Step 02 - Click vào Mobile tab
        driver.findElement(By.xpath("//a[text()='Mobile']")).click();

        //Step 03 - Add sản phẩm Sony Xperia vào để Compare (Add to Compare)
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/parent::h2//" +
                "following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();
        //Verify text hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("li.success-msg span")).getText(), "The product Sony Xperia has been added to comparison list.");

        //Step 04 - Add sản phẩm Samsung Galaxy vào để Compare (Add to Compare)
        driver.findElement(By.xpath("//a[text()='Samsung Galaxy']/parent::h2//" +
                "following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();
        //Verify text hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("li.success-msg span")).getText(), "The product Samsung Galaxy has been added to comparison list.");

        //Step 05 - Click to Compare button
        String mobileWindowID = driver.getWindowHandle();
        driver.findElement(By.cssSelector("button[title='Compare']")).click();
        Thread.sleep(3000);

        //Step 06 - Switch qua cửa sổ mới (chứa 2 sản phẩm đã được Add vào để Compare)
        switchToWindowByID(mobileWindowID);

        //Step 07 - Verify title của cửa sổ
        Assert.assertEquals(driver.getTitle(),"Products Comparison List - Magento Commerce");

        //Step 08 - Close tab và chuyển về Parent Window
        //closeAllWindow(mobileWindowID);
        driver.findElement(By.cssSelector("button[title='Close Window']")).click();
        switchToWindowByTitle("Mobile");

        //Step 09 - Click 'Clear All' link và accept alert
        driver.findElement(By.xpath("//a[text()='Clear All']")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(4000);


        //Step 10 - Verify message xuất hiện: The comparison list was cleared.
        Assert.assertEquals(driver.findElement(By.cssSelector("li.success-msg")).getText(),"The comparison list was cleared.");
    }

    @Test
    public void TC_15_TechPanda_Selenium_4x() {
        //Trang A
        driver.get("http://live.techpanda.org/index.php/mobile.html");

        //Trang B
        driver.switchTo().newWindow(WindowType.TAB).get("https://admin-demo.nopcommerce.com");
        driver.findElement(By.cssSelector("input#Email")).sendKeys("admin@yourstore.com");
        driver.findElement(By.cssSelector("input#Password")).sendKeys("admin");

        driver.findElement(By.cssSelector("button.login-button")).click();

        //Trang A
        switchToWindowByTitle("Home page");
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/parent::h2//" +
                "following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();

    }
    @Test
    public void TC_16_Havard() {
        //Step 01 - Truy cập vào trang: https://courses.dce.harvard.edu/
        driver.get("https://courses.dce.harvard.edu/");
        //Step 02 - Click vào Student Login
        String courseID = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a.anon-only")).click();
        //Step 03 - Switch qua cửa sổ mới
        switchToWindowByID(courseID);
        //Step 04 - Verify màn hình Login Portal hiển thị
        Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='DCE Login Portal']")).isDisplayed());
        //Step 05 - Close cửa sổ Login đi và switch về trang trước đó
        closeAllWindow(courseID);
        //Step 06 - Verify màn hình "Authentication was not successful." hiển thị
        Assert.assertTrue(driver.findElement(By.cssSelector("p.sam-wait__message")).getText().contains("Authentication was not successful."));
        //Step 07 - Close popup Authentication Login và nhập các thông tin hợp lệ vào ô Search Courses
        driver.findElement(By.cssSelector("button.sam-wait__close")).click();

        String courseName= "Data Science: An Artificial Ecosystem";
        driver.findElement(By.cssSelector("input#crit-keyword")).sendKeys(courseName);

        new Select(driver.findElement(By.cssSelector("select#crit-srcdb"))).selectByVisibleText("Harvard Summer School 2026");
        new Select(driver.findElement(By.cssSelector("select#crit-summer_school"))).selectByVisibleText("Harvard College");
        new Select(driver.findElement(By.cssSelector("select#crit-session"))).selectByVisibleText("Any Part of Term");

        driver.findElement(By.cssSelector("button#search-button")).click();
        //Step 08 - Verify thông tin Course được hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("span.result__title")).getText(),courseName);
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
