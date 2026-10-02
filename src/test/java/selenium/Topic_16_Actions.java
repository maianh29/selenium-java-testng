package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.event.InputEvent;
import java.io.*;
import java.nio.charset.Charset;
import java.security.Key;
import java.time.Duration;
import java.util.List;

//https://docs.google.com/document/d/15MqNX4HLiR29Vn2XhFhugTb2AJpAT16tiEGHzQ0GeFo

public class Topic_16_Actions {
    WebDriver driver;
    Actions actions;
    Alert alert;
    WebDriverWait wait;
    JavascriptExecutor jsExecutor;
    String filePath = System.getProperty("user.dir")+"\\src\\test\\resources\\dragDrop.js";

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        actions = new Actions(driver);
        jsExecutor = (JavascriptExecutor) driver;

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        wait =  new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void TC_00() {
        driver.get("");

        actions.click(driver.findElement(By.cssSelector(""))).perform();

        actions.moveToElement(driver.findElement(By.cssSelector("")))
                .pause(Duration.ofSeconds(3))
                .click(driver.findElement(By.cssSelector("")))
                .build().perform();
    }

//Topic 38

    @Test
    public void TC_01_Hover_Tooltip() {
        driver.get("https://automationfc.github.io/jquery-tooltip/");
        //2 - Hover chuột vào textbox
        actions.moveToElement(driver.findElement(By.cssSelector("input#age"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Kiểm tra tooltip xuất hiện
        Assert.assertTrue(driver.findElement(By.cssSelector("div.ui-tooltip-content")).isDisplayed());
    }

    @Test
    public void TC_02_Hover_Menu() {
        driver.get("https://coinmarketcap.com/");
        //2 - Hover chuột vào textbox
        actions.moveToElement(driver.findElement(By.xpath("//div[text()='Dashboards']"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        driver.findElement(By.xpath("//div[@class='section']//a[text()='Bitcoin ETFs']")).click();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Kiểm tra tooltip xuất hiện
        Assert.assertTrue(driver.findElement(By.xpath("//div/a[text()='BTC ETFs']")).isDisplayed());
    }

    @Test
    public void TC_03_Hover_SubMenu() {
        driver.get("https://www.fahasa.com/");
        //2 - Hover chuột vào bất kỳ trang nào trên Menu trái
        actions.moveToElement(driver.findElement(By.cssSelector("span.icon_menu"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();

        actions.moveToElement(driver.findElement(By.xpath("//span[text()='Sách Trong Nước']"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();

        actions.click(driver.findElement(By.xpath("//div[contains(@class,'fhs_menu_content')]//a[text()='Quản Trị - Lãnh Đạo']"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Kiểm tra các trang (sub-menu) xuất hiện khi hover thành công
        Assert.assertTrue(driver.findElement(By.xpath("//strong[text()='Quản Trị - Lãnh Đạo']")).isDisplayed());
    }

    @Test
    public void TC_04_Click_Hold() {
        driver.get("https://automationfc.github.io/jquery-selectable/");
        //2 - Click & hold từ 1->4
        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li"));
        actions.clickAndHold(numbers.get(5))
                .pause(Duration.ofSeconds(3))
                .moveToElement(numbers.get(23))
                .release()  //Nhả chuột trái
                .perform(); //Thực thi
        //3 - Sau khi chọn - kiểm tra có đúng 4 phần tử đã được chọn thành công
        Assert.assertEquals(driver.findElements(By.cssSelector("ol#selectable>li.ui-selected")).size(), 15);
    }

    @Test
    public void TC_05_Click_Select() {
        driver.get("https://automationfc.github.io/jquery-selectable/");
        //2 - Click & select random từ 1-3-6-11
        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li"));

        String osName = System.getProperty("os.name");
        Keys keys = osName.contains("Windows") ? Keys.CONTROL : Keys.COMMAND;

        actions.keyDown(keys).perform(); //C2
        actions.click(numbers.get(0))
                .click(numbers.get(2))
                .click(numbers.get(5))
                .click(numbers.get(10))
                .perform();
        actions.keyUp(Keys.CONTROL).perform();  //C1

        //3 - Sau khi chọn - kiểm tra có đúng 4 phần tử đã được chọn thành công
        Assert.assertEquals(driver.findElements(By.cssSelector("ol#selectable>li.ui-selected")).size(), 4);
    }

//Topic 39

    @Test
    public void TC_06_Double_Click() {
        driver.get("https://automationfc.github.io/basic-form/index.html");
        //2 - Double click button: Double click
        if(driver.toString().contains("Firefox")){
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);",
                    driver.findElement(By.xpath("//button[text()='Double click me']")));
            actions.pause(Duration.ofSeconds(3)).perform();
        }
        actions.doubleClick(driver.findElement(By.xpath("//button[text()='Double click me']"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Verify text trong đc hiển thị bên dưới: Hello Automation Guys!
        Assert.assertEquals(driver.findElement(By.cssSelector("p#demo")).getText(),"Hello Automation Guys!");
    }

    @Test
    public void TC_07_Right_Click() throws InterruptedException {
        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        //2 - Right click element: right click me
        actions.contextClick(driver.findElement(By.cssSelector("span.context-menu-one"))).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Kiểm tra Quit menu hiển thị
        WebElement menuQuit = driver.findElement(By.xpath("//span[text()='Quit']"));
        Assert.assertTrue(menuQuit.isDisplayed());
        //4 - Hover chuột vào: Quit
        actions.moveToElement(menuQuit).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //5 - Verify Quit (visible + hover) với xpath
        Assert.assertTrue(driver.findElement(By.cssSelector("li.context-menu-icon-quit.context-menu-visible.context-menu-hover")).isDisplayed());
        //6 - Click Quit
        menuQuit.click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(2000);
        //7 - Kiểm tra Quit menu ko còn hiển thị
        Assert.assertFalse(menuQuit.isDisplayed());
    }

    @Test
    public void TC_08_Drag_Drop_HTML4() {
        driver.get("https://automationfc.github.io/kendo-drag-drop/");
        //2 - Kéo hình tròn nhỏ vào hỉnh tròn lớn
        WebElement elementDrag = driver.findElement(By.cssSelector("div#draggable"));
        WebElement elementDrop = driver.findElement(By.cssSelector("div#droptarget"));
        actions.dragAndDrop(elementDrag, elementDrop).perform();
        actions.pause(Duration.ofSeconds(3)).perform();
        //3 - Verify message đã thay đổi: You did great!
        Assert.assertEquals(elementDrop.getText(),"You did great!");
        //4 - Verify background color của hình tròn lớn chuyển qua màu xanh da trời
        String background = elementDrop.getCssValue("background-color");
        Assert.assertEquals(Color.fromString(background).asHex(),"#03a9f4");
    }

    @Test
    public void TC_09_Drag_Drop_HTML5() throws InterruptedException, IOException {
        driver.get("https://automationfc.github.io/drag-drop-html5/");
        //2 - Sử dụng Js/Jquery để kéo thả từ A qua B và ngc lại
        jsExecutor.executeScript(getContentFile(filePath));
        Thread.sleep(2000);
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-a>header")).getText(),"B");
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-b>header")).getText(),"A");

        jsExecutor.executeScript(getContentFile(filePath));
        Thread.sleep(2000);
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-a>header")).getText(),"A");
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-b>header")).getText(),"B");
    }
    public String getContentFile(String filePath) throws IOException {
        Charset cs = Charset.forName("UTF-8");
        FileInputStream stream = new FileInputStream(filePath);
        try {
            Reader reader = new BufferedReader(new InputStreamReader(stream, cs));
            StringBuilder builder = new StringBuilder();
            char[] buffer = new char[8192];
            int read;
            while ((read = reader.read(buffer, 0, buffer.length)) > 0) {
                builder.append(buffer, 0, read);
            }
            return builder.toString();
        } finally {
            stream.close();
        }
    }

    @Test
    public void TC_09_DragDrop_HTML5_Offset() throws InterruptedException, IOException, AWTException {
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");

        String sourceXpath = "//div[@id='column-a']";
        String targetXpath = "//div[@id='column-b']";

        dragAndDropHTML5ByXpath(sourceXpath, targetXpath);
        Thread.sleep(3000);

        dragAndDropHTML5ByXpath(sourceXpath, targetXpath);
        Thread.sleep(3000);

        dragAndDropHTML5ByXpath(sourceXpath, targetXpath);
        Thread.sleep(3000);
    }

    public void dragAndDropHTML5ByXpath(String sourceLocator, String targetLocator) throws AWTException {

        WebElement source = driver.findElement(By.xpath(sourceLocator));
        WebElement target = driver.findElement(By.xpath(targetLocator));

        // Setup robot
        Robot robot = new Robot();
        robot.setAutoDelay(500);

        // Get size of elements
        Dimension sourceSize = source.getSize();
        Dimension targetSize = target.getSize();

        // Get center distance
        int xCentreSource = sourceSize.width / 2;
        int yCentreSource = sourceSize.height / 2;
        int xCentreTarget = targetSize.width / 2;
        int yCentreTarget = targetSize.height / 2;

        Point sourceLocation = source.getLocation();
        Point targetLocation = target.getLocation();

        // Make Mouse coordinate center of element
//        sourceLocation.x += 20 + xCentreSource;
//        sourceLocation.y += 110 + yCentreSource;
//        targetLocation.x += 20 + xCentreTarget;
//        targetLocation.y += 110 + yCentreTarget;

        // Move mouse to drag from location
        robot.mouseMove(sourceLocation.x, sourceLocation.y);

        // Click and drag
        robot.mousePress(InputEvent.BUTTON1_MASK);
        robot.mousePress(InputEvent.BUTTON1_MASK);
        robot.mouseMove(((sourceLocation.x - targetLocation.x) / 2) + targetLocation.x, ((sourceLocation.y - targetLocation.y) / 2) + targetLocation.y);

        // Move to final position
        robot.mouseMove(targetLocation.x, targetLocation.y);

        // Drop
        robot.mouseRelease(InputEvent.BUTTON1_MASK);
    }
    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
