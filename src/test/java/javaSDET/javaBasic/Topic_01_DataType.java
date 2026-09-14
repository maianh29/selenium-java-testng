package javaSDET.javaBasic;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import selenium.Topic_01_Environment;

import java.util.*;

public class Topic_01_DataType {
    //2 nhóm kiểu dữ liệu
    //Nhóm 1- kiểu dữ liệu nguyên thủy (Primitive Type)
    //Ký tự
    char c='a';
    //Số nguyên
    byte bNumber = 120;
    short sNumber = 100;
    int iNumber = 1000;
    long lNumber = 10000;
    //Số thực
    float fNumber = 15.7f;
    double dNumber = 45.88d;
    //Logic
    boolean bStatus = true;

    //Nhóm 2- Kiểu dữ liệu tham chiếu (Reference Type)
    //Kiểu chuỗi
    String studentAddress = "123 Ha Noi";

    //Kiểu mảng
    String[] studentName = {"Hien","Nam"};
    int[] studentPhone = {9786532, 65};

    //Kiểu class/interface
    Topic_01_Environment topic01 = new Topic_01_Environment();
    FirefoxDriver fDriver = new FirefoxDriver();
    Actions actions = new Actions(fDriver);

    IWebDriver iWebDriver;

    //Collection/ Object
    //List/ Set/ Queue
    List<String> studentAddres = new ArrayList<String>();
    List<String> studentCity = new LinkedList<String>();
    //Map
    Map<String, Integer> zip = new HashMap<String, Integer>();
    //Object
    Object name="auto";
    Object phone= 1234;
    Object isDisplayed = true;

    // Khi khai báo 1 biến cần
        //Access Modifier: phạm vi truy cập (sinh ra ở đâu?, nơi nào sử dụng?):
            // private, default, public, protected
        //Loại kiểu dữ liệu
        //Đặt tên biến
        //Giá trị dữ liệu: gán cho biến qua dấu "="
        String fullName = "Automation Test";

    //1 - Access Modifier - Kiểu dữ liệu - Tên biến - Giá trị biến
    public char cName = 'b';

    private char cAddress;
    public void clickToElement(){
        cAddress = 'd';
    }
}
