package dev.himanshu.designpatterns.creational.builder.simple;

public class UserTest {

    public static void main(String[] args) {
        User user1 = new User.UserBuilder("Himanshu", "Gangwar")
                .phone("8474966153")
                .email("Hiamsnhu@gmail.com")
                .age(25)
                .build();

        User user2 = new User.UserBuilder("Himanshu", "Gangwar").build();

        System.out.println(user1);
        System.out.println(user2);
    }
}
