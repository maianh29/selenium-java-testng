package javaSDET.testng;

import org.testng.annotations.Test;

public class Topic_06_Skip {

    @Test
    public void Product_01_CreateNewProduct(){
        System.out.println("Product_01_CreateNewProduct");
    }

    @Test
    public void Product_02_ViewProduct(){
        System.out.println("Product_02_ViewProduct");
    }

    @Test(enabled = false)
    public void Product_03_EditProduct(){
        System.out.println("Product_03_EditProduct");
    }

    //@Test
    public void Product_04_DeleteProduct(){
        System.out.println("Product_04_DeleteProduct");
    }
}
