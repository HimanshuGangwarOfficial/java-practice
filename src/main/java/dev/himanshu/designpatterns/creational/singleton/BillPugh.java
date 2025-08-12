package dev.himanshu.designpatterns.creational.singleton;


public class BillPugh {

    private BillPugh(){
        if(SingletonHelper.INSTANCE!=null){
            throw new RuntimeException("Instantiation from new keyword not possible, use getInstanceMethod() instead!!");
        }
    }

    private static class SingletonHelper{
        private static final BillPugh INSTANCE = new BillPugh();
    }

    public static BillPugh getInstance() {
        return SingletonHelper.INSTANCE;
    }


    // protect against deserialization
    protected Object readResolve() {
        return getInstance();
    }

    // protect against cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning not allowed for singleton");
    }
}
