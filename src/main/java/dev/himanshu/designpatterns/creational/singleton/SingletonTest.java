package dev.himanshu.designpatterns.creational.singleton;

public class SingletonTest {

    public static void main(String[] args) {
        DoubleNullCheck doubleNullCheck = DoubleNullCheck.getInstance();

        BillPugh billPugh1 = BillPugh.getInstance();
        BillPugh billPugh2 = BillPugh.getInstance();

        System.out.println(billPugh2==billPugh1);



    }
}
