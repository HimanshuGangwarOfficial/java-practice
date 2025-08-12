package dev.himanshu.enums;

public class EnumTest {

    public static void main(String[] args) {

        /*
        * We can define instance variables inside the enum
        * */
        for(Season season : Season.values()){
            System.out.println(season + " is " + season.getDescription());
        }

        for(StatusCode statusCode : StatusCode.values()){
            System.out.println(statusCode.getCode());
        }

        /*
        * We can define the abstract methods in the enum
        * */
        int a = 10;
        int b = 5;

        for (Operation op : Operation.values()) {
            System.out.println(a + " " + op + " " + b + " = " + op.apply(a, b));
        }

        /*
        * We can override the toString() method
        * */

        for(Priority priority: Priority.values()){
            System.out.println(priority);
        }
        Priority priority = Priority.valueOf("LOW");
        System.out.println(priority);


        /*
        * Enums can implement interface
        * */

        for(GameLevel gameLevel: GameLevel.values()){
            System.out.println(gameLevel.getLevelInfo());
        }
    }
}
