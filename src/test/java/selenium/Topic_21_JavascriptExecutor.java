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
import java.util.Random;

//Topic 47,48
//https://docs.google.com/document/d/1tjHswRo2ovMrT20YCVXEfidTk0yK9OcR67BQ5kG7I3s

public class Topic_21_JavascriptExecutor {
    WebDriver driver;
    JavascriptExecutor jsExecutor;
    String domain;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        jsExecutor = (JavascriptExecutor) driver;

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
    }

    @Test
    public void TC_01_Hover_SubMenu() {
        driver.get("https://www.fahasa.com/");

        //jsExecutor.executeScript("arguments[0].click();", driver.findElement(By.xpath("//span[text()='Sách Trong Nước']")));

        String fahasaDomain = (String) jsExecutor.executeScript("return document.domain;");
        String fahasaTitle = (String) jsExecutor.executeScript("return document.title;");

        executeForBrowser("return document.domain;");
    }

    @Test
    public void TC_01_TechPanda() throws InterruptedException {
        //Step 01 - Truy cập vào trang https://live.techpanda.org/
        navigateToUrlByJS("https://live.techpanda.org/");

        //Step 02 – Get domain của page.
        //Verify domain = live.techpanda.org.
        Assert.assertEquals(getDomainName(), "live.techpanda.org");
        //Cách 2
        //Assert.assertEquals(executeForBrowser("return document.domain;"), "live.techpanda.org");

        //Step 03 – Lấy URL của page.
        //Verify URL = http://live.techpanda.org/.
        Assert.assertEquals(executeForBrowser("return document.URL;"), "https://live.techpanda.org/");

        //Step 04 - Mở trang MOBILE.
        hightlightElement("//a[text()='Mobile']");
        clickToElementByJS("//a[text()='Mobile']");

        //Step 05 – Add sản phẩm SAMSUNG GALAXY vào Cart (click vào ADD TO CART).
        hightlightElement("//a[text()='Samsung Galaxy']/parent::h2//following-sibling::div[@class='actions']//button");
        clickToElementByJS("//a[text()='Samsung Galaxy']/parent::h2//following-sibling::div[@class='actions']//button");
        Thread.sleep(5000);

        //Step 06 - Verify message hiển thị: Samsung Galaxy was added to your shopping cart. - Get inner text.
        //Cách 1 - verify tương đối
        String samsungText = getInnerText();
        Assert.assertTrue(samsungText.contains("Samsung Galaxy was added to your shopping cart."));
        //Cách 2 - verify tương đối
        Assert.assertTrue(isExpectedTextInInnerText("Samsung Galaxy was added to your shopping cart."));
        //Cách 3 - verify tuyệt đối
        Assert.assertEquals(getElementTextByJS("//li[@class='success-msg']//span"),"Samsung Galaxy was added to your shopping cart.");

        //Step 07 - Mở trang Customer Service. Verify title của page = Customer Service.
        hightlightElement("//a[text()='Customer Service']");
        clickToElementByJS("//a[text()='Customer Service']");
        Assert.assertEquals(executeForBrowser("return document.title;"),"Customer Service");

        //Step 08 - Scroll tới element Newsletter textbox nằm ở cuối page.
        scrollToElementOnTop("//input[@id='newsletter']");
        hightlightElement("//input[@id='newsletter']");

        //Step 09 - Input email hợp lệ vào Newsletter textbox.
        sendkeyToElementByJS("//input[@id='newsletter']", "nma"+ new Random().nextInt(9999)+"@gmail.com");

        //Step 10 - Click button Subscribe.
        hightlightElement("//button[@class='button']");
        clickToElementByJS("//button[@class='button']");

        driver.switchTo().alert().accept();
        Thread.sleep(5000);

        //Step 11 - Verify text hiển thị: Thank you for your subscription. - Get inner text.
        Assert.assertTrue(getInnerText().contains("Thank you for your subscription."));

        //Step 12 - Navigate tới domain facebook. Verify domain sau khi navigate
        navigateToUrlByJS("https://www.facebook.com/");
        Assert.assertEquals(getDomainName(), "www.facebook.com");
    }

    @Test
    public void TC_02_Scroll() {
        driver.get("https://live.techpanda.org/index.php/customer-service/");

        scrollToElementOnTop("//input[@id='search']");
        sleepInSecond(3);

        scrollToElementOnDown("//input[@id='newsletter']");
        sleepInSecond(3);

        driver.get("https://www.fahasa.com/");

        scrollToElementOnTop("//div[contains(text(),'TỦ SÁCH NỔI BẬT')]");
        sleepInSecond(3);
    }

    @Test
    public void TC_03_Ubuntu_Validation_Msg() {
        navigateToUrlByJS("https://login.ubuntu.com/");

        driver.findElement(By.xpath("//span[text()='Log in']")).click();

        //Step 02 - Input email rỗng vào field Email
        // Verify HTML5 validation message hiển thị.
        String htmlValidationMsg = getElementValidationMessage("//form[@id='login-form']//input[@id='id_email']");
        Assert.assertEquals(htmlValidationMsg,"Please fill out this field.");

        //Step 03 - Input email không hợp lệ 'a' vào field Email. Verify message
        driver.findElement(By.xpath("//form[@id='login-form']//input[@id='id_email']")).sendKeys("a");
        driver.findElement(By.xpath("//span[text()='Log in']")).click();

        htmlValidationMsg = getElementValidationMessage("//form[@id='login-form']//input[@id='id_email']");
        Assert.assertEquals(htmlValidationMsg,"Please enter an email address.");

        //Step 03 - Input email hợp lệ 'a@b.com' vào field Email.
        // login => Verify message pass
        driver.findElement(By.xpath("//form[@id='login-form']//input[@id='id_email']")).sendKeys("a@b.com");
        driver.findElement(By.xpath("//span[text()='Log in']")).click();

        htmlValidationMsg = getElementValidationMessage("//form[@id='login-form']//input[@id='id_password']");
        Assert.assertEquals(htmlValidationMsg,"Please fill out this field.");
        Assert.assertEquals(driver.findElement(By.xpath("//form[@id='login-form']//input[@id='id_password']"))
                .getDomProperty("validationMessage"),"Please fill out this field.");

        driver.findElement(By.xpath("//form[@id='login-form']//input[@id='id_password']")).sendKeys("a@b.com");
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
    }

    @Test
    public void TC_04_() {
        //Step 01 - Truy cập vào trang https://live.techpanda.org/
        navigateToUrlByJS("https://live.techpanda.org/");

        //Step 02 - Click vào link My Account trên header
        clickToElementByJS("//div[@id='header-account']//a[text()='My Account']");

        //Step 03 - Click button CREATE AN ACCOUNT
        hightlightElement("//a[@title='Create an Account']");
        clickToElementByJS("//a[@title='Create an Account']");

        //Step 04 - Input thông tin hợp lệ vào các field First Name / Last Name / Email Address / Password / Confirm Password.
        //Lưu ý: Tạo random email cho field Email Address.
        hightlightElement("//input[@id='firstname']");
        sendkeyToElementByJS("//input[@id='firstname']","Anh");

        hightlightElement("//input[@id='lastname']");
        sendkeyToElementByJS("//input[@id='lastname']","Nguyen");

        hightlightElement("//input[@id='email_address']");
        sendkeyToElementByJS("//input[@id='email_address']","nma" + new Random().nextInt(9999)+"@gmail.com");

        hightlightElement("//input[@id='password']");
        sendkeyToElementByJS("//input[@id='password']","Anh123!@*");

        hightlightElement("//input[@id='confirmation']");
        sendkeyToElementByJS("//input[@id='confirmation']","Anh123!@*");

        //Step 05 - Click button REGISTER
        hightlightElement("//button[@title='Register']");
        clickToElementByJS("//button[@title='Register']");
        driver.switchTo().alert().accept();

        //Step 06 - Verify message xuất hiện khi đăng ký thành công: Thank you for registering with Main Website Store.
        hightlightElement("//li[@class='success-msg']");
        Assert.assertEquals(getElementTextByJS("//li[@class='success-msg']"),"Thank you for registering with Main Website Store.");

        //Step 07 - Logout khỏi hệ thống
        clickToElementByJS("//div[@id='header-account']//a[text()='Log Out']");

        //Step 08 - Verify hệ thống navigate về Home page sau khi logout thành công bằng isDisplayed() để check wait.
        Assert.assertTrue(getElementByXPath("//div[@class='page-title']").isDisplayed());
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }


    // =====================================================================
    // MỤC I: TIỆN ÍCH & ĐIỀU HƯỚNG (chuẩn bị + mở trang)
    // =====================================================================

    // 1.1. Tạm dừng chương trình theo số giây truyền vào
    public void sleepInSecond(int timeout) {
        try {
            Thread.sleep(timeout * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // 1.2. Tìm element bằng XPath
    public WebElement getElementByXPath(String locator) {
        return driver.findElement(By.xpath(locator));
    }

    // 1.3. Thực thi JavaScript trên trình duyệt
    public Object executeForBrowser(String javaScript) {
        return jsExecutor.executeScript(javaScript);
    }

    // 1.4. Navigate đến URL bằng JavaScript
    public void navigateToUrlByJS(String url) {
        jsExecutor.executeScript("window.location = '" + url + "'");
        sleepInSecond(3);
    }

    // 1.5. Lấy domain
    public String getDomainName(){
        return (String) jsExecutor.executeScript("return document.domain;");
    }

    // =====================================================================
    // MỤC II: TÌM & THAO TÁC VỚI ELEMENT (scroll → highlight → click/nhập)
    // =====================================================================

    // 2.1. Scroll xuống cuối trang
    public void scrollToBottomPage() {
        jsExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    // 2.2. Scroll để element nằm ở phía trên màn hình
    public void scrollToElementOnTop(String locator) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", getElementByXPath(locator));
    }

    // 2.3. Scroll để element nằm ở phía dưới màn hình
    public void scrollToElementOnDown(String locator) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(false);", getElementByXPath(locator));
    }

    // 2.4. Highlight element bằng cách thay đổi CSS border
    public void hightlightElement(String locator) {
        WebElement element = getElementByXPath(locator);
        String originalStyle = element.getAttribute("style");
        jsExecutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element, "border: 2px solid red; border-style: dashed;");
        sleepInSecond(2);
        jsExecutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element, originalStyle);
    }

    // 2.5. Click vào element bằng JavaScript
    public void clickToElementByJS(String locator) {
        jsExecutor.executeScript("arguments[0].click();", getElementByXPath(locator));
        sleepInSecond(3);
    }

    // 2.6. Set value cho element bằng JavaScript
    public void sendkeyToElementByJS(String locator, String value) {
        jsExecutor.executeScript("arguments[0].setAttribute('value', '" + value + "')", getElementByXPath(locator));
    }

    // =====================================================================
    // MỤC III: LẤY DỮ LIỆU (text, validation message, attribute)
    // =====================================================================

    // 3.1. Lấy text của element bằng JavaScript
    public String getElementTextByJS(String locator) {
        return (String) jsExecutor.executeScript("return arguments[0].textContent;", getElementByXPath(locator));
    }

    // 3.2. Lấy toàn bộ text hiển thị trên trang bằng JavaScript
    public String getInnerText() {
        return (String) jsExecutor.executeScript("return document.documentElement.innerText;");
    }

    // 3.3. Lấy HTML5 validation message của element
    public String getElementValidationMessage(String locator) {
        return (String) jsExecutor.executeScript("return arguments[0].validationMessage;", getElementByXPath(locator));
    }

    // 3.4. Lấy giá trị của một attribute trong DOM
    public String getAttributeInDOM(String locator, String attributeName) {
        return (String) jsExecutor.executeScript("return arguments[0].getAttribute('" + attributeName + "');", getElementByXPath(locator));
    }

    // =====================================================================
    // MỤC IV: SỬA DOM (thêm / xóa attribute)
    // =====================================================================

    // 4.1. Thêm hoặc thay đổi attribute của element trong DOM
    public void setAttributeInDOM(String locator, String attributeName, String attributeValue) {
        jsExecutor.executeScript("arguments[0].setAttribute('" + attributeName + "', '" + attributeValue +"');", getElementByXPath(locator));
    }

    // 4.2. Xóa một attribute khỏi element trong DOM
    public void removeAttributeInDOM(String locator, String attributeRemove) {
        jsExecutor.executeScript("arguments[0].removeAttribute('" + attributeRemove + "');", getElementByXPath(locator));
    }

    // =====================================================================
    // MỤC V: VERIFY (bước cuối của test case)
    // =====================================================================

    // 5.1. Kiểm tra text mong đợi có tồn tại trong toàn bộ nội dung text của trang hay không
    public boolean isExpectedTextInInnerText(String textExpected) {
        String textActual = (String) jsExecutor.executeScript("return document.documentElement.innerText.match('" + textExpected + "')[0];");
        return textActual.equals(textExpected);
    }

    // 5.2. Kiểm tra image đã load thành công hay chưa
    public boolean isImageLoaded(String locator) {
        boolean status = (boolean) jsExecutor.executeScript(
                "return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", getElementByXPath(locator));
        return status;
    }
}
