package javaSDET.javaGeneric;

import java.util.ArrayList;

public class Person {
    static void main(String[] args) {
        //non-Generic
        ArrayList students = new ArrayList<>(); //Tên sinh viên
        students.add("Nguyễn Mai Anh"); //String
        students.add(30);   //int
        students.add(9.5f); //float
        students.add(true); //boolean

        //Validate => FAIL/ Error

        //Generic
        ArrayList<String> studentNames = new ArrayList<String>();
        studentNames.add("Nguyễn Mai Anh"); //String
        //studentNames.add(30);   //int
        //studentNames.add(9.5f); //float
        //studentNames.add(true); //boolean
    }
}
