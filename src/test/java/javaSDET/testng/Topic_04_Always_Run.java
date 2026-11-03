package javaSDET.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_04_Always_Run {
    WebDriver driver;

    //Arrange
    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.get("https://www.fahasa.com/");

        //Mở đến trang login
        //Login vào thành công
        //=> ko thành công => fail ở step này
        Assert.assertTrue(false);
    }

    //Act
    //Assert
    @Test
    public void TC_01(){
        System.out.println("test1");
    }

    @Test
    public void TC_02(){
        System.out.println("test2");
    }

    @Test
    public void TC_03(){
        System.out.println("test3");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass(){
        driver.quit();
    }}
