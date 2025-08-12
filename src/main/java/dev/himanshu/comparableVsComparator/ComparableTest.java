package dev.himanshu.comparableVsComparator.comparable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ComparableTest {

    public static void main(String[] args) {

        Player player1 = new Player(3, "Virat", 38);
        Player player2 = new Player(2, "Rohit", 40);
        Player player3 = new Player(1, "Sachin", 42);

        List<Player> playerList = new ArrayList<>();
        playerList.add(player1);
        playerList.add(player2);
        playerList.add(player3);

        Collections.sort(playerList);
        System.out.println(playerList);
    }
}
