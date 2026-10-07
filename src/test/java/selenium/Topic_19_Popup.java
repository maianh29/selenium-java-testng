package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Topic 44,45
//TC1->7: https://docs.google.com/document/d/1IZn3_cDV95SRT7RuEl8NWjxw4IPmjwMpd38-HmXfgYM/edit?tab=t.0#heading=h.cxu8yfk2vzn1

public class Topic_19_Popup {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        //Chờ cho element xuất hiện để thao tác trong 30s
        setImplicitTimeout(longTimeout);
    }

    @Test
    public void TC_01_Fixed_NgoaiNgu_NotInDOM() throws InterruptedException {
        driver.get("https://ngoaingu24h.vn/");
        //2 - Click Đăng nhập
        driver.findElement(By.xpath("//button[text()='Đăng nhập']")).click();
        Thread.sleep(2000);

        //3 - Kiểm tra popup Đăng nhập hiển thị
        List<WebElement> loginPopup = driver.findElements(By.cssSelector("div.custom-dialog-paper"));
        Assert.assertTrue(loginPopup.size() > 0 && loginPopup.getFirst().isDisplayed());

        //4 - Nhap
        driver.findElement(By.cssSelector("input[autocomplete='username']")).sendKeys("automationfc");
        driver.findElement(By.cssSelector("input[autocomplete='new-password']")).sendKeys("automationfc");

        //5 - Click Đăng nhập
        driver.findElement(By.xpath("//div[@class='auth-form']//button[text()='Đăng nhập']")).click();
        //6 - Verify message hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("div#notistack-snackbar")).getText(),"Bạn đã nhập sai tài khoản hoặc mật khẩu!");

        //7 - Đóng popup
        driver.findElement(By.cssSelector("h2.dialog-title>button")).click();
        Thread.sleep(3000);
        //8 - Kiểm tra popup không hiển thị
        setImplicitTimeout(shortTimeout);
        loginPopup = driver.findElements(By.cssSelector("div.custom-dialog-paper"));
        setImplicitTimeout(longTimeout);

        Assert.assertTrue(loginPopup.isEmpty() && loginPopup.size() == 0);
    }

    @Test
    public void TC_02_Fixed_Kyna_InDOM() throws InterruptedException {
        driver.get("https://skills.kynaenglish.vn/dang-nhap");
        //2 - Kiểm tra popup Login hiển thị
        Assert.assertTrue(driver.findElement(By.cssSelector("div.k-popup-account-mb-content")).isDisplayed());
        //3 - Nhập thông tin vào form
        driver.findElement(By.cssSelector("input#user-login")).sendKeys("automation@gmail.com");
        driver.findElement(By.cssSelector("input#user-password")).sendKeys("123456");
        //4 - Click Đăng nhập
        driver.findElement(By.cssSelector("button#btn-submit-login")).click();
        Thread.sleep(2000);
        //5 - Verify message hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("div#password-form-login-message")).getText(),"Sai tên đăng nhập hoặc mật khẩu");
    }

    @Test
    public void TC_03_Tiki_NotInDOM() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(3000);

        //STEP 01
        setImplicitTimeout(shortTimeout);
        List<WebElement> popupContainer = driver.findElements(By.cssSelector("div#VIP_BUNDLE"));
        setImplicitTimeout(longTimeout);
            //C1
        if(popupContainer.size()>0 && popupContainer.getFirst().isDisplayed()){
            driver.findElement(By.cssSelector("img[alt='close-icon']")).click();
            System.out.println("Popup is displayed and closed!!!");
        }else{
            System.out.println("Popup is not displayed!!!");
        }
            //C2
//        try{
//            setImplicitTimeout(shortTimeout);
//            if(driver.findElement(By.cssSelector("div#VIP_BUNDLE")).isDisplayed()){
//                driver.findElement(By.cssSelector("img[alt='close-icon']")).click();
//                Thread.sleep(3000);
//                System.out.println("Popup is displayed and closed!!!");
//            }
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }finally {
//            setImplicitTimeout(longTimeout);
//        }

        //STEP 02
        //2 - Click Đăng nhập/ Đăng ký
        driver.findElement(By.xpath("//span[text()='Tài khoản']/parent::div")).click();

        //3 - Verify popup hiển thị
        WebElement loginPopup = driver.findElement(By.cssSelector("div.ReactModal__Content"));
        Assert.assertTrue(loginPopup.isDisplayed());
        //4 - Click Đăng nhập bằng email link
        driver.findElement(By.cssSelector("p.login-with-email")).click();
        //5 - ko nhập dữ liệu và click đăng nhập
        driver.findElement(By.cssSelector("form button")).click();
        //6 - Verify text hiển thị
        Assert.assertEquals(driver.findElement(By.cssSelector("span.error-mess:nth-of-type(1)")).getText(),"Email không được để trống");
        Assert.assertEquals(driver.findElement(By.cssSelector("span.error-mess:nth-of-type(2)")).getText(),"Mật khẩu không được để trống");

        //7 - Click để close popup
        driver.findElement(By.cssSelector("button.btn-close")).click();
        //8 - Verify popup ko còn hiển thị
        //Lỗi vì nó mất khỏi DOM
        //Assert.assertFalse(driver.findElement(By.cssSelector("div.ktKSWv")).isDisplayed());
        setImplicitTimeout(shortTimeout);
        Assert.assertEquals(driver.findElements(By.cssSelector("div.ReactModal__Content")).size(),0);
        setImplicitTimeout(longTimeout);
    }

    //TC4 Facebook bỏ vì đã update

    @Test
    public void TC_04_Random_KMPlayer_InDOM() {
        driver.get("https://www.kmplayer.com/home");

        WebElement filmPopup = driver.findElement(By.cssSelector("div.pop-conts"));
        if(filmPopup.isDisplayed()){
            driver.findElement(By.cssSelector("span.close_icon")).click();
            System.out.println("Popup is displayed and closed!!!");
        }

        new Select(driver.findElement(By.cssSelector("select#selectLang"))).selectByVisibleText("한국어");

        //Do khi thay đổi ngôn ngữ trang load lại => popup thay đổi trạngt hái ở thời điểm khác => find lại
        filmPopup = driver.findElement(By.cssSelector("div.pop-conts"));
        if(filmPopup.isDisplayed()){
            driver.findElement(By.cssSelector("span.close_icon")).click();
            System.out.println("Popup is displayed and closed!!!");
        }
    }
    
    @Test
    public void TC_05_Random_VNK_InDOM() throws InterruptedException {
        driver.get("https://vnk.edu.vn/");
        //2 - Kiểm tra popup trong 2 TH
        //Có xuất hiện - đóng popup đi - chuyển qua B3
        //ko xuất hiện - chuyển quá B3 (element vx còn trong DOM)
        WebElement marketingPopup = driver.findElement(By.cssSelector("div.pum-container"));
        if(marketingPopup.isDisplayed()) {
            //3 - Verify Register popup hiển thị
            //4 - Click Close popup đi
            driver.findElement(By.cssSelector("button.pum-close")).click();
            Thread.sleep(3000);
            System.out.println("Close popup");
        }else{
            //5 - Verify Register popup ko còn hiển thị
            System.out.println("Popup is not displayed");
        }
        driver.findElement(By.cssSelector("button.btn-danger")).click();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.title-content>h1")).getText(),"Lịch Khai Giảng Trung Tâm VNK EDU");
        Assert.assertEquals(driver.getCurrentUrl(),"https://vnk.edu.vn/lich-khai-giang/");
    }

    @Test
    public void TC_06_Random_JavaCodeGeeks_NotInDOM() {
        driver.get("https://www.javacodegeeks.com/");
        //2 - Kiểm tra popup trong 2 TH
        //Có xuất hiện - đóng popup đi
        //ko xuất hiện - chuyển qua B3 (element ko còn trong DOM)
        List<WebElement> elementsPopup = driver.findElements(By.cssSelector("div.lepopup-form-inner div.lepopup-element-rectangle.lepopup-fadeIn[data-type='rectangle']"));
        if(elementsPopup.size()>0 && elementsPopup.getFirst().isDisplayed()){
            driver.findElement(By.xpath("//div[@class='lepopup-element-html-content']/a[text()='×']")).click();
            System.out.println("Popup is displayed and closed!!!");
        }else{
            System.out.println("Popup is not displayed!!!");
        }

        //3 - Nhập dữ liệu vào Search textbox với từ khóa Agile Testing Explained
        //4 - Kiểm tra bài viết đầu tiên xuất hiện chứa từ khóa
    }

    @Test
    public void TC_07_Random_DeHieu_InDOM() {
        driver.get("https://dehieu.vn/");

        //2 - Kiểm tra popup trong 2 TH
        //Có xuất hiện - đóng popup đi - chuyển qua B3
        //ko xuất hiện - chuyển qua B3 (element ko còn trong DOM)
        WebElement registerPopup = driver.findElement(By.cssSelector("div.modal-content"));
        if(registerPopup.isDisplayed()){
            //close popup
            driver.findElement(By.cssSelector("button.close")).click();
        }else {
        }

        //3 - Nhập dữ liệu vào Search textbox với từ khóa Agile Testing Explained
        String courseName = "Khóa học Lập Trình PLC Mitsubishi";
        driver.findElement(By.cssSelector("input.search-form")).sendKeys(courseName);
        driver.findElement(By.cssSelector("i.fa-search")).click();

        //4 - Kiểm tra bài viết đầu tiên xuất hiện chứa từ khóa
        Assert.assertEquals(driver.findElement(By.cssSelector("div.view-list-courses > div:first-child h3.title")).getText(), courseName);
    }

    private void setImplicitTimeout(long timeInSecond) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSecond));
    }

    private long shortTimeout = 5;
    private long longTimeout = 30;

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
