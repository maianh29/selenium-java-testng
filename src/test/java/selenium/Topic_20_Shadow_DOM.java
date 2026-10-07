package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//Topic 46
//TC8: https://docs.google.com/document/d/1IZn3_cDV95SRT7RuEl8NWjxw4IPmjwMpd38-HmXfgYM/edit?tab=t.0#heading=h.htj7hp41i68z

public class Topic_20_Shadow_DOM {
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_08_() {
        driver.get("https://automationfc.github.io/shadow-dom");

        WebElement shadowHostFirst = driver.findElement(By.cssSelector("div#shadow_host"));
        SearchContext shadowRoot1 = shadowHostFirst.getShadowRoot();

        String someText = shadowRoot1.findElement(By.cssSelector("span#shadow_content>span")).getText();
        System.out.println(someText);

        WebElement shadowHostSecond = shadowRoot1.findElement(By.cssSelector("div#nested_shadow_host"));
        SearchContext shadowRoot2 = shadowHostSecond.getShadowRoot();

        String nestedText = shadowRoot2.findElement(By.cssSelector("div#nested_shadow_content>div")).getText();
        System.out.println(nestedText);

        shadowRoot1.findElement(By.cssSelector("input[type='text']")).sendKeys("Automation Testing");

        WebElement checkboxEmpty = shadowRoot1.findElement(By.cssSelector("input[type='checkbox']"));
        Assert.assertFalse(checkboxEmpty.isSelected());
        System.out.println("Checkbox is not selected");
    }

    @Test
    public void TC_09_() {
        driver.get("https://shop.polymer-project.org/");

        SearchContext shadowRoot1 = driver.findElement(By.cssSelector("shop-app[page='home']")).getShadowRoot();
        SearchContext shadowRoot2 = shadowRoot1.findElement(By.cssSelector("shop-home.iron-selected")).getShadowRoot();
        shadowRoot2.findElement(By.cssSelector("shop-button>a[aria-label=\"Men's Outerwear Shop Now\"]")).click();
        System.out.println(driver.getCurrentUrl());
    }

    @Test
    public void TC_1_() {
        driver.get("https://developer.salesforce.com/free-trials");

        SearchContext shadowRoot1 = driver.findElement(By.cssSelector("hgf-c360nav")).getShadowRoot();
        SearchContext shadowRoot2 = shadowRoot1.findElement(By.cssSelector("div.desktop-cta>hgf-button")).getShadowRoot();
        shadowRoot2.findElement(By.cssSelector("a.hgf-button")).click();
        System.out.println(driver.getCurrentUrl());
    }

    @AfterClass
    public void closeBrowser(){
        //driver.quit();
    }
}
