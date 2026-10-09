package javaSDET.javaBasic;

import java.io.File;

public class SystemProperties {
    static void main(String[] args) {
        String filePath = System.getProperty("user.dir")+"\\src\\test\\resources\\dragDrop.js";
        System.out.println(filePath);
        //F:\AUTOMATION\Automation testing\02-Selenium WebDriver\selenium-java-testng
        System.out.println(System.getProperty("user.dir"));
        System.out.println(System.getProperty("os.name"));
        System.out.println(System.getProperty("java.version"));

        //Topic 22
        //String uploadFilePath = System.getProperty("user.dir") + "\\uploadFiles\\";
        //Window: \\
        //Mac, Linux: /

        String uploadFilePath = System.getProperty("user.dir") + File.separator + "uploadFiles" + File.separator;

        String firstImage = "Original City.jpg";
        String secondImage = "Original Flower.jpg";
        String thirdImage = "Original imageupload.jpg";

        String firstImagePath = uploadFilePath + firstImage;
        String secondImagePath = uploadFilePath + secondImage;
        String thirdImagePath = uploadFilePath + thirdImage;

        System.out.println(firstImagePath);
        System.out.println(secondImagePath);
        System.out.println(thirdImagePath);



    }
}
