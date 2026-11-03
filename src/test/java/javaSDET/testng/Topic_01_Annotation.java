package javaSDET.testng;

import org.testng.annotations.*;

//https://testng.org/#_testng_xml

public class Topic_01_Annotation {

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Before method");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("After method");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("Before class");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("After class");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("Before test");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("After test");
    }

    @BeforeSuite
    public void beforeSuite(){
        System.out.println("Before suite");
    }

    @AfterSuite
    public void afterSuite(){
        System.out.println("After suite");
    }
    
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
}
