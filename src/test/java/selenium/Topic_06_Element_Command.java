package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_06_Element_Command {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void TC_01_() {
        // Tương tác với Element

        //Thao tác trực tiếp (ko cần khai báo biến)
        //driver.findElement(By.cssSelector("")).  // ***

        //Khai báo biến để sử dụng lại nhiều lần
        //Khai báo + khởi tạo cùng lúc
        //Dấu = dùng để gán dữ liệu vào biến
        WebElement webElement = driver.findElement(By.cssSelector(""));

        //Nhập gtri vào những loại element có thể edit được (Editable): Textbox, Textarea, Dropdown
        webElement.sendKeys("anh@gmail.com"); // ***

        //Xóa dữ liệu trước khi nhập (nếu có)
        webElement.clear();

        //Click vào 1 element (Clickable): button, checkbox, radio, link, image, icon
        webElement.click(); // ***

        //Chỉ có tác dụng với Form (login, register, search,..)
        //tương tự nhấn Enter — gửi request lên server mà không cần click button
        webElement.submit(); // ***

        //Dùng cho tất cả các loại element để kiểm tra nó có hiển thị hay không
        //Tất cả các hàm có tiền tố là isXXX đều cần phải kiểm tra tính đúng sai

        //Mong đợi 1 element có kết quả trả về là đúng
        Assert.assertTrue(webElement.isDisplayed()); // ***

        //Kiểm tra 1 element có cho phép thao tác lên hay ko (ko bị disable)
        Assert.assertTrue(webElement.isEnabled());
        Assert.assertFalse(webElement.isEnabled());

        //Để kiểm tra 1 element đã được chọn hay chưa
        //Dùng cho 3 loại element (Checkbox/Radio/Dropdown)
        Assert.assertTrue(webElement.isSelected()); // ***
        Assert.assertFalse(webElement.isSelected());

        // Các hàm tiền tố getXXX sẽ trả về dữ liệu để dùng kiểm tra ở bước tiếp theo
        // Nếu kiểm tra trực tiếp thì ko cần khai báo biến
        // Nếu dùng qua bước sau thì khai báo biến để sử dụng lại nhiều lần

        // Lấy ra text của element (Link/ Button/ Message/...)
        Assert.assertEquals(webElement.getText(), "This is a required field."); // ***

        // New User
        String userID = webElement.getText();
        Assert.assertEquals(userID, "546812");

        // Dashboard
        Assert.assertEquals(userID, "546812");

        //Thường dùng ở các version của Selenium 3.x trở xuống
        webElement.getAttribute("placeholder");

        //Thường dùng ở các version của Selenium 4.x trở xuống
        //Lấy ra thuộc tính bên cây HTML
        webElement.getDomAttribute("placeholder"); // ***

        //Lấy ra thuộc tính bên cây Properties
        //Firefox cần show DOM Properties ra mới có bên Dev Tools
        webElement.getDomProperty("placeholder"); // ***
        webElement.getDomProperty("textContent");
        webElement.getDomProperty("value");
        webElement.getDomProperty("innerText");
        webElement.getDomProperty("validationMessage");

        //Lấy ra các thuộc tính về Css của element (FE)
        // Font/ Color/ Size/ Location/ Position/ ...
        //Firefox nằm ở tab Rules
        //Chrome/ Edge nằm ở tab Styles
        webElement.getCssValue("font-size"); // ***
        webElement.getCssValue("background-color");
        webElement.getCssValue("font-family");
        webElement.getCssValue("text-align");

        //Xử lý Shadow DOM
        webElement.getShadowRoot();

        //Nằm trong tab Accessibility
        //Selenium version 4.x mới có
        webElement.getAccessibleName();
        webElement.getAriaRole();

        //Lấy ra tọa độ element trên màn hình
        Point elementLocation = webElement.getLocation();
        elementLocation.getX();
        elementLocation.getY();

        //Lấy ra kích thước của element (Rộng - Cao)
        Dimension elementSize = webElement.getSize();
        elementSize.getWidth();
        elementSize.getHeight();

        //Bao gồm cả kích thước và vị trí của element
        Rectangle elementRect = webElement.getRect();
        Dimension elementSizeSecond = elementRect.getDimension();

        elementSizeSecond.getWidth();
        elementSizeSecond.getHeight();

        elementRect.getHeight();
        elementRect.getWidth();

        Point elementLocationSecond = elementRect.getPoint();

        elementLocationSecond.getX();
        elementLocationSecond.getY();

        elementRect.getX();
        elementRect.getY();

        //Khi ko biết tên thẻ của element (TH: dùng Css để viết tắt Locator)
        webElement.getTagName();
        //input

        //Lấy ra hình ảnh của trang/ element trả về kiểu file/ Byte/ ..
        webElement.getScreenshotAs(OutputType.BYTES);
        webElement.getScreenshotAs(OutputType.FILE);
        webElement.getScreenshotAs(OutputType.BASE64);
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
