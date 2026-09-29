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
import java.util.Random;

//Topic 30: https://www.youtube.com/watch?v=Q0ePb4uouqQ
//TC_05: https://docs.google.com/document/d/1QRI6jdKoCiMB3K7s16f3jEtAVHICdROpw_t30RD8gac/edit?tab=t.0#heading=h.usacy04kvf8d

public class Topic_11_Custom_Dropdown {
    WebDriver driver;
    WebDriverWait explicitWait;
    String firstName, lastName, employeeID, userName, password, passportNumber, passportComment;
    By loadingIcon = By.cssSelector(".oxd-loading-spinner");

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.manage().window().maximize();
        //Chờ cho element xuất hiện để thao tác trong 30s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        firstName = "Anh";
        lastName = "Nguyen";
        userName = "anh.nguyen" + new Random().nextInt(9999);
        password = "Anhnguyen123!@#";
        passportNumber = "123-456-789";
        passportComment = "123 P0 Box\nLos Angeles\nUSA";
    }

    @Test
    public void TC_05_1JQuery(){
        //Step 01 - Truy cập vào trang
        driver.get("http://jqueryui.com/resources/demos/selectmenu/default.html");

        /* ----- THAO TÁC VỚI SPEED ----- */
        //Step 02 - Chọn Medium trong dropdown "Select a speed"
        selectItemDropdownByCss("span#speed-button", "ul#speed-menu div", "Medium");
        //Step 03 - Kiểm tra item đã đuwocj chọn thành công
        Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).getText(), "Medium");

        //Step 04 - Chọn và kiểm tra cho các item khác: Slower, Faster
        selectItemDropdownByCss("span#speed-button", "ul#speed-menu div", "Faster");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button>span.ui-selectmenu-text")).getText(), "Faster");

        /* ----- THAO TÁC VỚI SALUTATION (title) ----- */
        selectItemDropdownByCss("span#salutation-button", "ul#salutation-menu div", "Dr.");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#salutation-button>span.ui-selectmenu-text")).getText(), "Dr.");

        selectItemDropdownByCss("span#salutation-button", "ul#salutation-menu div", "Mrs.");
        Assert.assertEquals(driver.findElement(By.cssSelector("span#salutation-button>span.ui-selectmenu-text")).getText(), "Mrs.");
    }

    @Test
    public void TC_05_2ReactJS() {
        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-selection/");

        selectItemDropdownByCss("div.ui.fluid.selection.dropdown", "div.item span", "Matt");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Matt");

        selectItemDropdownByCss("div.ui.fluid.selection.dropdown", "div.item span", "Elliot Fu");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Elliot Fu");
    }

    @Test
    public void TC_05_3VueJS() {
        driver.get("https://mikerodham.github.io/vue-dropdowns/");

        selectItemDropdownByCss("div.btn-group", "ul.dropdown-menu a", "Second Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(), "Second Option");
    }

//Topic 31: https://www.youtube.com/watch?v=3eZuIx_I7GI

    @Test
    public void TC_01_OrangeHRM() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //Login
        driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 03 - Mở trang PIM
        driver.findElement(By.xpath("//span[text()='PIM']/ancestor::li")).click();
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 04 - Mở trang Add Employee
        driver.findElement(By.xpath("//a[text()='Add Employee']/parent::li")).click();
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        //Step 05 - Nhập thông tin hợp lệ vào các textbox: FirstName/ LastName
        driver.findElement(By.cssSelector("input.orangehrm-firstname")).sendKeys(firstName);
        driver.findElement(By.cssSelector("input.orangehrm-lastname")).sendKeys(lastName);
        //Get dữ liệu từ EmployeeID textbox lưu vào biến để sử dụng cho các step sau
        employeeID = driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).getDomProperty("value");
        System.out.println("Employee ID = " + employeeID);

        //Click 'Create Login Details'
        //Handle các loading
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        driver.findElement(By.xpath("//p[text()='Create Login Details']/following-sibling::div//span")).click();

        //Nhập thông tin hợp lệ vào các textbox: Username/ Password/ Confirm Password
        driver.findElement(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input")).sendKeys(userName);
        driver.findElement(By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input")).sendKeys(password);
        driver.findElement(By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input")).sendKeys(password);

        //Step 06 - Click Save button
        driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
        sleepInSeconds(4);

        //Step 07 - Verify dữ liệu đã nhập ở màn hình Add Employee đúng với dữ liệu hiển thị ở trang Persional Detail
        //Verify text
        //Assert.assertEquals(driver.findElement(By.cssSelector("p.oxd-text--toast-message")).getText(),"Successfully Saved");
        Assert.assertTrue(driver.findElement(By.xpath("//div[contains(@class,'oxd-toast-content--success')]/p[text()='Successfully Saved']")).isDisplayed());

        //Loading Icon 1 (Add New Employee)
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));
        //Loading Icon 2 (Persional Details)
        Assert.assertTrue(explicitWait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(loadingIcon))));

        Assert.assertEquals(driver.findElement(By.cssSelector("input[name='firstName']")).getDomProperty("value"), firstName);
        Assert.assertEquals(driver.findElement(By.cssSelector("input[name='lastName']")).getDomProperty("value"), lastName);
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).getDomProperty("value"), employeeID);
        Assert.assertTrue(driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).isEnabled());

        //Nationality dropdown
        selectItemDropdown(By.xpath("//label[text()='Nationality']/parent::div/following-sibling::div/div/div"),
                            By.cssSelector("div.oxd-select-dropdown span"),"Vietnamese");
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Nationality']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']")).getText(), "Vietnamese");

        //Marital Status dropdown
        selectItemDropdown(By.xpath("//label[text()='Marital Status']/parent::div/following-sibling::div/div/div"),
                By.cssSelector("div.oxd-select-dropdown span"),"Single");
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Marital Status']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']")).getText(), "Single");

        //Blood Type dropdown
        selectItemDropdown(By.xpath("//label[text()='Blood Type']/parent::div/following-sibling::div/div/div"),
                By.cssSelector("div.oxd-select-dropdown span"),"O+");
        Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Blood Type']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']")).getText(), "O+");
    }

    @Test
    public void TC_05_4Editable() {
        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");

        //Selectable
        selectItemDropdownByCss("div.ui.fluid.selection.dropdown", "div.item span", "Algeria");
        sleepInSeconds(3);
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Algeria");

        //Editable
        selectItemEditableDropdown("input.search", "div.item span", "Benin");
        sleepInSeconds(3);
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Benin");

    }

    @Test
    public void TC_06_Editable_FinPeace(){
        driver.get("https://sps.finpeace.vn/tools/sktccn");

        selectItemEditableDropdown("input#job_id", "div.ant-select-item.ant-select-item-option", "Công nghệ thông tin");
        Assert.assertEquals(driver.findElement(By.cssSelector("span.ant-select-selection-item")).getText(),"Công nghệ thông tin");

        selectItemEditableDropdown("input#gender", "div.ant-select-item.ant-select-item-option", "Nam");
        Assert.assertEquals(driver.findElement(By.xpath("//label[@title='Giới tính']/parent::div/following-sibling::div//span[@class='ant-select-selection-item']")).getText(),"Nam");

        selectItemEditableDropdown("input#married_status", "div.ant-select-item.ant-select-item-option", "Độc thân, chưa có con");
        Assert.assertEquals(driver.findElement(By.xpath("//label[@title='Tình trạng hôn nhân']/parent::div/following-sibling::div//span[@class='ant-select-selection-item']")).getText(),"Độc thân, chưa có con");
    }

    @Test
    public void TC_07_Optinal_JQuery_Honda(){
        driver.get("https://www.honda.com.vn/o-to/du-toan-chi-phi");

        //Custom
        selectItemDropdownByCss("button#selectize-input","a.dropdown-item","CITY RS (Đen)");

        //Default
        selectItemDropdownByCss("select#province","select#province>option","Hà Nội");
        selectItemDropdownByCss("select#registration_fee","select#registration_fee>option","Khu vực I");
    }

    @Test
    public void TC_08_Multiple_Select(){
        driver.get("http://multiple-select.wenzhixin.net.cn/templates/template.html?v=189&url=basic.html");
        //làm sau
    }

    //Reusable Method: hàm tái sử dụng
    //css
    public void selectItemDropdownByCss(String parentLocator, String childLocator, String itemValue){
        //1. Click vào thẻ bên ngoài để dropdown xổ ra
        driver.findElement(By.cssSelector(parentLocator)).click();
        //2. Chờ cho tất cả các item được load lên
        List<WebElement> waitAllItems = explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));
        //3. Duyệt qua từng item
        //Kiểm tra text của từng item — nếu đúng cái cần thì click chọn
        //Nếu không đúng thì duyệt tiếp sang item kế tiếp
        List<WebElement> childItems = driver.findElements(By.cssSelector(childLocator));
        //List<WebElement> childItems = explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));
        for (WebElement item : childItems) {
            if (item.getText().equals(itemValue)){
                item.click();
                break;
            }
        }
    }

    //xpath
    public void selectItemDropdownByXPath(String parentLocator, String childLocator, String itemValue){
        driver.findElement(By.xpath(parentLocator)).click();
        List<WebElement> childItems = explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(childLocator)));
        for (WebElement item : childItems) {
            if (item.getText().equals(itemValue)){
                item.click();
                break;
            }
        }
    }

    //chung
    public void selectItemDropdown(By parentLocator, By childLocator, String itemValue){
        driver.findElement(parentLocator).click();
        sleepInSeconds(2);
        List<WebElement> childItems = explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(childLocator));
        for (WebElement item : childItems) {
            if (item.getText().equals(itemValue)){
                item.click();
                break;
            }
        }
    }

    //editable
    public void selectItemEditableDropdown(String parentLocator, String childLocator, String itemValue){
        driver.findElement(By.cssSelector(parentLocator)).sendKeys(itemValue);
        sleepInSeconds(2);
        List<WebElement> childItems = explicitWait.until(ExpectedConditions
                        .presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));
        for (WebElement item : childItems) {
            if (item.getText().equals(itemValue)){
                item.click();
                break;
            }
        }
    }

    public void sleepInSeconds(long timeInSecond){
        try {
            Thread.sleep(timeInSecond*1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
