package javaSDET.testng;

import org.testng.annotations.Test;

public class Topic_05_Priority {

    //CRUD
    //Flow

    @Test(priority=1)
    public void shouldBeCreateNewProduct(){
        System.out.println("shouldBeCreateNewProduct");
    }

    @Test(priority=2)
    public void shouldBeViewProduct(){
        System.out.println("shouldBeViewProduct");
    }

    @Test(priority=3)
    public void shouldBeEditProduct(){
        System.out.println("shouldBeEditProduct");
    }

    @Test(priority=4)
    public void shouldBeDeleteProduct(){
        System.out.println("shouldBeDeleteProduct");
    }

    @Test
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
