```java
class Main {
    public static void main(String[] args) {
        
        Parent p = new Child();
        p.m1();
        // p.m2(); // Compilation error Because Newly added method in the child can not be called with Parent reference
        p.m3();
        Child c= new Child();
        c.m1();
        c.m2();
        c.m3();
    }
    
    
}

class Parent{
    public void m1(){
        System.out.println("m1() from Parent");
    }
    public void m3(){
        System.out.println("m3() from Parent");
    }
}

class Child extends Parent{
    
    public void m1(){
        System.out.println("m1() from Child");
    }
    
    public void m2(){
        System.out.println("m2() from Child");
    }
}
```

Output: 
```text
m1() from Child
m3() from Parent
m1() from Child
m2() from Child
m3() from Parent
```