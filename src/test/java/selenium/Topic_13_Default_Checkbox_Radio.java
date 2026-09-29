package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Topic 33
//TC 02,3,4: https://docs.google.com/document/d/1kPgRirztWIC9R_XiZFNYI3E0KVWfrzf2x_Het5MRj3s/edit?tab=t.0#heading=h.81yhken0zt0d

public class Topic_13_Default_Checkbox_Radio {
    WebDriver driver;

    @BeforeClass
    public void initBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
//Topic 34
    @Test
    public void TC_02_Checkbox_RadioButton() {
        //Step 01 - Truy cập vào trang
        driver.get("https://demos.telerik.com/kendo-ui/checkbox/index");
        //Step 02 - Click vào checkbox: Dual-zone air conditioning
        By checkboxD = By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");
        if(!driver.findElement(checkboxD).isSelected()){
            driver.findElement(checkboxD).click();
        }
        //Step 03 - Kiểm tra checkbox đó đã chọn
        Assert.assertTrue(driver.findElement(checkboxD).isSelected());
        //Step 04 - Sau khi checkbox đã được chọn - bỏ chọn nó và kiểm tra nó chưa được chọn
        if(driver.findElement(checkboxD).isSelected()){
            driver.findElement(checkboxD).click();
        }
        Assert.assertFalse(driver.findElement(checkboxD).isSelected());


        //Step 05 - Truy cập vào trang
        driver.get("https://demos.telerik.com/kendo-ui/radiobutton/index");
        //Step 06 - Click vào radio button: 2.0 Petrol, 147kW
        By radioBtn = By.xpath("//label[text()='2.0 Petrol, 147kW']/preceding-sibling::span/input");
        if(!driver.findElement(radioBtn).isSelected()){
            driver.findElement(radioBtn).click();
        }
        //Step 07 - Kiểm tra radio button đó đã chọn hay chưa/ nếu chưa chọn lại
        Assert.assertTrue(driver.findElement(radioBtn).isSelected());
    }

    @Test
    public void TC_03_Checkbox_RadioButton() {
        //Step 01 - Truy cập vào trang
        driver.get("https://material.angular.io/components/radio/examples");
        //Step 02 - Click vào radio button: Summer
        WebElement radioBtn = driver.findElement(By.xpath("//span[text()='Summer']/preceding-sibling::span//input"));
        if(!radioBtn.isSelected()){
            radioBtn.click();
        }
        //Step 03 - Kiểm tra radio button đó đã chọn hay chưa/ nếu chưa chọn lại
        Assert.assertTrue(radioBtn.isSelected());


        //Step 04 - Truy cập vào trang: https://material.angular.io/components/checkbox/examples
        driver.get("https://material.angular.io/components/checkbox/examples");
        //Step 05 - Click vào checkbox: Checked, Indeterminate, Before, Disabled
        WebElement checkedCheckbox = driver.findElement(By.cssSelector("//span[text()='Checked']/preceding-sibling::span//input"));
        WebElement indeterminateCheckbox = driver.findElement(By.cssSelector("//span[text()='Indeterminate']/preceding-sibling::span//input"));
        WebElement disableCheckbox = driver.findElement(By.cssSelector("//span[text()='Disabled']/preceding-sibling::span//input"));
        WebElement resultCheckbox = driver.findElement(By.cssSelector("//span[contains(text(),\"I'm a checkbox\")]/preceding-sibling::span//input"));
        WebElement afterRadio = driver.findElement(By.cssSelector("//span[contains(text(),'After')]/preceding-sibling::span//input"));
        WebElement beforeRadio = driver.findElement(By.cssSelector("//span[contains(text(),'Before')]/preceding-sibling::span//input"));

        //Verify deselected
        Assert.assertFalse(checkedCheckbox.isSelected());
        Assert.assertFalse(indeterminateCheckbox.isSelected());
        Assert.assertFalse(disableCheckbox.isSelected());
        Assert.assertFalse(resultCheckbox.isSelected());
        Assert.assertFalse(afterRadio.isSelected());

        //click
        checkedCheckbox.click();
        indeterminateCheckbox.click();
        disableCheckbox.click();
        beforeRadio.click();

        //Step 06 - Kiểm tra checkbox đó đã chọn
        Assert.assertTrue(checkedCheckbox.isSelected());
        Assert.assertTrue(indeterminateCheckbox.isSelected());
        Assert.assertTrue(disableCheckbox.isSelected());
        Assert.assertTrue(resultCheckbox.isSelected());
        Assert.assertTrue(beforeRadio.isSelected());

        Assert.assertFalse(resultCheckbox.isEnabled());
        Assert.assertFalse(afterRadio.isSelected());

        //Step 07 - Sau khi checkbox đã được chọn - bỏ chọn nó và kiểm tra nó chưa được chọn

    }

//Topic 33
    @Test
    public void TC_04_Select_all1_Checkbox() throws InterruptedException {
        //Step 01 - Truy cập vào trang
        driver.get("https://automationfc.github.io/multiple-fields/");

        //Step 02 - Chọn hết tất cả các checkbox, kiểm tra
        List<WebElement> allCheckboxes = driver.findElements(By.cssSelector("input.form-checkbox"));
        for(WebElement checkbox : allCheckboxes){
            if(!checkbox.isSelected()){
                checkbox.click();
            }
        }
        for(WebElement checkbox : allCheckboxes){
            Assert.assertTrue(checkbox.isSelected());
        }
        Thread.sleep(5000);

        //Step 03 - Bỏ chọn hết tất cả các checkbox, kiểm tra
        for(WebElement checkbox : allCheckboxes){
            if(checkbox.isSelected()){
                checkbox.click();
            }
        }
        for(WebElement checkbox : allCheckboxes){
            Assert.assertFalse(checkbox.isSelected());
        }
        Thread.sleep(3000);


        //Step 04 - Chỉ chọn 1 checkbox là “Heart Attack”, kiểm tra
        By cancerCheckbox = By.xpath("//label[contains(text(),'Heart Attack')]/preceding-sibling::input");
        if(!driver.findElement(cancerCheckbox).isSelected()){
            driver.findElement(cancerCheckbox).click();
        }
        Assert.assertTrue(driver.findElement(cancerCheckbox).isSelected());
        Thread.sleep(3000);

        //Step 05 - Bỏ chọn 1 checkbox là “Heart Attack”, kiểm tra
        if(driver.findElement(cancerCheckbox).isSelected()){
            driver.findElement(cancerCheckbox).click();
        }
        Assert.assertFalse(driver.findElement(cancerCheckbox).isSelected());


        //Step 06 - Chọn 1 từ all
        for(WebElement checkbox : allCheckboxes){
            if(!checkbox.isSelected() && checkbox.getDomAttribute("value").equals("Heart Attack")){
                checkbox.click();
            }
        }
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
