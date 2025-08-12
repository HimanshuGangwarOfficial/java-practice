package dev.himanshu.strings;

public class StringTest {

    public static void main(String[] args) {

        String str1 = "Himanshu";
        String str2 = new String("Himanshu");
        System.out.println(str1.equals(str2));
//        str2 = str2.intern();
        System.out.println(str1==str2);

        System.out.println(str1.hashCode() == str2.hashCode());



    }
}
