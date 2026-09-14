package javaSDET.dataType;

public class PrimitiveType {
    static void main() {
        int a = 50;
        int b = a;
        System.out.println(a);
        System.out.println(b);
        System.out.println("=================");

        a = 100;
        System.out.println(a);
        System.out.println(b);
        System.out.println("=================");

        Honda honda = new Honda();
        honda.a = 50;
        Huyndai huyndai = new Huyndai();
        huyndai.b = honda;
        System.out.println(honda.a);
        System.out.println(huyndai.b.a);
        System.out.println("=================");

        honda.a = 100;
        System.out.println(honda.a);
        System.out.println(huyndai.b.a);
    }
}
