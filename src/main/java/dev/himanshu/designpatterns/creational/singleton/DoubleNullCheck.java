package dev.himanshu.designpatterns.creational.singleton;

import java.io.Serial;
import java.io.Serializable;

public class DoubleNullCheck implements Serializable, Cloneable {

    private static volatile DoubleNullCheck instance;

    private DoubleNullCheck(){
        if(instance!=null){
            throw new RuntimeException("Instantiation from new keyword not possible, use getInstanceMethod() instead!!");
        }
    }

    public static DoubleNullCheck getInstance(){
        if(instance == null){
            synchronized (DoubleNullCheck.class){
                if(instance == null) {
                    instance = new DoubleNullCheck();
                }
            }
        }

        return instance;
    }

    // Prevent new instance during deserialization
    @Serial
    public Object readResolve(){
        return getInstance();
    }

    // Prevent cloning
    public Object clone() throws CloneNotSupportedException {

        throw new CloneNotSupportedException();
    }


}
