package javaSDET.testng;

import org.testng.annotations.Test;

public class Topic_07_Description {

    //Tên testcase = hàm/ function/ method của Java
    //Theo convention của từng ngôn ngữ

    //Chú thích/ Diễn giải/ Note
    //Non-tech
    //Member mới join team Auto

    @Test(description = "JIRA#1368 - User can create new product and verify created success")
    public void Product_01_CreateNewProduct(){
        System.out.println("Product_01_CreateNewProduct");
    }

    @Test
    public void Product_02_ViewProduct(){
        System.out.println("Product_02_ViewProduct");
    }

    @Test
    public void Product_03_EditProduct(){
        System.out.println("Product_03_EditProduct");
    }

    @Test
    public void Product_04_DeleteProduct(){
        System.out.println("Product_04_DeleteProduct");
    }
}
