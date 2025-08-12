package dev.himanshu.reflections;

public class Eagle {

    private String breed;
    public boolean canSwim ;

    public Eagle(){

    }

    public void fly(int n, boolean condition, String place){
        System.out.println("Flying....");
    }

    private void eat(){
        System.out.println("Eating....");
    }


    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
}
