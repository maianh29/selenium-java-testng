package javaSDET.javaBasic;

import java.util.Random;

public class RandomEmail {
    static void main() {
        Random rand = new Random();
        System.out.println(rand.nextBoolean());
        System.out.println(rand.nextDouble());
        System.out.println(rand.nextFloat());
        System.out.println(rand.nextInt());
        System.out.println(rand.nextInt(99));
        System.out.println(rand.nextInt(999));
        System.out.println(rand.nextInt(9999));
        System.out.println(rand.nextInt(99999));
        System.out.println(rand.nextLong());
        System.out.println("anh.nguyen" + new Random().nextInt(999) + "@gmail.vn");
        System.out.println("anh.nguyen" + new Random().nextInt(999) + "@gmail.vn");
        System.out.println("anh.nguyen" + new Random().nextInt(999) + "@gmail.vn");
        System.out.println("anh.nguyen" + new Random().nextInt(999) + "@gmail.vn");
    }
}
