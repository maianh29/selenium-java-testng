package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Topic 28
//TC_03,04: https://docs.google.com/document/d/1QRI6jdKoCiMB3K7s16f3jEtAVHICdROpw_t30RD8gac/edit?tab=t.0#heading=h.85dnvumg7p9

public class Topic_10_Default_Dropdown {
    WebDriver driver;
    Select cityDropdown, districtDropdown;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        //Chờ cho element xuất hiện để thao tác trong 30s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    @Test
    public void TC_01_() {
        driver.get("https://egov.danang.gov.vn/reg");

        //Khởi tạo biến select gắn với element là Tỉnh Thành
        cityDropdown = new Select(driver.findElement(By.cssSelector("select#thuongtru_tinhthanh")));

        //Kiểm tra tỉnh thành có tất cả bao nhiêu thành phố
        int tinhThanhNumber = cityDropdown.getOptions().size();
        Assert.assertEquals(tinhThanhNumber, 67);
        //Assert.assertEquals(cityDropdown.getOptions().size(), 67);

        //Kiểm tra dropdown là multiple/ single
        Assert.assertFalse(cityDropdown.isMultiple());

        //Chọn TP Hà Nội

        //Index
        // select.selectByValue("4");

        //Value - ít thay đổi
        // select.selectByValue("4091");

        //Text
        cityDropdown.selectByVisibleText("thành phố Hà Nội");

        //Kiểm tra chọn thành công
        Assert.assertEquals(cityDropdown.getFirstSelectedOption().getText(), "thành phố Hà Nội");


        districtDropdown = new Select(driver.findElement(By.cssSelector("select#thuongtru_quanhuyen")));
        districtDropdown.selectByVisibleText("quận Tây Hồ");
        Assert.assertEquals(districtDropdown.getFirstSelectedOption().getText(), "quận Tây Hồ");
    }

    @Test
    public void TC_04_() {
        //Step 01 - Truy cập vào trang
        driver.get("https://rode.com/en-au/support/where-to-buy");

        //Step 02 - Kiểm tra dropdown không hỗ trợ thuộc tính multiple select
        Select countrySelect = new Select(driver.findElement(By.cssSelector("select#country")));
        Assert.assertFalse(countrySelect.isMultiple());

        //Step 03 - Chọn giá trị Vietnam trong dropdown và HO CHI MINH trong City textbox
        countrySelect.selectByVisibleText("Vietnam");
        driver.findElement(By.cssSelector("input#map_search_query")).sendKeys("HO CHI MINH");

        //Step 04 - Click Search button
        driver.findElement(By.xpath("//button[text()='Search']")).click();

        //Step 05 - Verify có 16 Dealers
        List<WebElement> dealers = driver.findElements(By.xpath("//h3[text()='Dealers']/following-sibling::div//h4"));
        Assert.assertEquals(dealers.size(),16);

        //Step 06 - In ra console tất cả các Dealers name
        for (WebElement dealer : dealers) {
            System.out.println(dealer.getText());
        }
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
