package javaSDET.javaBasic;

import java.util.ArrayList;
import java.util.List;

public class ConditionLoopStatement {
    static void main(String[] args) {
        int workingDay =22;
        int salary = 15000000;

        //Condition statement - biểu thức điều kiện
        //if
        if(workingDay>20){
            salary += 1000000;
        }
        System.out.println("Thưởng: "+salary);

        //if-else
        salary = 15000000;
        workingDay = 18;
        if(workingDay>20){
            salary += 1000000;
        }else {
            salary += 500000;
        }
        System.out.println("Thưởng: "+salary);

        //if-else if-else
        salary = 15000000;
        workingDay = 13;
        if(workingDay>20){
            salary += 1000000;
        } else if (workingDay>15) {
            salary += 500000;
        } else {
            salary += 200000;
        }
        System.out.println("Thưởng: "+salary);

        //switch-case
        String browserName = "Chrome";
        switch(browserName){
            case "Chrome":
                System.out.println("Chrome");
                break;
            case "Firefox":
                System.out.println("Firefox");
                break;
            case "Edge":
                System.out.println("Edge");
                break;
            default:
                System.out.println("Safari");
                break;
        }


        //Loop statement - biểu thức vòng lặp

        //for (classic): Number
        int studentNumber = 10;
        String studentAddress = "HCM";
        for (int i = 1; i <= studentNumber; i++){
            System.out.println("Tặng 1 phiếu giảm giá 200k về quê cho sinh viên thứ "+i);
        }

        for (int i = 1; i <= studentNumber; i++){
            if(studentAddress=="Ha noi"){
                System.out.println("Tặng 1 phiếu giảm giá 200k về quê cho sinh viên thứ "+i);
            }
        }

        //for-each: Array/ List/ Set/ Map/ Queue
        String[] studentName = {"Nguyễn Văn Hoàng", "Nguyễn Văn Huy", "Nguyễn Văn Đạt"};
        for(String name : studentName){
            System.out.println(name);
        }

        for(int i = 0; i < studentName.length; i++){
            System.out.println("tặng: "+studentName[i]);
        }

        //while
        int y=0;
        while (y<studentNumber){
            System.out.println("tang"+y);
            y++;
        }
        System.out.println("=============");

        //do-while
        //int z=0;
        int z=15;
        do{
            System.out.println("tang"+z);
            z++;
        }while (z<studentNumber);

        List<String> studentCity = new ArrayList<>();
        studentCity.add("Ha Noi");
        studentCity.add("Quy Nhon");
        studentCity.add("Tay Ninh");
        studentCity.add("Lang Son");

        for(int i = 0; i < studentCity.size(); i++){
            System.out.println("Danh sách tỉnh thành:  "+studentCity.get(i));
        }

        for(String city: studentCity){
            System.out.println("Danh sách tỉnh thành:  "+ city);
        }
    }
}
